package Model.player;

import Model.pawns.Pawn;

/**
 * Player class describes the characteristics of a player
 * and provides modification methods.
 * @author Agg
 */
public class Player {
    String name;
    String colour;
    Team team;
    boolean turnToPlay;
    Pawn pawn1,pawn2;

    /**
     * assign name,team,player colour and pawns
     * @param name
     * @param team
     */
    public Player(String name,Team team,String colour,Pawn pawn1,Pawn pawn2){
        this.name=name;
        this.team=team;
        this.turnToPlay=false;
        this.colour=colour;
        this.pawn1=pawn1;
        this.pawn2=pawn2;
    }

    /**
     * name getter
     * @return
     */
    public String getName() {
        return this.name;
    }

    /**
     * colour getter
     * @return
     */
    public String getColour() {
        return this.colour;
    }

    /**
     * first pawn getter
     * @return
     */
    public Pawn getPawn1() {
        return this.pawn1;
    }

    /**
     * second pawn getter
     * @return
     */
    public Pawn getPawn2() {
        return this.pawn2;
    }

    /**
     * team getter
     * @return
     */
    public Team getTeam() {
        return this.team;
    }

    /**
     * turn to play getter
     * @return
     */
    public boolean getTurnToPlay(){
        return this.turnToPlay;
    }

    /**
     * turn to play setter
     * @param is
     */
    public void setTurnToPlay(boolean is){
        this.turnToPlay=is;
    }



}
