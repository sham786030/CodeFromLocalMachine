package latest.programming;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class CodingProblem1Test {

    @Test
    void testFindDuplicateChracter() {
        // Test input
        String input = "vivek kadiyan";
        

        // Expected output
        List<String> expected = List.of("v", "i", "k", "a");

        // Actual output
        List<String> actual = CodingProblem1.findDuplicateChracter(input);

        // Assertion
        assertEquals(expected, actual, "The duplicate characters do not match the expected result.");
    }

    @Test
    void testFindDuplicateChracterWithNoDuplicates() {
        // Test input
        String input = "abc";

        // Expected output
        List<String> expected = List.of();

        // Actual output
        List<String> actual = CodingProblem1.findDuplicateChracter(input);

        // Assertion
        assertEquals(expected, actual, "The method should return an empty list when there are no duplicates.");
    }

    @Test
    void testFindDuplicateChracterWithEmptyString() {
        // Test input
        String input = "";
        	
        // Expected output
        List<String> expected = List.of();

        // Actual output
        List<String> actual = CodingProblem1.findDuplicateChracter(input);

        // Assertion
        assertEquals(expected, actual, "The method should return an empty list for an empty string.");
    }
}