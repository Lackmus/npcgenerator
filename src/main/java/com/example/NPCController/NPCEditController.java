package com.example.NPCController;

import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.NPCModel.NPC;
import com.example.NPCModel.NPCComponent;
import com.example.NPCModel.NPCFactoryDir.NPCFactory;
import com.example.NPCModel.NPCFactoryDir.NPCUtil;
import com.example.NPCModel.NPCtypes.NPCType;
import com.example.NPCView.NPCEditView;

public class NPCEditController  {

    private NPCEditView npcEditView;
    private NPCComponent npc;
    private NPCRandomizer npcRandomizer;
    private static final int MAX_VALUE = 100;

    private final Logger logger = LoggerFactory.getLogger(NPCEditController.class);

    public NPCEditController(NPC npc, NPCEditView npcEditView) {
        this.npc = (NPCComponent)npc;
        this.npcEditView = npcEditView;
        this.npcRandomizer = new NPCRandomizer();
    }

    /**
     * Updates the properties of the NPC with the provided values.
     *
     * @param name The name of the NPC.
     * @param species The species of the NPC.
     * @param type The type of the NPC.
     * @param traits The traits of the NPC.
     * @param appearance The appearance of the NPC.
     * @param faction The faction of the NPC.
     * @param speciesFaction The species faction of the NPC.
     * @param combatStrength The combat strength of the NPC.
     * @param marketValue The market value of the NPC.
     * @param loyalty The loyalty of the NPC.
     * @param notes The notes of the NPC.
     */
    public void updateNPCProperties(String name, String faction, String speciesFaction,
            String species, String type, String traits, String appearance, String combatStrength, 
            String tradeValue, String loyalty, String notes
    ){ 
        if(name == null || name.equals("") || faction == null || faction.equals("") ||
            speciesFaction == null || speciesFaction.equals("") || 
            species == null || species.equals("") || type == null || type.equals("") ||
            traits == null || traits.equals("") || appearance == null || 
            appearance.equals("") || combatStrength == null ||
            combatStrength.equals("") || tradeValue == null || 
            tradeValue.equals("") || loyalty == null || loyalty.equals("") 
            //|| notes == null || notes.equals("")
        ){  
            npcEditView.showAlert("Error", "No empty Textfields allowed.");
            return;
        }
        
        if(npc == null){
            npc = NPCFactory.createNPC(faction, NPCType.valueOf(type));
        }

        setName(name);
        setSpeciesFaction(speciesFaction);
        setSpecies(species);
        setType(type);
        setTraits(traits);
        setAppearance(appearance);
        setFaction(faction);
        setCombatStrength(combatStrength);
        setMarketValue(tradeValue);
        setLoyalty(loyalty);
        setNotes(notes);

        npcEditView.showAlert("Success!", "NPC properties updated successfully.");
    }

    /**
     * The function `handleFactionChange` takes a new faction as input, shuffles a list of species
     * associated with that faction, and updates the species combo box in the NPC edit view with a
     * randomly selected species.
     * 
     * @param newFaction The `newFaction` parameter is a `String` representing the new faction that a
     * character or NPC (non-player character) belongs to.
     */
    public void handleSpeciesFactionChange(String newFaction) {
        try {
            if (newFaction.isEmpty() || newFaction == null) 
               return;

            List<String> speciesList = getSpeciesList(newFaction);
            Collections.shuffle(speciesList);

            npcEditView.updateSpeciesComboBox(speciesList);

            String selectedSpecies = npcRandomizer.getRandomSpecies(speciesList);
            
            if (selectedSpecies!= null) {
                npcEditView.updateSpeciesComboboxValue(selectedSpecies);
                npcEditView.updateNameField(npcRandomizer.getRandomName(selectedSpecies));
            }
        } catch (Exception e) {
            logger.error("An error occurred while handling faction change: " + e.getMessage());
        }
    }

    public void handleFactionChange(String newFaction){

    }

    public List<String> getTypeList(){
        return NPCUtil.getTypeList();
    }

    public void handleSpeciesChange(String species){
        npcEditView.updateNameField(npcRandomizer.getRandomName(species));
    }

    public void handleTypeChange(String typeString){
        npcEditView.updateAppearanceField(npcRandomizer.getRandomAppearance(typeString));
        npcEditView.updateTraitsField(npcRandomizer.getRandomTraits(typeString));

        npcEditView.updateCombatstrengthField(npcRandomizer.getRandomValue(NPCUtil.isSoldier(NPCType.valueOf(typeString))));
        npcEditView.updateTradeValueField(npcRandomizer.getRandomValue(NPCUtil.isTrader(NPCType.valueOf(typeString))));
    }

    public void handleNameGeneration(String species){
        npcEditView.updateNameField(npcRandomizer.getRandomName(species));
    }

    public void handleAppearanceGeneration(String typeString){
        npcEditView.updateAppearanceField(npcRandomizer.getRandomAppearance(typeString));
    }

    public void handleTraitsGeneration(String typeString){
        npcEditView.updateTraitsField(npcRandomizer.getRandomTraits(typeString));
    }

