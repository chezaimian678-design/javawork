public class OutOfRangeException extends CorruptedDataException {
    public OutOfRangeException(int line, String msg) {
        super(line, msg);
    }
}
