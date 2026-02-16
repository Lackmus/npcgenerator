package com.example.NPCModel;

import java.util.List;
//import java.util.LinkedList;
//import java.util.Queue;
import java.util.Random;

//import com.example.WorldObject;

public class NPCComponent implements NPC{

    private String name;
    private String description;
    private String species;
    private String faction;
    private String speciesFaction;
    private String type;
    private String traits;
    private String appearance;
    private String notes;

    private int combatStrength;
    private int tradeValue;
    private int loyalty;

    private boolean movable;
    /*
    private WorldObject currentLocation;
    private WorldObject origin;
    private WorldObject destination;
    private Queue<WorldObject> destinationPath;
    */
    public NPCComponent(String name, String species, String faction, String type,String traits, String appearance) {
        this.name = name;
        this.faction = faction;
        this.speciesFaction = faction;
        this.type = type;
        this.species = species;
        this.traits = traits;
        this.appearance = appearance;

        notes = "";
        combatStrength = 0;
        tradeValue = 0;
        loyalty = new Random().nextInt(100);
        movable = true;
        /*
        this.origin = origin;
        this.currentLocation = origin;
        this.destination = currentLocation;
        this.destinationPath = new LinkedList<>();
        */
    }

    public boolean isGroup(){
        return false;
    }

    public void addNPC(NPC npc){}

    public void removeNPC(NPC npc){}

    public NPC getNpc(NPC npc){
        return this.equals(npc) ? npc : null;
    }

    public List<NPC> getAllNpcs() {
        return List.of(this);
    }

    public List<NPC> getNpcList() {
        return List.of(this);
    }

    public void setMovable(boolean movable){
        this.movable = movable; 
    }

    public boolean getMovable(){
        return movable; 
    }

    public void setName(String name) {
        this.name = name;
    }   

    public String getName() {
        return name;
    }

    public void setFaction(String faction) {
        this.faction = faction;
    }

    public String getFaction() {
        return faction;
    }

    public void setSpeciesFaction(String speciesFaction) {
        this.speciesFaction = speciesFaction;
    }

    public String getSpeciesFaction() {
        return speciesFaction;
    }

    public void setType(String type){
        this.type = type;
    }

    public String getType(){
        return type;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getSpecies() {
        return species;
    }  

    public void setTraits(String traits){
        this.traits = traits;
    }
   
    public String getTraits(){
        return traits;
    }

    public void setAppearance(String appearance){
        this.appearance = appearance;
    }

    public String getAppearance(){
        return appearance;
    }

    public void setNotes(String notes){
        this.notes = notes;
    }

    public String getNotes(){
        return notes;
    }

    public  void setCombatStrength(int combatStrength){
        this.combatStrength = combatStrength;
    }

    public int getCombatStrength() {
        return combatStrength;
    }

    public void setTradeValue(int tradeValue){
        this.tradeValue = tradeValue;
    }

    public int getTradeValue() {
        return tradeValue;
    }

    public void setLoyalty(int loyalty){
        this.loyalty = loyalty;
    }

    public int getLoyalty() {
        return loyalty;
    }
    /*
    public void setOrigin(WorldObject origin) {
        this.origin = origin;
    }

    public WorldObject getOrigin() {
        return origin;
    }

    public WorldObject getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(WorldObject currentLocation) {
        this.currentLocation = currentLocation;
    }

    public void setDestination(WorldObject destination){
        this.destination = destination;
    }

    public WorldObject getDestination() {
        return destination;
    }

    public void addDestination(WorldObject destination){
        if(!destinationPath.contains(destination)){
            destinationPath.add(destination);
        }
    }

    public void setDestinationPath(Queue<WorldObject> destinationPath) {
        this.destinationPath = destinationPath;
    }

    public Queue<WorldObject> getDestinationPath() {
        return destinationPath;
    }

    public void clearDestinationPath(){
        destinationPath.clear();
    }

    public void moveNPC(WorldObject destination){
        if (!movable) return;
        setOrigin(currentLocation);
        setCurrentLocation(destination);
        currentLocation.addNPC(this);
        origin.removeNPC(this);
        System.out.println("NPC: " + name + " moved from " + getOrigin().getName() + " to " + currentLocation.getName()); 
    }
    */
    private String getCombatStrengthDescription() {
        return combatStrength == 0 ? "" :"\nCombatstrength: " + 
        (
            combatStrength < 25 ? "Very weak" : 
            combatStrength < 50 ? "Weak" : 
            combatStrength < 75 ? "Moderate" : 
            combatStrength < 90 ? "Strong" : "Very strong"
        );
    }

    private String getTradeValueDescription() {
        return tradeValue == 0 ? "" : "\nTradevalue: " + 
        (
            tradeValue < 25 ? "Very low" : 
            tradeValue < 50 ? "Low" : 
            tradeValue < 75 ? "Moderate" : 
            tradeValue < 90 ? "High" : "Very high"
        );
    }

    private String getLoyaltyDescription() {
        return loyalty < 10 ? "disloyal" : 
            loyalty < 30 ? "unreliable" : 
            loyalty < 75 ? "loyal" : "devoted";
    }
    
    public String getDescription() {
        String loyaltyString = getLoyaltyDescription();
        String combatStrengthString = getCombatStrengthDescription();
        String tradeValueString = getTradeValueDescription();
        return "Name: " + name + 
               "\nSpecies: " + species + 
               "\nType: " + type +
               "\nLoyalty: " + loyaltyString + " to " + faction +
               "\nTraits: " + traits +
               "\nAppearance: " + appearance +
               combatStrengthString +
               tradeValueString +
               (notes.equals("")? notes : 
               "\nNotes: " + notes);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (!(obj instanceof NPC))
            return false;
        if (obj == this)
            return true;
        return this.name.equals(((NPC) obj).getName()) 
            && this.faction.equals(((NPC) obj).getFaction())
           // && this.origin.equals(((NPC) obj).getOrigin())
            && this.description.equals(((NPC) obj).getDescription());
    }
    
    @Override
    public String toString() {
        return name + ", " +  type + ", " + faction;        
    }

    public void clear() {}
}