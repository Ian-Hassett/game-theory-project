import java.util.ArrayList;
public class Game extends Node{
    public Node start;
    public ArrayList<Player> players = new ArrayList<Player>();
    public PayoffMatrix payoffs;
    public ArrayList<Node> roots = new ArrayList<Node>();

    public Game(){
        super();
        setGame(this);
    }
    public void setStart(Node start){
        this.start = start;
    }
    public Node getStart(){
        return start;
    }
}
