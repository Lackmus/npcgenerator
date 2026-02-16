package com.example.NPCModel;

import java.util.List;

public interface NPC {

    void addNPC(NPC npc);

    void setName(String name);

    void setMovable(boolean movable);

    boolean getMovable();

    List<NPC> getAllNpcs();

    NPC getNpc(NPC npc);

    int getLoyalty();

    String getDescription();

    boolean isGroup();

    List<NPC> getNpcList();

    void removeNPC(NPC npc);

    Object getFaction();

    Object getName();
    
}
