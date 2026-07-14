package model.Player;

import model.Team;

public class Player
{
    private String name;
    private Team team;
    private int totalAttacks;
    private int successfulattacks;
    private int Totalextractions;
    /**
     * <b>constructor</b>: Constructs a new instance of Player with
     * the army newTeam
     * @param newName the name of the Player.
     * @param newteam the Army of his choice.
     */
    public Player(String newName, Team newteam)
    {
        this.name = newName;
        this.team = newteam;
        this.totalAttacks = 0;
        this.Totalextractions = 0;
        this.successfulattacks = 0;
    }

    /**
     * Sets the name of the Player to newName.
     * @param newName the new name.
     * @post The name of the Player is set.
     */
    public void setName(String newName)
    {
        this.name = newName;
    }

    /**
     * Returns the name of the Player.
     * @post the name of the Player is returned.
     * @return the name of the Player.
     */
    public String getName()
    {
        return this.name;
    }
    /**
     * Sets the team of the Player to newteam.
     * @param newteam the new team.
     * @post The team of the Player is set.
     */
    public void setTeam(Team newteam)
    {
        this.team = newteam;
    }

    /**
     * Returns the team of the Player.
     * @post the team of the Player is returned.
     * @return the team of the Player.
     */
    public Team getTeam()
    {
        return this.team;
    }
    /**
     * Returns the total extractions of the Player.
     * @post the total extractions of the Player are returned.
     * @return the total extractions of the Player.
     */
    public int getTotalextractions()
    {
        return this.Totalextractions;
    }
    /**
     * Returns the successful attacks  of the Player.
     * @post the successful attacks of the Player are returned.
     * @return the successful attacks of the Player.
     */
    public int getSuccessfulattacks()
    {
        return this.successfulattacks;
    }
    /**
     * Returns the total attacks  of the Player.
     * @post the total attacks of the Player are returned.
     * @return the total attacks of the Player.
     */
    public int getTotalAttacks() {
        return totalAttacks;
    }
    /**
     * Sets the total attacks of the Player to totalAttacks.
     * @param totalAttacks the new team.
     * @post The total attacks of the Player is set.
     */
    public void setTotalAttacks(int totalAttacks) {
        this.totalAttacks = totalAttacks;
    }
    /**
     * Sets the total successful attacks of the Player to successfulattacks.
     * @param successfulattacks the new team.
     * @post The total successful attacks of the Player is set.
     */
    public void setSuccessfulattacks(int successfulattacks) {
        this.successfulattacks = successfulattacks;
    }

}
