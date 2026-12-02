import org.example.TestAutomaton;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestAutomatonTest {

    private TestAutomaton automaton;

    @BeforeEach
    void setUp() {
        automaton = new TestAutomaton();
    }

    @ParameterizedTest(name = "Вхідний рядок: \"{0}\" -> Очікуваний стан: {1}")
    @CsvSource({
            // Базові позитивні кейси
            "TEST, F",
            "abcTESTabc, F",
            "TESTabc, F",
            "abcTEST, F",
            "TESTTEST, F",

            "abcdef, S",
            "abcT, 1",
            "abcTE, 2",
            "abcTES, 3",

            "T_E_S_T, S",
            "TEa, S",
            "TESa, S",
            "TESEST, S",

            "test, S",
            "Test, S",
            "TESt, S",

            "TTEST, F",
            "TTTEST, F",
            "TETEST, F",
            "TETETEST, F",
            "abcTTESTxyz, F",
            "abcTETESTxyz, F",

            "TT, 1",
            "TTE, 2",
            "TTES, 3",
            "TET, 1",
            "TETE, 2",
            "TETES, 3"
    })
    @DisplayName("Перевірка переходів скінченного автомата для різних рядків")
    void testAutomatonTransitions(String input, String expectedStateLabel) {
        TestAutomaton.State actualState = automaton.processString(input);
        assertEquals(expectedStateLabel, actualState.toString());
    }

    @ParameterizedTest(name = "Граничний випадок: рядок = {0}")
    @NullAndEmptySource
    @DisplayName("Перевірка порожнього рядка та null")
    void testEmptyAndNullStrings(String input) {
        TestAutomaton.State actualState = automaton.processString(input);
        assertEquals(TestAutomaton.State.S, actualState);
    }
}
