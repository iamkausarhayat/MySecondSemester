package Has_A_Relation.Player;

public class Player {
    public String name;
    public int jersoyNo;
    public Player(String name, int jersoyNo){
        this.jersoyNo = jersoyNo;
        this.name = name;
    }
    public void showDetail(){
        System.out.println("Player Name:"+ name);
        System.out.println("Player jersoyNo:"+jersoyNo);
    }
}
