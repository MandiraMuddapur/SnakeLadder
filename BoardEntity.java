public abstract class BoardEntity {
    int start;
    int end;
    BoardEntity(int start, int end)
    {
        this.start=start;
        this.end=end;
    }
    public int getstart()
    {
        return start;
    }
    public int getend()
    {
        return end;
    }

    
}


