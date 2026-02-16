package com.example.NPCView;

import com.example.NPCController.NPCListController;

public interface NPCListView {

    void updateDescriptionLabel(String string);

    void updateList();

    void setController(NPCListController groupNPCListController);

    void showListDialog();

}
