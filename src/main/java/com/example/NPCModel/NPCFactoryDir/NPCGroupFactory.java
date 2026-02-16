package com.example.NPCModel.NPCFactoryDir;


import com.example.NPCModel.NPC;
import com.example.NPCModel.NPCGroup;
import com.example.NPCModel.NPCtypes.NPCGroupType;
import com.example.NPCModel.NPCtypes.NPCType;

public class NPCGroupFactory {

    private NPCGroupFactory() {
    
    }


    public static NPCGroup createNPC(String faction, NPCGroupType type){
        String armyName = "Army of " + faction; 
        NPCGroup npc = new NPCGroup(armyName, faction, type.name());
            switch(type){
            case Army:
            
            addNPCs(npc, faction, NPCType.factionsoldier,5);
        
            break;
            case Caravan:
                String caravanName = "Caravan of " + faction;
                npc = new NPCGroup(caravanName,faction, type.name());
                
                npc.setName(caravanName);

                addNPCs(npc, faction, NPCType.trader,2);
                addNPCs(npc, faction, NPCType.mercenary,2);
                
            break;
            case Patrol:
                String patrolName = "Patrol of " + faction;
                npc = new NPCGroup(patrolName, faction, type.name());
    
            break;
            case Church:
                String churchName = "Church of " + faction;
                npc = new NPCGroup(churchName, faction, type.name());
                npc.setName("Church of " + faction);
            break;
            case Inhabitants:
                npc = new NPCGroup("inhabitantsName", faction, type.name());
                npc.addNPC(NPCFactory.createNPC(faction, NPCType.healer));
                npc.addNPC(NPCFactory.createNPC(faction, NPCType.trader));
                npc.addNPC(NPCFactory.createNPC(faction, NPCType.mercenary));
                npc.setMovable(false);
            break;
        }
        return npc;
    }

    private static void addNPCs(NPC npcGroup, String faction, NPCType type, int count){
        for(int i = 0; i < count; i++){
            NPC npc = NPCFactory.createNPC(faction, type);
            npcGroup.addNPC(npc);
        }
    }

}
