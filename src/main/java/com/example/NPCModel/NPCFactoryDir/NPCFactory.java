package com.example.NPCModel.NPCFactoryDir;

import com.example.NPCModel.NPCComponent;
import com.example.NPCModel.NPCtypes.NPCType;

public class NPCFactory {

    private NPCFactory(){}

    public static NPCComponent createNPC(String faction, NPCType type){
        String species = NPCUtil.getRandomSpecies(faction);
        String name = NPCUtil.getRandomName(species);
        String traits = NPCUtil.makeTraits(type);
        String appearance = NPCUtil.makeAppearance(type);
        NPCComponent npc = new NPCComponent(name, species, faction, type.name(),traits,appearance);
        NPCUtil.randomTradeCombatValue(npc);
        return npc;
    }    
}
