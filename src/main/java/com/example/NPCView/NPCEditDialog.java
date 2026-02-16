package com.example.NPCView;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import com.example.NPCController.NPCEditController;

public class NPCEditDialog implements NPCEditView{

    private static final String BUTTON_GENERATE_NAME = "Generate Name";
    private static final String BUTTON_GENERATE_APPEARANCE = "Generate Appearance";
    private static final String BUTTON_GENERATE_TRAITS = "Generate Traits";
    private static final String BUTTON_RANDOMIZE = "Randomize";
    private static final String BUTTON_SAVE = "Save";
    
    private NPCEditController npcEditController;

    private TextField nameField;
    private TextField combatStrengthField;
    private TextField tradeValueField;
    private TextField loyaltyField;

    private TextArea traitsField;
    private TextArea appearanceField;
    private TextArea notesField;

    private ComboBox<String> typeComboBox;
    private ComboBox<String> speciesComboBox;
    private ComboBox<String> factionComboBox;
    private ComboBox<String> speciesFactionComboBox;

    private Button generateNameButton;
    private Button generateAppearanceButton;
    private Button generateTraitsButton;
    private Button randomizeButton;
    private Button saveButton;

    private Stage editStage;
    
    public NPCEditDialog() {
    }

    public void setController(NPCEditController npcEditController) {
        this.npcEditController = npcEditController;
    }
   
    public void showEditDialog() {
        editStage = initializeEditStage();
        GridPane gridPane = initializeGridPane();
        initializeComboBoxes();
        initializeTextFields();
        initializeButtons();
        initializeLabelsAndFields(gridPane);

        Scene editScene = createEditScene(gridPane);
        setDefaultButton(editScene);

        showAndHandleEvents(editStage, editScene);
    }

    private Stage initializeEditStage() {
        editStage = new Stage();
        editStage.initModality(Modality.APPLICATION_MODAL);
        editStage.setTitle("Edit NPC");
        return editStage;
    }

    private GridPane initializeGridPane() {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        return gridPane;
    }

    private void initializeComboBoxes() {
        typeComboBox = initializeComboBox(npcEditController.getTypeList(), npcEditController.getType(), 150, npcEditController::handleTypeChange);
        factionComboBox = initializeComboBox(npcEditController.getFactionNameList(), npcEditController.getFaction(), 150,npcEditController::handleFactionChange);
        speciesFactionComboBox = initializeComboBox(npcEditController.getFactionNameList(), npcEditController.getSpeciesFaction(), 150, npcEditController::handleSpeciesFactionChange);
        speciesComboBox = initializeComboBox(npcEditController.getSpeciesList(speciesFactionComboBox.getValue()), npcEditController.getSpecies(), 150, npcEditController::handleSpeciesChange);
    }

    private ComboBox<String> initializeComboBox(List<String> items, String initialValue, double prefWidth, Consumer<String> changeHandler) {
        ComboBox<String> comboBox = new ComboBox<>(FXCollections.observableArrayList(items));
        comboBox.setPrefWidth(prefWidth);
        comboBox.setValue(initialValue);
        comboBox.valueProperty().addListener((observable, oldValue, newValue) ->
            Optional.ofNullable(newValue).ifPresent(changeHandler)
        );
        return comboBox;
    }

    private void initializeTextFields() {
        nameField = createTextField(npcEditController.getName(), 150);
        traitsField = createTextArea(npcEditController.getTraits(), 150, 45);
        appearanceField = createTextArea(npcEditController.getAppearance(), 150, 130);
        combatStrengthField = createTextField(npcEditController.getCombatStrength(), 150);
        tradeValueField = createTextField(npcEditController.getTradeValue(), 150);
        loyaltyField = createTextField(npcEditController.getLoyalty(), 150);
        notesField = createTextArea(npcEditController.getNotes(), 150, 130);
    }

    private TextField createTextField(String initialValue, double prefWidth) {
        TextField textField = new TextField(initialValue);
        textField.setPrefWidth(prefWidth);
        return textField;
    }
    
    private TextArea createTextArea(String initialValue, double prefWidth, double prefHeight) {
        TextArea textArea = new TextArea(initialValue);
        textArea.setPrefWidth(prefWidth);
        textArea.setPrefHeight(prefHeight);
        textArea.setWrapText(true);
        return textArea;
    }

    private void initializeLabelsAndFields(GridPane gridPane) {    
        addLabelAndField(gridPane, "Name:", nameField, 1, 0);
        addLabelAndField(gridPane, "Faction:", factionComboBox, 1, 1);
        addLabelAndField(gridPane, "Species:", speciesComboBox, 1, 2);
        addLabelAndField(gridPane, "Type:", typeComboBox, 1, 3);
        addLabelAndField(gridPane, "Traits:", traitsField, 1, 4);
        addLabelAndField(gridPane, "Appearance:", appearanceField, 1, 5);
        addLabelAndField(gridPane, "Combat Strength:", combatStrengthField, 1, 6);
        addLabelAndField(gridPane, "Market Value:", tradeValueField, 1, 7);
        addLabelAndField(gridPane, "Loyalty:", loyaltyField, 1, 8);
        addLabelAndField(gridPane, "Notes:", notesField, 1, 9,2);
        addControlButton(gridPane, saveButton, 1, 10);

        addControlButton(gridPane, generateNameButton, 2, 0);
        addLabelAndField(gridPane, "", speciesFactionComboBox, 2, 2);
        addControlButton(gridPane, generateTraitsButton, 2, 4);
        addControlButton(gridPane, generateAppearanceButton, 2, 5);
        addControlButton(gridPane, randomizeButton, 2, 10);
    }
    
