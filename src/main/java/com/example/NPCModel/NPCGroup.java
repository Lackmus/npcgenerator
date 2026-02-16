package com.example.NPCModel;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

//import com.example.WorldObject;

public class NPCGroup implements NPC{
    
    private List<NPC> npcList;

    private String name;
    private String faction;
    private String type;
    private boolean movable;

    public NPCGroup(String name, String faction, String type) {
        this.name = name;
        this.faction = faction;
        this.type = type;
        npcList = new ArrayList<>();
    }

    public boolean isGroup(){
        return true;
    }

    public void setFaction(String faction){
        this.faction = faction;
    }
    
    public String getFaction(){
        return faction;
    }
 
    public void addNPC(NPC npc){
        npcList.add(npc);
    }

    public void removeNPC(NPC npc){
        npcList.remove(npc);
    }

    @Override
    public List<NPC> getAllNpcs() {
        return npcList.stream()
            .flatMap(npc -> npc.getAllNpcs().stream())
            .collect(Collectors.toList());
    }

    public List<NPC> getNpcList() {
        return npcList;
    }
    /*
    @Override
    public void moveNPC(WorldObject destination){
        super.moveNPC(destination);
        for(int i = 0; i < npcList.size();i++){
            NPC npc = npcList.get(i);
            npc.setOrigin(npc.getCurrentLocation());
            npc.setCurrentLocation(destination);
        }
    }
    */
    @Override
    public NPC getNpc(NPC npc){
        NPC found = this.getNpc(npc);
        return found != null ? this : npcList.stream()
            .filter(n -> n.getNpc(npc) != null)
            .findFirst()
            .orElse(null);
    }

    @Override
    public int getLoyalty() {
        int groupLoyalty = npcList.stream().mapToInt(NPC::getLoyalty).sum();
        return groupLoyalty < 0 ? -1 : groupLoyalty; 
    }

    @Override
    public String toString() {
        return super.toString();        
    }
    
    @Override
    public String getDescription(){ 
        String npcString = npcList.stream().map(NPC::toString)
            .collect(Collectors.joining("\n"));

        return "Name: " + this.getName() + "\nType: " + this.getType() + "\n\n" + npcString;
    }

    private String getType() {
        return this.type;
    }

    public String getName() {
        return this.name;
    }

    public void clear(){
        npcList = List.of();
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void setMovable(boolean movable) {
        this.movable = movable;
    }

    @Override
    public boolean getMovable() {
        return movable;
    }
}
