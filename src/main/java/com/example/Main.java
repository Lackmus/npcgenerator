package com.example;

import com.example.NPCController.NPCListController;
import com.example.NPCModel.NPC;
import com.example.NPCModel.NPCFactoryDir.NPCGroupFactory;
import com.example.NPCModel.NPCtypes.NPCGroupType;
import com.example.NPCView.NPCListDialog;
import com.example.NPCView.NPCListView;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Instantiate the controller
        LoadedModule.loadModule("Root");

        String faction = LoadedModule.getFactionNameList().get(0);
        NPC inhabitants = NPCGroupFactory.createNPC(faction, NPCGroupType.Inhabitants);
        inhabitants.addNPC(NPCGroupFactory.createNPC(faction, NPCGroupType.Army));
        System.out.println(inhabitants);

        NPCListView npcListView = new NPCListDialog();
        NPCListController npcListController = new NPCListController(inhabitants,npcListView);
        npcListView.setController(npcListController);
        npcListView.showListDialog();
    }

    public static void main(String[] args) {
        launch(args);
    }
}