package Model.turn;

import Model.player.Player;

public class Turn {
    Player player1;  //player with the turn
    int playerNumber;//number of players

    /**  Constructor.
     * <b>Post-condition</b>Creates a new instance of Turn with 2 players
     */
    public Turn(int numberOfPlayers){
        this.playerNumber=numberOfPlayers;
    }
    /**
     * <b>Transformer(Mutative):</b> Sets the player
     * <b>Postcondition:</b> Player has been set
     * @param pl
     */
    public void setPlayer1(Player pl) {
        this.player1=pl;
    }
    /**
     * <b>Accessor(Selector):</b> returns the player whose turn is to play
     * <b>Postcondition:</b> returns the player
     *
     * @return the player's name whose turn is to play
     */
    public Player getPlayer1()
    {
        return this.player1;
    }
    /**
     * <b>Accessor(Selector):</b> returns the number of players
     * <b>Postcondition:</b> the number of players is returned
     * @return the number of players
     */
    public int GetNumberOfPlayers()
    {
        return this.playerNumber;
    }

    /**
     * <b>Accessor(Selector):</b> returns the most recent player
     * <b>Postcondition:</b> the most recent player is returned
     * @return the most recent player
     */
    public Player Get_last_player()
    {
        return this.player1;
    }
}
