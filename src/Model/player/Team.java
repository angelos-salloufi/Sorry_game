package Model.player;

/**
 * Team class describes the characteristics of a team
 * and provides modification methods
 * (made in case a 2v2 needs to be added,if not just give everyone different teams)
 */
public class Team
{

    private String name;

    /**Constructor.
     *
     * <b>Postcondition</b>Creates a new Team with 'name' name and 'points' points.
     *
     * @param name
     */
    public Team(String name)
    {
        this.name = name;
    }


    /**
     * <b>accessor(selector)</b>:Returns the name of the team <br />
     *
     * <p><b>Postcondition:</b> returns the name of the team </p>
     *
     * @return the name of the team
     */
    public String getName()
    {
        return name;
    }


    /**
     * <b>transformer(mutative)</b>: sets the name of the team to newName <br />
     * <p><b>Postcondition:</b> the name of this team is changed to newName</p>
     *
     * @param newName the new name of the team
     *
     */
    public void setName(String newName)
    {
        this.name=newName;
    }
}
