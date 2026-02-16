package com.example.NPCView;

import java.util.List;

import com.example.NPCController.NPCEditController;

import javafx.application.Platform;

public interface NPCEditView {
    void showEditDialog();

    void updateNameField(String generatedName);
    void updateAppearanceField(String generatedName);
    void updateTraitsField(String generatedName);
    void updateNotesField(String notes);
    void updateCombatstrengthField(String combatStrength);
    void updateTradeValueField(String marketValue);
    void updateLoyaltyField(String loyalty);

    void updateSpeciesComboBox(List<String> speciesList);
    void updateSpeciesComboboxValue(String species);

    void updateTypeCombobox(List<String> typeList);
    void updateTypeComboboxValue(String type);

    void updateFactionCombobox(List<String> factionNameList);
    void updateFactionComboboxValue(String faction);

    void updateSpeciesFactionCombobox(List<String> factionNameList);
    void updateSpeciesFactionComboBoxValue(String faction);

    void showAlert(String title, String content);
    /**
     * The function `runOnUIThread` runs a given `Runnable` on the JavaFX Application Thread.
     * 
     * @param runnable The `runnable` parameter is an object that represents a block of code that can
     * be executed. It typically contains the code that you want to run on the UI thread.
     */
    default void runOnUIThread(Runnable runnable) {
        Platform.runLater(runnable);
    }

    void setController(NPCEditController npcEditController);
}
