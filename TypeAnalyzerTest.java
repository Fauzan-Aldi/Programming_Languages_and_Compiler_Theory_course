import java.io.*;
import java.util.*;
import java.nio.file.*;

public class TypeAnalyzerTest {
    public static void main(String[] args) {
        System.out.println("Running Type Analyzer Tests...");

        int totalTests = 0;
        int passedTests = 0;

        // Type tests
        String[] typeTests = {
                "ArgumentMismatch-1", "ArgumentMismatch-2",
                "ExpressionNotMatchingTypes-1", "ExpressionNotMatchingTypes-2",
                "UnmatchedReturnType-1", "UnmatchedReturnType-2"
        };

        for (String test : typeTests) {
            totalTests++;
            if (runTest("tests/type/" + test + ".cpy", "tests/type/" + test + ".out",
                    "Type: " + test.replace("-", " "))) {
                passedTests++;
            }
        }

        // Vulnerability tests
        String[] vulnTests = {
                "NotDeallocatingPointer-1", "NotDeallocatingPointer-2",
                "UninitializedVariableUsed-1", "UninitializedVariableUsed-2",
                "UserControlledMalloc-1", "UserControlledMalloc-2"
        };

        for (String test : vulnTests) {
            totalTests++;
            if (runTest("tests/vuln/" + test + ".cpy", "tests/vuln/" + test + ".out",
                    "Vulnerability: " + test.replace("-", " "))) {
                passedTests++;
            }
        }

        double percentage = (double) passedTests / totalTests * 100;
        System.out.printf("Tests passed: %d/%d (%.2f%%)\\n", passedTests, totalTests, percentage);
    }

    private static boolean runTest(String inputFile, String expectedFile, String testName) {
        try {
            System.out.println("Running test: " + testName);

            // Run SimpleLang with the test file
            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-cp", ".:utilities/antlr-4.13.1-complete.jar:out/production/SimpleLang",
                    "SimpleLang", inputFile);
            pb.directory(new File("."));

            Process process = pb.start();

            // Capture output
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            StringBuilder output = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\\n");
            }

            process.waitFor();

            // Read expected output
            String expected = "";
            try {
                expected = Files.readString(Paths.get(expectedFile)).trim();
            } catch (Exception e) {
                System.out.println("  ❌ Expected file not found: " + expectedFile);
                return false;
            }

            String actual = output.toString().trim();

            if (expected.equals(actual)) {
                System.out.println("  ✅ PASSED");
                return true;
            } else {
                System.out.println("  ❌ FAILED");
                System.out.println("    Expected: " + expected);
                System.out.println("    Actual:   " + actual);
                return false;
            }

        } catch (Exception e) {
            System.out.println("  ❌ ERROR: " + e.getMessage());
            return false;
        }
    }
}
