import java.util.HashMap;
import java.util.List;

public class Board {

    int size;
    HashMap<Integer,Integer> SnakeAndLadder;
    Board(int size,List<BoardEntity> entities)
    {
        this.size=size;
        SnakeAndLadder=new HashMap<>();

        for(BoardEntity entity:entities)
        {
            SnakeAndLadder.put(entity.getstart(),entity.getend());
        }
    }

    public int getSize()
    {
        return size;
    }

    public int finalPosition(int position)
    {
        return SnakeAndLadder.getOrDefault(position, position);
    }
    
}