    private void addLabelAndField(GridPane gridPane, String labelText, Control control, int columnIndex, int rowIndex) {
        addLabelAndField(gridPane, labelText, control, columnIndex, rowIndex, 1);
    }
    
    private void addLabelAndField(GridPane gridPane, String labelText, Control control, int columnIndex, int rowIndex, int columnSpan) {
        gridPane.add(new Label(labelText), 0, rowIndex);
        gridPane.add(control, columnIndex, rowIndex);
        GridPane.setColumnSpan(control, columnSpan); 
    }
    
    private void addControlButton(GridPane gridPane, Button button, int columnIndex, int rowIndex) {
        gridPane.add(button, columnIndex, rowIndex);
        button.setPrefWidth(150);
    }

    private void initializeButtons() {
        generateNameButton = createButton(BUTTON_GENERATE_NAME, event -> npcEditController.handleNameGeneration(speciesComboBox.getValue()));
        generateAppearanceButton = createButton(BUTTON_GENERATE_APPEARANCE, event -> npcEditController.handleAppearanceGeneration(typeComboBox.getValue()));
        generateTraitsButton = createButton(BUTTON_GENERATE_TRAITS, event -> npcEditController.handleTraitsGeneration(typeComboBox.getValue()));
        randomizeButton = createButton(BUTTON_RANDOMIZE, event -> npcEditController.randomize());
        saveButton = createButton(BUTTON_SAVE, event -> saveAction());
    }

    private void saveAction() {
        Optional<ButtonType> result = showConfirmationDialog("Save Confirmation", "Are you sure you want to save the changes?");
        if (result.isPresent() && result.get() == ButtonType.OK) {
            npcEditController.updateNPCProperties(
                nameField.getText(),
                factionComboBox.getValue(),
                speciesFactionComboBox.getValue(),
                speciesComboBox.getValue(),
                typeComboBox.getValue(),
                traitsField.getText(),
                appearanceField.getText(),
                combatStrengthField.getText(),
                tradeValueField.getText(),
                loyaltyField.getText(),
                notesField.getText()
            );
        }
    }

    private Button createButton(String text, EventHandler<ActionEvent> eventHandler) {
        Button button = new Button(text);
        button.setPrefWidth(150);
        button.setOnAction(eventHandler);
        return button;
    }

    private Scene createEditScene(GridPane gridPane) {
        Scene editScene = new Scene(gridPane, 450, 500);
        return editScene;
    }

    private void setDefaultButton(Scene editScene) {
        editScene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) {
                saveButton.fire();
            }
        });
    }

    private void showAndHandleEvents(Stage editStage, Scene editScene) {
        editStage.setScene(editScene);
        editStage.showAndWait();
    }

    @Override
    public void updateSpeciesComboBox(List<String> speciesList) {
        runOnUIThread(() -> speciesComboBox.getItems().clear());
        runOnUIThread(() -> speciesComboBox.getItems().addAll(speciesList)); 
    }

    @Override
    public void updateTypeCombobox(List<String> typeList) {
        runOnUIThread(() -> typeComboBox.getItems().clear());
        runOnUIThread(() -> typeComboBox.getItems().addAll(typeList));
    }

    @Override
    public void updateFactionCombobox(List<String> factionNameList) {
        runOnUIThread(() -> factionComboBox.getItems().clear());
        runOnUIThread(() -> factionComboBox.getItems().addAll(factionNameList));
    }

    @Override
    public void updateSpeciesFactionCombobox(List<String> factionNameList) {
        runOnUIThread(() -> speciesFactionComboBox.getItems().clear());
        runOnUIThread(() -> speciesFactionComboBox.getItems().addAll(factionNameList));
    }

    @Override
    public void updateNameField(String generatedName) {
        runOnUIThread(() -> nameField.setText(generatedName));
    }

    @Override
    public void updateAppearanceField(String generatedAppearance) {
        runOnUIThread(() -> appearanceField.setText(generatedAppearance));
    }

    @Override
    public void updateTraitsField(String generatedTraits) {
        runOnUIThread(() -> traitsField.setText(generatedTraits));
    }

    @Override
    public void updateNotesField(String notes) {
        runOnUIThread(() -> notesField.setText(notes));
    }

    @Override
    public void updateCombatstrengthField(String combatStrength) {
        runOnUIThread(() -> combatStrengthField.setText(combatStrength));
    }

    @Override
    public void updateTradeValueField(String marketValue) {
        runOnUIThread(() -> tradeValueField.setText(marketValue));
    }

    @Override
    public void updateLoyaltyField(String loyalty) {
        runOnUIThread(() -> loyaltyField.setText(loyalty));
    }

    @Override
    public void updateSpeciesComboboxValue(String species) {
        runOnUIThread(() -> speciesComboBox.setValue(species));
    }

    @Override
    public void updateTypeComboboxValue(String type) {
        runOnUIThread(() -> typeComboBox.setValue(type));
    }

    @Override
    public void updateSpeciesFactionComboBoxValue(String faction) {
        runOnUIThread(() -> speciesFactionComboBox.setValue(faction));
    }

    @Override
    public void updateFactionComboboxValue(String faction) {
        runOnUIThread(() -> factionComboBox.setValue(faction));
    }
    
    @Override
    public void showAlert(String title, String content) {
        Alert.AlertType alertType = Alert.AlertType.INFORMATION;

        if ("Error".equals(title)) {
            alertType = Alert.AlertType.ERROR;
        }

        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
        if (!"Error".equals(title)) {
            editStage.close();        
        }
    }

    private Optional<ButtonType> showConfirmationDialog(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        return alert.showAndWait();
    }
} 