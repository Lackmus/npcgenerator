package com.example;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;

import com.example.NPCModel.NPCFactoryDir.NPCUtil;

public class NPCUtilTest {

    @DisplayName("Test getRandomElement with different scenarios")
    @ParameterizedTest(name = "Test {index}: attributes={0}, list={1}, expected={2}")
    @CsvSource({
            "'attr1,attr2,attr3', 'elem1,elem2,elem3', 'elem1,elem2,elem3'",
            "'attr1,attr2,attr3', 'elem1,attr2,elem3', 'elem1,elem3'",
            "'attr1,attr2,attr3', 'attr1,attr2,attr3', '" + "Default" + "'",
            "'attr1,attr2,attr3', '', '" + "Default" + "'",
            "'' , 'elem1,elem2,elem3', 'elem1,elem2,elem3'",
            "'' , '', '" + "Default" + "'"
    })
    void testGetRandomElement(String attributes, String elements, String expected) {
        List<String> list = Arrays.asList(elements.split(","));
        String result = NPCUtil.getRandomElement(attributes, list);
        assertTrue(Arrays.asList(expected.split(",")).contains(result));
    }

    @Test
    @DisplayName("Test getRandomElement with null attributes")
    void testGetRandomElementNullAttributes() {
        List<String> list = Arrays.asList("elem1", "elem2", "elem3");
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
        NPCUtil.getRandomElement(null, list));
        assertEquals("NPC, attributes, and list must not be null or empty.", exception.getMessage());
    }

    @Test
    @DisplayName("Test getRandomElement with null list")
    void testGetRandomElementNullList() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
        NPCUtil.getRandomElement("attr1,attr2,attr3", null));
        assertEquals("NPC, attributes, and list must not be null or empty.", exception.getMessage());
    }

    @Test
    @DisplayName("Test getRandomElement with empty list")
    void testGetRandomElementEmptyList() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
        NPCUtil.getRandomElement("attr1,attr2,attr3", new ArrayList<>()));
        assertEquals("NPC, attributes, and list must not be null or empty.", exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({"human, John Smith", "dwarf, Thorin Oakenshield", "orc, Gimli the Orc"})
    void getRandomName_ValidSpecies_ReturnsRandomName(String species, String expectedName) {
        // Arrange
        Map<String, List<List<String>>> raceNameMap = new HashMap<>();
        raceNameMap.put("human", Arrays.asList(Arrays.asList("John"), Arrays.asList("Smith")));
        raceNameMap.put("dwarf", Arrays.asList(Arrays.asList("Thorin"), Arrays.asList("Oakenshield")));
        raceNameMap.put("orc", Arrays.asList(Arrays.asList("Gimli"), Arrays.asList("the Orc")));

        // Act
        String name = NPCUtil.getRandomName(species, raceNameMap);

        // Assert
        assertEquals(expectedName, name);
    }

    @ParameterizedTest
    @CsvSource({"alien, species not found in raceNameMap: ", "goblin, species not found in raceNameMap: ", "troll, species not found in raceNameMap: "})
    void getRandomName_InvalidSpecies_ThrowsIllegalArgumentException(String species, String expectedMessage) {
        // Arrange
        Map<String, List<List<String>>> raceNameMap = new HashMap<>();
        raceNameMap.put("human", Arrays.asList(Arrays.asList("John", "Jane"), Arrays.asList("Smith", "Jones")));

        // Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> NPCUtil.getRandomName(species, raceNameMap));
        String message = exception.getMessage();
        assertTrue(message.contains(expectedMessage));
    }

    @ParameterizedTest
    @NullSource
    void getRandomName_NullRaceNameMap_ThrowsIllegalArgumentException(Map<String, List<List<String>>> raceNameMap) {
        // Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> NPCUtil.getRandomName("human", raceNameMap));
        String message = exception.getMessage();
        assertTrue(message.contains("raceNameMap must not be null"));
    }

    @ParameterizedTest
    @NullSource
    void getRandomName_NullSpecies_ThrowsIllegalArgumentException(String species) {
        // Arrange
        Map<String, List<List<String>>> raceNameMap = new HashMap<>();
        raceNameMap.put("human", Arrays.asList(Arrays.asList("John", "Jane"), Arrays.asList("Smith", "Jones")));

        // Act and Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> NPCUtil.getRandomName(species, raceNameMap));
        String message = exception.getMessage();
        assertTrue(message.contains("species must not be null"));
    }

    @DisplayName("Test getSpeciesList with different factions and factionRaceMap")
    @ParameterizedTest(name = "Test {index}: faction={0}, factionRaceMap={1}, expected={2}")
    @CsvSource({
            "Faction1, 'Faction1:Race1,Race2,Race3;Faction2:Race4,Race5,Race6', 'Race1,Race2,Race3'",
            "Faction2, 'Faction1:Race1,Race2,Race3;Faction2:Race4,Race5,Race6', 'Race4,Race5,Race6'",
            "Faction3, 'Faction1:Race1,Race2,Race3;Faction2:Race4,Race5,Race6', ',' ",
            "Faction1, '', ',' "
    })
    void testGetSpeciesList(String faction, String factionRaceMapString, String expected) {
        Map<String, List<String>> factionRaceMap = parseFactionRaceMap(factionRaceMapString);
        List<String> result = NPCUtil.getSpeciesList(faction, factionRaceMap);
        assertEquals(Arrays.asList(expected.split(",")), result);
    }

    private Map<String, List<String>> parseFactionRaceMap(String factionRaceMapString) {
        Map<String, List<String>> factionRaceMap = new HashMap<>();
        if (!factionRaceMapString.isEmpty()) {
            String[] factionRacePairs = factionRaceMapString.split(";");
            for (String pair : factionRacePairs) {
                String[] parts = pair.split(":");
                String faction = parts[0];
                List<String> races = Arrays.asList(parts[1].split(","));
                factionRaceMap.put(faction, races);
            }
        }
        return factionRaceMap;
    }

}
