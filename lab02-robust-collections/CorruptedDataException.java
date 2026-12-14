public class CorruptedDataException extends Exception {
    private final int lineNumber;

    public CorruptedDataException(int line, String msg) {
        super("第 " + line + " 行数据解析失败: " + msg);
        lineNumber = line;
    }

    public int getLineNumber() {
        return lineNumber;
    }
}