    public void randomize() {
        System.out.println();

        String faction = NPCUtil.getRandomFaction();
        npcEditView.updateSpeciesFactionComboBoxValue("");
        npcEditView.updateSpeciesFactionComboBoxValue(faction);
        npcEditView.updateFactionComboboxValue(faction);

        String type = NPCUtil.getRandomType();
        npcEditView.updateTypeComboboxValue(type);

        npcEditView.updateLoyaltyField(npcRandomizer.getRandomValue(true));
    }

    /**
     * The function `checkNumberFormat` parses a string to an integer, checks if it is within a
     * specified range, and handles exceptions accordingly.
     * 
     * @param numberString The `numberString` parameter is a String that represents a number which
     * needs to be checked for its format and range. The `checkNumberFormat` method attempts to parse
     * this String into an Integer and then validates if the number is within a specific range (0 to
     * `MAX_VALUE`). If the number
     * @return The method `checkNumberFormat` returns an `Integer` value. It returns the parsed integer
     * value if it is within the specified range (0 to MAX_VALUE), otherwise it returns `null`.
     */
    public Integer checkNumberFormat(String numberString) {
        try {
            int number = Integer.parseInt(numberString);
            if (number < 0 || number > MAX_VALUE) {
                System.out.println("Number must be between 0 and 100!");
                return null;
            }
            return number;
        } catch (NumberFormatException e) {
            logger.error("Invalid number format: " + numberString);
            return null;
        }
    }
    
    /**
     * The function `isValidString` checks if a given input string contains only valid characters
     * within a specified length limit.
     * 
     * @param input The `isValidString` method checks if the input string contains only valid
     * characters within the specified range of 1 to 150 characters. The valid characters include
     * letters (both uppercase and lowercase), colon, apostrophe, hyphen, period, comma, and space.
     * @return The `isValidString` method returns a boolean value. If the input string matches the
     * specified pattern (consisting of alphabetic characters, colons, apostrophes, hyphens, periods,
     * commas, and spaces with a length between 1 and 150 characters), the method returns `true`.
     * Otherwise, it prints a message indicating that the input is invalid and returns `false`.
     */
    public boolean isValidString(String input) {
        if (input == null){return false;}
        
        String pattern = "^[a-zA-Z:\'-.,\n ]{1,150}$";
        Pattern regex = Pattern.compile(pattern);
        Matcher matcher = regex.matcher(input);
       
        if (matcher.matches()) {
            return true;
        } else {
            logger.error("Invalid Text input: " + input);
            return false;
        }
    }

    public void setName(String name){
        if(isValidString(name))
            npc.setName(name);
    }

    public void setSpecies(String species){
        npc.setSpecies(species);
    }

    public void setType(String type){
        if(isValidString(type))
            npc.setType(type);
    }

    public void setTraits(String trait){
        if(isValidString(trait))
            npc.setTraits(trait);
    }

    public void setAppearance(String appearance){
        if(isValidString(appearance))
            npc.setAppearance(appearance);
    }

    public void setFaction(String faction){
        npc.setFaction(faction);
    }

    private void setSpeciesFaction(String speciesFaction) {
        npc.setSpeciesFaction(speciesFaction);
    }

    public void setCombatStrength(String combatStrength){
        Integer value = checkNumberFormat(combatStrength);
        if(value != null) 
            npc.setCombatStrength(value);
    }

    public void setMarketValue(String tradeValue){
        Integer value = checkNumberFormat(tradeValue);
        if(value != null) 
            npc.setTradeValue(value);
    }

    public void setLoyalty(String loyalty) {
        Integer value = checkNumberFormat(loyalty);
        if(value != null) 
            npc.setLoyalty(value);
    }

    private void setNotes(String notes) {
        if(isValidString(notes))
            npc.setNotes(notes);
    }

     public List<String> getSpeciesList(String faction){
        return NPCUtil.getSpeciesList(faction);
    }
    
    public List<String> getFactionNameList(){
        return NPCUtil.getFactionNameList();
    }  

    public String getName(){
        return npc == null? "":npc.getName();
    }

    public String getSpecies(){
        return npc == null? "":npc.getSpecies();
    }

    public String getType(){
        return npc == null? "":npc.getType();
    }

    public String getTraits(){
        return npc == null? "":npc.getTraits();
    }

    public String getAppearance(){
        return npc == null? "":npc.getAppearance();
    }

    public String getFaction(){
        return npc == null? "":npc.getFaction();
    }

    public String getSpeciesFaction() {
        return npc == null? "":npc.getSpeciesFaction();
    }

    public String getCombatStrength(){
        return npc == null? "":String.valueOf(npc.getCombatStrength());
    }

    public String getTradeValue(){
        return npc == null? "":String.valueOf(npc.getTradeValue());
    }
    
    public String getLoyalty(){
        return npc == null? "":String.valueOf(npc.getLoyalty());
    }

    public String getNotes() {
        return npc == null? "":npc.getNotes();
    }

    public String getDescription(){
        return npc.getDescription();
    }

    public NPC getNPC(){
        return this.npc;
    }

    private void handleException(String message, Exception exception) {
        // Log the error or display a message to the user
        exception.printStackTrace(); // You might want to log this to a logger instead
        npcEditView.showAlert("Error", message);
    }
}