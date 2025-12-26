import java.util.ArrayList;
public class Node{
    private Player player;
    private Outcome outcome;
    private ArrayList<Node> followers = new ArrayList<Node>();
    private ArrayList<Node> parents = new ArrayList<Node>();
    private ArrayList<Node> infoset = new ArrayList<Node>();
    private Game game;
    private String name;

    public Node(){}
    public Node(Game game){
        this.game = game;
        game.roots.add(this);
    }
    public Node(Node parent){
        addParent(parent);
        parent.addFollower(this);
        game = parent.getGame();
    }

    
    public void setPlayer(Player player){
        this.player = player;
    }
    public Player getPlayer(){
        return player;
    }

    public void setOutcome(Outcome outcome){
        this.outcome = outcome;
    }
    public Outcome getOutcome(){
        return outcome;
    }

    public void setFollowers(ArrayList<Node> followers){
        this.followers = followers;
    }
    public ArrayList<Node> getFollowers(){
        return followers;
    }
    public void addFollower(Node follower){
        followers.add(follower);
    }
    public void removeFollower(Node former){
        followers.remove(former);
    }

    public void setParents(ArrayList<Node> parents){
        this.parents = parents;
    }
    public ArrayList<Node> getParents(){
        return parents;
    }
    public void addParent(Node parent){
        parents.add(parent);
    }
    public void removeParent(Node former){
        parents.remove(former);
        if(parents.size()==0)
            game.roots.add(this);
    }

    private void setInfoSet(ArrayList<Node> infoset){
        this.infoset = infoset;
    }
    public ArrayList<Node> getInfoset(){
        return infoset;
    }
    public void JoinInfoset(ArrayList<Node> infoset){
        infoset.add(this);
        setInfoSet(infoset);
    }
    public void removeFromInfoset(){
        infoset.remove(this);
        infoset = null;
    }
    
    public boolean merge(Node other){
        if(!equals(other)){
            return false;
        }
        for(Node parent : other.getParents()){
            addParent(parent);
        }
        other.delete();
        return true;
    }
    public void delete(){
        for(Node parent : parents){
            parent.removeFollower(this);
        }
        parents = null;
        for(Node child : followers){
            child.removeParent(this);
        }
        followers = null;
        player = null;
        outcome = null;
        removeFromInfoset();
        game.roots.remove(this);
    }
    public Node split(Node parent){
        Node copy = new Node();
        parent.addFollower(copy);
        copy.addParent(parent);
        parents.remove(parent);
        for(Node child : followers){
            Node childCopy = child.split(copy);
        }
        copy.setPlayer(getPlayer());
        copy.setOutcome(getOutcome());
        return copy;
    }
    public String tostring(){
        String output = "";
        output += getGame()+"\n";
        output += getPlayer()+"\n";
        output += getOutcome()+"\n";
        for(Node follower : getFollowers()){
            output+=follower+"\n";
        }
        output += getPlayer()+"\n";
        return output;


    }
    public void setGame(Game game){
        this.game = game;
    }
    public Game getGame(){
        return game;
    }
    public void terminalDisplay(){
        System.out.println("begining terminalDisplay");
        System.out.println();
        System.out.print(getName()+",");
        for(Node follower : getFollowers()){
            follower.terminalDisplay(1);
            System.out.println();
        }
    }
    public void terminalDisplay(int depth){
        System.out.print(getName()+",");
        for(Node follower : getFollowers()){
            follower.terminalDisplay(depth+1);
            System.out.println();
            for(int i = 0; i<=depth;i++){
                System.out.print("____");
            }
        }
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

}
