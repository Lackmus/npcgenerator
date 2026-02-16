package com.example;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import com.example.NPCModel.NPC;
import com.example.NPCModel.NPCGroup;
import com.example.NPCModel.NPCFactoryDir.NPCGroupFactory;
import com.example.NPCModel.NPCtypes.NPCGroupType;

public class WorldObject {

    protected String name;
    protected int x;
    protected int y;
    protected NPCGroup inhabitants;
    protected String faction;
    protected Set<WorldObject> neighbours;
    protected int distance;
    protected int combatStrength;
    protected int marketValue;
    protected int loyalty;
    protected List<WorldObject> fightList;
    protected boolean besieged;
    protected int siegeTimer;
    protected boolean ruined;
    protected int ruinTimer;
    protected boolean isCapital;
    protected int currentPopulation;
    protected String description;
    protected Set<String> neighbourStrings; 

    public WorldObject(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
        faction = null;
        combatStrength = -1;
        marketValue = -1;
        loyalty = -1;
        distance = -1;
        besieged = false;
        siegeTimer = -1;
        ruined = false;
        ruinTimer = -1;
        isCapital = false;
        currentPopulation = -1;
        description = "null";
        
        neighbours = new HashSet<>();
        inhabitants = null; 
        fightList = new LinkedList<>();
        neighbourStrings = new HashSet<>();
    }

    

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public WorldObject getWorldObject(String name) {
        if (this.name.equals(name)) {
            return this;
        }
        return null;
    }

    public WorldObject addAll(WorldObject worldObject) {
        return this;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String getFaction() {
        return faction;
    }

    public void setFaction(String faction) {
        this.faction = faction;
    }

    public void clearFactions(){
        this.faction = null;
    }

    public int getDistance() {
        return distance;
    }

    public int getDistance(WorldObject worldObject) {
        return (int) Math.sqrt(Math.pow(Math.abs(x - worldObject.getX()), 2) + Math.pow(Math.abs(y - worldObject.getY()), 2));
    }

    /*
     * status Methods
     */

    public void setCapital(boolean isCapital) {
        this.isCapital = isCapital;
    }

    public boolean isCapital() {
        return isCapital;
    }

    public int getCombatStrength() {
        return combatStrength;
    }

    public void updateCombatStrength() {
        if(currentPopulation > 5)
            this.combatStrength = currentPopulation - 5;
        else
            this.combatStrength = 1;
    }

    public void setCombatStrength(int combatStrength) {
        this.combatStrength = combatStrength;
    }

    public int getMarketValue() {
        return marketValue;
    }

    public void updateMarketValue() {
        if(currentPopulation > 10)
            this.marketValue = currentPopulation - 10;
        else
            this.marketValue = 5;
    }

    public void setMarketValue(int marketValue) {
        this.marketValue = marketValue;
    }

    public int getLoyalty() {
        return loyalty;
    }

    public void setLoyalty(int loyalty) {
    }

    /*
     * Siege Methods
     */

    public boolean isBesieged() {
        return besieged;
    }

    public void setBesieged(boolean besieged){
        this.besieged = besieged;
    }


    public int getSiegeTimer() {
        return siegeTimer;
    }

    public void setSiegeTimer(int siegeTimer) {
        this.siegeTimer = siegeTimer;
    }

    /*
     * Ruin Methods
     */
    public boolean isRuined() {
        return ruined;
    }

    public void setRuined(boolean ruined) {
        this.ruined = ruined;
    }

    public void setRuinTimer(int ruinTimer) {
        this.ruinTimer = ruinTimer;
    }

    public int getRuinTimer() {
        return ruinTimer;
    }

    /*
     * Population Methods
     */
    public int getCurrentPopulation() {
        return currentPopulation;
    }

    public void setCurrentPopulation(int currentPopulation) {
        this.currentPopulation = currentPopulation;
    }
    
    /*
     * NPC Methods
     */

    public void addNPC(NPC createdNPC) {
        inhabitants.addNPC(createdNPC);
    }

    public void removeNPC(NPC npc) {
        inhabitants.removeNPC(npc);
    }

    public void setNPCDestination(NPC npc, WorldObject destination) {
        NPC npcToMove = getNPC(npc);
   // npcToMove.setDestination(destination);
    }
        
    public NPC getNPC(NPC npc) {
        return inhabitants.getNpc(npc);
    }

    public void populate() {
        inhabitants = NPCGroupFactory.createNPC(faction, NPCGroupType.Inhabitants);
    }

    public List<NPC> getPopulation() {
        return inhabitants.getAllNpcs();
    }

    /*
     * Neighbour Methods
     */

     public boolean isNeighbour(WorldObject worldObject) {
        return neighbours.contains(worldObject);
    }

    public List<WorldObject> getNeighbours() {
        return new LinkedList<>(neighbours);
    }

    /**
     * This function adds a neighbour to a WorldObject if certain conditions are met and returns a
     * boolean value indicating success or failure.
     * 
     * @param neighbour A WorldObject that is being added as a neighbour to the current WorldObject.
     * @return The method returns a boolean value.
     */
    public boolean addNeighbour(WorldObject neighbour) {

        if (neighbours.size() == 4) {
            return false;
        }
        
        if (neighbour.getNeighbours().size() == 4 && !neighbour.getNeighbours().contains(this)){
            return false;
        }

        if (!neighbours.add(neighbour)) {
            return false;
        }

        return true;
    }

    /**
     * This function removes a WorldObject neighbour from a list of neighbours and returns true if
     * successful.
     * 
     * @param neighbour The parameter "neighbour" is a WorldObject that represents a neighboring object
     * that needs to be removed from a collection of neighbors. The method "removeNeighbour" returns a
     * boolean value indicating whether the removal was successful or not.
     * @return The method is returning a boolean value. If the specified `neighbour` object is
     * successfully removed from the `neighbours` list, the method returns `true`. Otherwise, it
     * returns `false`.
     */
    public boolean removeNeighbour(WorldObject neighbour) {
        return neighbours.remove(neighbour);
    }

    // clear neighbours
    public void clearNeighbours() {
        neighbours.clear();
        neighbourStrings.clear();
    }

  
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        return result;
    }

    /**
     * This is an implementation of the equals method in Java that checks if two Clearing objects are
     * equal based on their name attribute.
     * 
     * @param obj The "obj" parameter is an object of type Object, which is the superclass of all Java
     * classes. It is used to compare the current Clearing object with another object to check if they
     * are equal.
     * @return A boolean value is being returned, indicating whether the current object is equal to the
     * object passed as an argument.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WorldObject)) {
            return false;
        }
        WorldObject other = (WorldObject) obj;
        if (name == null) {
            if (other.name != null) {
                return false;
            }
        }
        return this.name.equals(other.name) 
            && this.x == other.getX()
            && this.y == other.getY();
    }

    public void clear() {
        inhabitants.clear();
        neighbours.clear();
    }

    public Set<String> getNeighbourStrings() {
        return neighbourStrings;
    }

    public String neighboursToString() {
       return neighbourStrings.toString();
    }

    @Override
    public String toString() {
        return name;
    }

    public enum Type{
        SETTLEMENT,
        PATH;
    }

   
       
}
