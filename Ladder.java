public class Ladder extends BoardEntity
{
    Ladder(int start, int end)
    {
        super(start,end);
        if (start >= end) {
            throw new IllegalArgumentException("Ladder's start must be less than its end.");
        }
    }
}