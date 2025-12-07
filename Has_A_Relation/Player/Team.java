package Has_A_Relation.Player;

import java.util.Scanner;

public class Team {
    Player []players;
    int count;
    public Team(  int maxplayer){
        this.players  = new Player[maxplayer];
        this.count = 0;
    }
    public void addPlayer(Player p){
        if(count < players.length){
         players[count] =p; 
         count++;
        }else{
            System.out.println("Team is full");
        }
    }
    public void showinfo(){
        System.out.println("--------- Pakistani Team players-----------");
        for (int i=0; i < players.length;i++){
            players[i].showDetail();
            }
            
}
public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    Team t = new Team(5);
    for (int i=0 ; i < 5; i++){
        System.out.println("Enter name");
        String name  = s.nextLine();
        System.out.println("Jorsey No");
        int n = s.nextInt();
        s.nextLine();
        
        Player p = new Player(name, n);
        t.addPlayer(p);
    }
    
        t.showinfo();
    
}
}
