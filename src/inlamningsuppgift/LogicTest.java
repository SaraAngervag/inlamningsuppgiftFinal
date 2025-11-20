package inlamningsuppgift;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LogicTest {

    @Test
    void testStopDoesNotCountAsText() {
        Logic logic = new Logic();
        logic.processLine("hej");
        logic.processLine("stop");
        assertEquals(1, logic.getLineCount());
        assertEquals(1, logic.getWordCount());
    }

    @Test
    void testStopLineCaseInsensitive() {
        Logic logic = new Logic();
        logic.processLine("StoP");
        assertTrue(logic.stopRequested());
    }

    @Test
    void testCharacterCountIgnoresSpaces() {
        Logic logic = new Logic();
        logic.processLine("Hello World!");
        assertEquals(11, logic.getCharCount());
    }

    @Test
    void testOnlySymbols() {
        Logic logic = new Logic();
        logic.processLine("!!! ??? ...");
        assertEquals(0, logic.getWordCount());
        assertEquals(1, logic.getLineCount());
        assertEquals(9, logic.getCharCount());
    }

    @Test
    void testMultipleLongestWords() {
        Logic logic = new Logic();
        logic.processLine("katt hund mus");
        assertEquals("katt, hund", logic.getLongestWord());
    }
    @Test
    void testDuplicateLongestWordsAreNotAdded() {
        Logic logic = new Logic();
        logic.processLine("test Test test");
        assertEquals("test", logic.getLongestWord());
    }

    @Test
    void testEmptyInput() {
        Logic logic = new Logic();
        logic.processLine("");
        assertEquals(0, logic.getLineCount());
        assertEquals(0, logic.getWordCount());
        assertEquals(0, logic.getCharCount());
    }

    @Test
    void testMultipleLines() {
        Logic logic = new Logic();
        logic.processLine("Detta är första raden");
        logic.processLine("Detta är andra raden");
        assertEquals(2, logic.getLineCount());
    }
    @Test
    void testWhitespaceOnlyLine() {
        Logic logic = new Logic();
        logic.processLine("     ");
        assertEquals(0, logic.getLineCount());
    }
}
