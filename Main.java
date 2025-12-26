public class Main{
    public static Game game;
    public static void main(String[] args){
        game = createGame();
        game.getStart().terminalDisplay();
    }
    public static Game createGame(){
        Game game = new Game();
        Node start = new Node();
        game.setStart(start);
        start.setName("start");

        for(int i = 0;i<3;i++){
            Node next = new Node(start);
            next.setName(""+i);
            for(int j = 0;j<3;j++){
                Node end = new Node(next);
                end.setName(""+i+j);
            }
        }
        return game;
    }
}
