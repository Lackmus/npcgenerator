package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.NPCController.NPCEditController;

public class NPCEditControllerTest {
    private NPCEditController controller;

    @BeforeEach
    public void setUp() {
        controller = new NPCEditController(null, null);
    }

    @Test
    public void isValidString_validString_returnsTrue() {
        String input = "Hello's- World:'\n ";
        boolean result = controller.isValidString(input);
        assertTrue(result);
    }

    @Test
    public void isValidString_emptyString_returnsFalse() {
        String input = "";
        boolean result = controller.isValidString(input);
        assertFalse(result);
    }

    @Test
    public void isValidString_nullString_returnsFalse() {
        String input = null;
        boolean result = controller.isValidString(input);
        assertFalse(result);
    }

    @Test
    public void isValidString_stringWithInvalidCharacters_returnsFalse() {
        String input = "Hello World$";
        boolean result = controller.isValidString(input);
        assertFalse(result);
    }

    @Test
    public void isValidString_stringWithInvalidLength_returnsFalse() {
        String input = "a".repeat(151);
        boolean result = controller.isValidString(input);
        assertFalse(result);
    }

    @Test
    void checkNumberFormat() {
        NPCEditController controller = new NPCEditController(null, null);

        // Test with a valid input string
        String input = "50";
        Integer output = controller.checkNumberFormat(input);
        assertEquals(50, output);

        // Test with an input string that is out of range
        input = "101";
        output = controller.checkNumberFormat(input);
        assertNull(output);

        // Test with an input string that cannot be parsed to an integer
        input = "hello world";
        output = controller.checkNumberFormat(input);
        assertNull(output);
    }
}