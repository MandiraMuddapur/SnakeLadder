public class Snake extends BoardEntity
{
    Snake(int start, int end)
    {
        super(start,end);
        if (start <= end) {
            throw new IllegalArgumentException("Snake's start must be greater than its end.");
        }
    }
}