import java.io.*;
import java.net.*;

public class ClusterClient {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 8888);
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), false);
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in))) 
            {
                socket.setSoTimeout(30000);
                System.out.println(reader.readLine());
                System.out.println("输入1手动提交，输入2自动发送20000个点");
                String choice = input.readLine();
                if ("2".equals(choice))
                {
                    for (int i = 1; i <= 20000; i++)
                    {
                        writer.println(i + " " + i);
                    }
                }
                else
                {
                    System.out.println("输入坐标，以END结束");
                    String line;
                    while ((line = input.readLine()) != null)
                    {
                        if (line.equalsIgnoreCase("END"))
                        {
                            break;
                        }
                        writer.println(line);
                        writer.flush();
                    }
                }
                writer.println("END");
                writer.flush();
                System.out.println(reader.readLine());
            }
    }
}
