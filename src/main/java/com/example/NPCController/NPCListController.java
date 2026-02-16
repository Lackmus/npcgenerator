package com.example.NPCController;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.NPCModel.NPC;
import com.example.NPCView.NPCEditDialog;
import com.example.NPCView.NPCEditView;
import com.example.NPCView.NPCListDialog;
import com.example.NPCView.NPCListView;

public class NPCListController {
    private NPC rootGroupNPC;
    private NPCListView npcListView;
    private NPCEditView npcEditDialog;
    private NPCEditController npcEditController;

    private final Logger logger = LoggerFactory.getLogger(NPCListController.class);

    public NPCListController(NPC rootGroupNPC, NPCListView npcListView ) {
        this.rootGroupNPC = rootGroupNPC;
        this.npcListView = npcListView;
        npcEditDialog = new NPCEditDialog();
    }

    public void editNPC(NPC npc) {
        if (npc != null) {
            if(npc.isGroup()){
                initializeNPCListDialog(npc);
            } else {
                initializeNPCEditDialog(npc);
            }
        } else {
            logger.warn("No NPC selected to edit.");
        }
    }

    private void initializeNPCListDialog(NPC npcGroup) {
        try{
            NPCListView npcGroupListView = new NPCListDialog();
            NPCListController groupNPCListController  = new NPCListController(npcGroup, npcGroupListView);
            npcGroupListView.setController(groupNPCListController);
            npcGroupListView.showListDialog();
            updateListAndDescription();
        } catch (NullPointerException e) {
            logger.error("Null value encountered during NPC list dialog initialization", e);
            // Handle or log the exception as needed
        } catch (RuntimeException e) {
            logger.error("Runtime error encountered during NPC list dialog initialization", e);
            // Handle or log the exception as needed
        } catch (Exception e) {
            logger.error("Unexpected error encountered during NPC list dialog initialization", e);
            // Handle or log the exception as needed
        }
    }

    private void initializeNPCEditDialog(NPC npc) {   
        try{
            openNPCEditDialog(npc);
            updateListAndDescription();
        } catch (NullPointerException e) {
            logger.error("Null value encountered during NPC edit dialog initialization", e);
            // Handle or log the exception as needed
        } catch (RuntimeException e) {
            logger.error("Runtime error encountered during NPC edit dialog initialization", e);
            // Handle or log the exception as needed
        } catch (Exception e) {
            logger.error("Unexpected error encountered during NPC edit dialog initialization", e);
            // Handle or log the exception as needed
        }
    }

    public void createNPC() {
        try {
            openNPCEditDialog(null);
            NPC newNPC = npcEditController.getNPC();
            if (newNPC != null) {
                rootGroupNPC.addNPC(newNPC);
                updateListAndDescription();
            }
        } catch (Exception e) {
            logger.error("Error during Create NPC", e);
            // Handle or log the exception as needed
        }
    }

    private void updateListAndDescription() {
        if (npcListView != null) {
            npcListView.updateDescriptionLabel("");
            npcListView.updateList();
        }
    }

    private void openNPCEditDialog(NPC npc){
        npcEditController = new NPCEditController(npc, npcEditDialog);
        npcEditDialog.setController(npcEditController);
        npcEditDialog.showEditDialog();  
    }

    public void updateDescriptionLabel(NPC npc){
        if(npc != null)
            npcListView.updateDescriptionLabel(npc.getDescription());
    }

    public void removeNPC(NPC npc) {
        if (npc != null) {
            rootGroupNPC.removeNPC(npc);
            npcListView.updateList();
        } else {
            logger.warn("No NPC selected to remove.");
        }
    }

    public List<NPC> getNpcList() {
        return rootGroupNPC.getNpcList();
    }
}