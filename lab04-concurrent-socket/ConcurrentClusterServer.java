import java.io.IOException;
import java.net.*;
import java.util.concurrent.*;

public class ConcurrentClusterServer {
    private static final int PORT = 8888;

    public static void main(String[] args) throws IOException {
    ExecutorService clientPool = new ThreadPoolExecutor(4, 16, 60L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(100), new ThreadPoolExecutor.CallerRunsPolicy());
    ExecutorService computePool = new ThreadPoolExecutor(4, 4, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(100), new ThreadPoolExecutor.CallerRunsPolicy());
    try (ServerSocket server = new ServerSocket(PORT))
    {
        System.out.println("服务器已启动，端口：" + PORT);
    while (true)
    {
        Socket socket = server.accept();
        System.out.println("客户端已连接：" + socket.getRemoteSocketAddress());
        clientPool.execute(new ClientHandler(socket, computePool));
    
    }
    }
    finally
    {
        clientPool.shutdown();
        computePool.shutdown();
    }
    }
}
