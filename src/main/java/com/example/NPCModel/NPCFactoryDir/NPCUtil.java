package com.example.NPCModel.NPCFactoryDir;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.LoadedModule;
import com.example.NPCModel.NPCComponent;
import com.example.NPCModel.NPCtypes.NPCType;

public class NPCUtil {

    private static final Logger logger = LoggerFactory.getLogger(NPCUtil.class);
    private static final ThreadLocalRandom random = ThreadLocalRandom.current();
    private static final String DEFAULT_STRING = "Default";

    private static final Map<String, List<List<String>>> raceNameMap;
    private static final Map<String, List<String>> factionRaceMap;

    static{
        raceNameMap = LoadedModule.getRaceNameMap();
        factionRaceMap = LoadedModule.getFactionRaceMap();
    }

    public static String getRandomElement(List<String> list) {
        return getRandomElement("", list);
    }

    /**
     * Returns a random element from the given list, excluding elements specified in the attributes.
     *
     * @param attributes The attributes to exclude when selecting a random element.
     * @param list       The list from which to select a random element.
     * @return A random element from the list, excluding those specified in the attributes.
     *         If the list is empty or null, returns the default string.
     * @throws IllegalArgumentException If any of the parameters (attributes or list) is null.
     * @throws NullPointerException     If an unexpected null value is encountered during execution.
     */
    public static String getRandomElement(String attributes, List<String> list) {
        try {
            if (attributes == null || list == null || list.isEmpty()) {
                throw new IllegalArgumentException("NPC, attributes, and list must not be null or empty.");
            }

            List<String> remainingElements = new ArrayList<>(list);

            while (!remainingElements.isEmpty()) {
                int randomIndex = random.nextInt(remainingElements.size());
                String element = remainingElements.get(randomIndex);

                if (!attributes.contains(element)) {
                    return element;
                } else {
                    remainingElements.remove(element);
                }
            }
            return DEFAULT_STRING;
        } catch (IllegalArgumentException | NullPointerException e) {
            logger.error("Invalid arguments in getRandomElement: " + e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("An unexpected error occurred in getRandomElement.", e);
            throw e;
        }
    }

    /**
     * Generates a random name for an NPC based on the provided species.
     *
     * @param species The species of the NPC for which a random name is generated.
     * @return A randomly generated name combining a forename and surname.
     * @throws IllegalArgumentException If the raceNameMap is null or if the species is null.
     * @throws NullPointerException If the raceNames list retrieved from the raceNameMap is null.
     * @throws IllegalArgumentException If the forenameList or surnamesList is null.
     */

    public static String getRandomName(String species) {
        return getRandomName(species, raceNameMap);
    }

    public static String getRandomName(String species, Map<String, List<List<String>>> raceNameMap) {
        if (raceNameMap == null ) {
            throw new IllegalArgumentException("raceNameMap must not be null");
        }

        if (species == null) {
            throw new IllegalArgumentException("species must not be null");
        }
    
        List<List<String>> raceNames = raceNameMap.get(species);

        if (raceNames == null) {
            throw new IllegalArgumentException("species not found in raceNameMap: " + species);
        }
    
        try {
            
            List<String> forenameList = raceNames.get(0);
            List<String> surnamesList = raceNames.get(1);
            
            return getNameFromList(forenameList,surnamesList);

        } catch (NullPointerException | IllegalArgumentException e) {
            logError("Error generating random name for species: " + species, e);
            throw e; 
        }
    }

    /**
     * Generates a random full name by selecting a random forename and surname from the provided lists.
     *
     * @param forenameList A list of forenames to choose from.
     * @param surnamesList A list of surnames to choose from.
     * @return A randomly generated full name in the format "forename surname".
     * @throws IllegalArgumentException If either the forenameList or surnamesList is null.
     * @throws NullPointerException If either the forenameList or surnamesList is empty.
     */
    private static String getNameFromList(List<String> forenamList, List<String> surnamesList){
        String forename = getRandomElement(forenamList);
        String surname = getRandomElement(surnamesList);
        return forename + " " + surname;
    }

    /**
     * The function getRandomSpecies returns a random species from a list based on the input faction.
     * 
     * @param faction The `faction` parameter in the `getRandomSpecies` method is a string that
     * represents the faction for which you want to retrieve a random species.
     * @return The `getRandomSpecies` method returns a randomly selected species from the list of
     * species associated with a specific faction.
     */
    public static String getRandomSpecies(String faction) {
        List<String> factionRaces = getSpeciesList(faction);
        return getRandomElement(factionRaces);
    }

    /**
     * The function getRandomType returns a random element from a list of types.
     * 
     * @return The getRandomType() method returns a random element from a list of types.
     */
    public static String getRandomType() {
        List<String> typeList = getTypeList();
        return getRandomElement(typeList);
    }
    
    /**
     * The function getRandomFaction returns a random faction from a set of factions.
     * 
     * @return A random faction from the factionList set.
     */
    public static String getRandomFaction(){
        Set<String> factionList = factionRaceMap.keySet();
        return factionList.toArray()[random.nextInt(factionList.size())].toString();
    }

    /**
     * The function `getTypeList` returns a list of strings representing the names of NPC types.
     * 
     * @return The `getTypeList` method returns a list of strings containing the names of all the
     * values in the `NPCType` enum.
     */
    public static List<String> getTypeList(){
        return Arrays.stream(NPCType.values())
               .map(NPCType::name)
               .collect(Collectors.toList());
    }

    /**
     * The function `makeTraits` generates a random general trait and a specific trait based on the NPC
     * type provided.
     * 
     * @param type The `type` parameter in the `makeTraits` method is of type `NPCType`. It is used to
     * determine the specific traits that should be generated for an NPC based on the type of NPC
     * specified.
     * @return A string containing two randomly selected traits for an NPC of the specified type.
     */
    public static String makeTraits(NPCType type){
        String traits = NPCUtil.getRandomElement(NPCTraitData.getGeneralTraitList()); 
        traits += ", " + NPCUtil.getRandomElement(traits, NPCTraitData.getTraitMap().get(type));
        return traits;
    }

    public static List<String> getSpeciesList(String faction){
        return getSpeciesList(faction, factionRaceMap);
    }

    public static List<String> getSpeciesList(String faction, Map<String, List<String>> factionRaceMap){
        return factionRaceMap.getOrDefault(faction, Collections.emptyList());
    }

    public static List<String> getFactionNameList(){
        return LoadedModule.getFactionNameList();
    }

    /**
     * The function `makeAppearance` generates a random appearance for a non-player character (NPC)
     * based on their type, with additional weapon and armor details if the NPC is a soldier.
     * 
     * @param type `NPCType` is an enum representing different types of non-player characters (NPCs) in
     * a game. It likely contains values such as "Villager", "Merchant", "Soldier", etc.
     * @return The method `makeAppearance` returns a String that represents the appearance of an NPC
     * (Non-Player Character) of a given type. If the NPC type is classified as a soldier, the
     * appearance will include details about the weapon and armor they are wearing.
     */
    public static String makeAppearance(NPCType type){
        String appearance = NPCUtil.getRandomElement(NPCAppearanceData.getAppearanceMap().get(type));
        if(NPCUtil.isSoldier(type)){
            String weapon = NPCUtil.getRandomElement(NPCAppearanceData.getWeaponMap().get(type)); 
            String armor = NPCUtil.getRandomElement(NPCAppearanceData.getArmorMap().get(type)); 
            appearance += "\nWeapon: " + weapon + "\nArmor: " + armor;
        }
        return appearance;
    }  

    /**
     * The logError function logs an error message along with an exception in a specific format.
     * 
     * @param errorMessage The `errorMessage` parameter is a string that describes the error or
     * exception that occurred. It provides a brief explanation of what went wrong during the execution
     * of the code.
     * @param e The parameter `e` in the `logError` method is of type `Exception`. It is used to pass
     * an exception object that occurred during the execution of the code, allowing the method to log
     * both the error message and the exception stack trace for debugging purposes.
     */
    private static void logError(String errorMessage, Exception e) {
        logger.error("NameGenerator Error: {}", errorMessage, e);
    }

    /**
     * The function `isSoldier` in Java checks if an NPC type is a bandit, faction soldier, or
     * mercenary.
     * 
     * @param type The `isSoldier` method takes an `NPCType` enum as a parameter. The method checks if
     * the provided `NPCType` is a bandit, faction soldier, or mercenary, and returns `true` if it
     * matches any of these types. Otherwise, it returns `false`.
     * @return A boolean value is being returned, either true or false, based on whether the NPCType
     * provided is considered a soldier (bandit, factionsoldier, or mercenary) or not.
     */
    public static boolean isSoldier(NPCType type){
        switch(type){
            case bandit:
            case factionsoldier:
            case mercenary:
            return true;
            default:
                break;
        }
        return false;
    }

    /**
     * The function `isTrader` checks if an NPC type is a trader.
     * 
     * @param type The `type` parameter is of type `NPCType`, which is an enum representing different
     * types of non-player characters in a game. The `isTrader` method checks if the given `NPCType` is
     * equal to `trader`, indicating that the NPC is a trader.
     * @return The method isTrader() returns a boolean value, which indicates whether the NPCType
     * passed as a parameter is a trader or not.
     */
    public static boolean isTrader(NPCType type){
        return type.equals(NPCType.trader);
    }

    /**
     * The function sets a random combat strength for soldiers and market value for traders of an NPC.
     * 
     * @param npc The `npc` parameter is an object of the `NPC` class, which represents a non-player
     * character in the game. The method `randomMarketCombatValue` takes this NPC object as input and
     * sets its combat strength or market value based on its type.
     */
    public static void randomTradeCombatValue(NPCComponent npc){
        NPCType type = NPCType.valueOf(npc.getType());
        if (NPCUtil.isSoldier(type))
            npc.setCombatStrength(random.nextInt(100));
        if (NPCUtil.isTrader(type))
            npc.setTradeValue(random.nextInt(100));
    }
}