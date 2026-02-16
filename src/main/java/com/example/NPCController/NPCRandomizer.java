package com.example.NPCController;

import java.util.Collections;
import java.util.List;
import java.util.Random;

import com.example.NPCModel.NPCFactoryDir.NPCUtil;
import com.example.NPCModel.NPCtypes.NPCType;

public class NPCRandomizer {

    private static final int MAX_VALUE = 100;
    private Random random = new Random();

    public List<String> getSpeciesList(String faction) {
        return NPCUtil.getSpeciesList(faction);
    }

    /**
     * The function getRandomSpecies randomly shuffles a list of species and returns the first element,
     * or an empty string if the list is empty.
     * 
     * @param speciesList A list of species from which a random species will be selected.
     * @return The method `getRandomSpecies` returns a randomly selected species from the provided list
     * of species. If the list is empty, it returns an empty string.
     */
    public String getRandomSpecies(List<String> speciesList) {
        Collections.shuffle(speciesList);
        return speciesList.isEmpty() ? "" : speciesList.get(0);
    }

    /**
     * The function getRandomName takes a species as input and returns a random name for an NPC of that
     * species.
     * 
     * @param species Species refers to the type or category of a living being, such as a plant or
     * animal. In this context, it could be used to specify a particular species of NPC (non-player
     * character) for which a random name is being generated.
     * @return The method `getRandomName` is returning a randomly generated name for the given species.
     */
    public String getRandomName(String species) {
        if (species == null || species.isEmpty()) {
            System.out.println("Invalid species for name generation.");
            return "";  // or provide a default name
        }
        return NPCUtil.getRandomName(species);
    }

    /**
     * The function getRandomAppearance takes a typeString parameter, converts it to an NPCType enum,
     * and then generates a random appearance using NPCUtil.
     * 
     * @param typeString The `typeString` parameter is a string that represents the type of NPC
     * (Non-Player Character) for which you want to generate a random appearance. This string is used
     * to determine the NPC type and then generate a corresponding appearance for that type.
     * @return The method `getRandomAppearance` returns a randomly generated appearance for an NPC of
     * the specified type.
     */
    public String getRandomAppearance(String typeString) {
        NPCType type = NPCType.valueOf(typeString);
        return NPCUtil.makeAppearance(type);
    }

    /**
     * The function getRandomTraits takes a string representing an NPC type, converts it to an enum
     * value, and then generates random traits for that NPC type.
     * 
     * @param typeString The `typeString` parameter is a string that represents the type of NPC
     * (Non-Player Character) for which you want to generate random traits. This string is used to
     * determine the NPCType enum value, which is then passed to the `NPCUtil.makeTraits` method to
     * generate the traits for
     * @return The method `getRandomTraits` returns a string containing random traits based on the NPC
     * type specified in the input `typeString`.
     */
    public String getRandomTraits(String typeString) {
        NPCType type = NPCType.valueOf(typeString);
        return NPCUtil.makeTraits(type);
    }

    /**
     * The function getRandomValue returns a random integer value within a specified range if a boolean
     * input is true, otherwise it returns "0".
     * 
     * @param bool The `bool` parameter is a boolean value that determines whether a random value
     * should be generated or not. If `bool` is `true`, a random integer value between 0 (inclusive)
     * and `MAX_VALUE` (exclusive) will be generated and returned as a string. If `bool`
     * @return The method `getRandomValue` returns a String value. If the boolean parameter `bool` is
     * true, it returns a random integer value between 0 and `MAX_VALUE` converted to a String. If
     * `bool` is false, it returns the String "0".
     */
    public String getRandomValue(boolean bool){
        return bool? random.nextInt(MAX_VALUE) + "" : "0";
    }
}
