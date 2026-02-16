package com.example.NPCView;

import com.example.NPCController.NPCListController;
import com.example.NPCModel.NPC;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class NPCListDialog implements NPCListView{

    private ListView<NPC> npcListView;
    private Label descriptionLabel;
    private VBox descriptionLabelVbox;
    private Button editButton;
    private Button createButton;
    private Button removeButton;

    private NPCListController npcListController;

    private static final int SCENE_WIDTH = 700;
    private static final int SCENE_HEIGHT = 300;

    public NPCListDialog() {
    }

    public void setController(NPCListController npcListController) {
        this.npcListController = npcListController;
    }

    @Override
    public void showListDialog(){
        Stage stage = new Stage();
        Scene scene = new Scene(initializeBorderPane(), SCENE_WIDTH, SCENE_HEIGHT);
        stage.setScene(scene);
        stage.setTitle("NPC List View");
        stage.setResizable(true);
        stage.show();
    }

    public BorderPane initializeBorderPane() {
        // Initialize UI components
        initializeDescriptionLabel();
        initializeButtons();
        initializeListView();   

        ToolBar toolBar = new ToolBar(editButton, createButton, removeButton);

        BorderPane root = new BorderPane();
        root.autosize();
        root.setLeft(npcListView);
        root.setCenter(descriptionLabelVbox);
        root.setBottom(toolBar);

        return root;
    }

    private void initializeButtons() {
        editButton = new Button("Edit");
        editButton.setOnAction(event -> npcListController.editNPC(npcListView.getSelectionModel().getSelectedItem()));

        createButton = new Button("Create");
        createButton.setOnAction(event -> npcListController.createNPC());

        removeButton = new Button("Remove");
        removeButton.setOnAction(event -> npcListController.removeNPC(npcListView.getSelectionModel().getSelectedItem()));
    }

    private void initializeDescriptionLabel() {
        descriptionLabel = new Label();
        descriptionLabel.setPrefWidth(300);
        descriptionLabel.setWrapText(true);

        TextFlow descriptionLabelTextFlow = new TextFlow(descriptionLabel);

        descriptionLabelVbox = new VBox(10, descriptionLabelTextFlow);
        descriptionLabelVbox.setPadding(new Insets(10));
    }

    private void initializeListView() {
        npcListView = new ListView<>();
        npcListView.getItems().setAll(FXCollections.observableArrayList(npcListController.getNpcList()));
        npcListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            npcListController.updateDescriptionLabel(newValue);
        });
        npcListView.setPrefWidth(350);
    }


    public void updateDescriptionLabel(String description) {
        descriptionLabel.setFont(Font.font("Calibri", 14));
        descriptionLabel.setGraphic(createBoldText(description,
            "Name:", "Species:", "Type:","Loyalty:","Traits", "Appearance:",
            "Weapon:","Armor:","Notes:","Combatstrength:", "Tradevalue:"));

    }

    public void updateList(){
        ObservableList<NPC> npcList = FXCollections.observableArrayList(npcListController.getNpcList());
        npcListView.getItems().setAll(npcList);
    }

    private TextFlow createBoldText(String originalText, String... textToBeBold) {
        TextFlow textFlow = new TextFlow();

        int currentIndex = 0;

        for (String boldText : textToBeBold) {
            int startIndex = originalText.indexOf(boldText, currentIndex);

            if (startIndex != -1) {
                // Create a Text node for the regular text before the bold substring
                Text beforeText = new Text(originalText.substring(currentIndex, startIndex));
                textFlow.getChildren().add(beforeText);

                // Create a Text node for the bold substring
                Text boldTextNode = new Text(originalText.substring(startIndex, startIndex + boldText.length()));
                boldTextNode.setFont(Font.font("Calibri", FontWeight.BOLD, 14));
                textFlow.getChildren().add(boldTextNode);

                currentIndex = startIndex + boldText.length();
            }
        }

        if (currentIndex < originalText.length()) {
            // Create a Text node for any remaining regular text
            Text remainingText = new Text(originalText.substring(currentIndex));
            textFlow.getChildren().add(remainingText);
        }
        return textFlow;
    }
}