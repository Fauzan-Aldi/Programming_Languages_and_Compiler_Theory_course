import java.nio.file.*;
import java.io.IOException;
import java.util.*;

public class IndentToBraces {
    public static String preprocess(List<String> lines) {
        StringBuilder out = new StringBuilder();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);

        for (int i = 0; i < lines.size(); i++) {
            String raw = lines.get(i);
            int indent = countIndentLevels(raw);
            String trimmed = raw.substring(raw.indexOf(raw.trim()));

            int prev = stack.peek();
            if (indent > prev) {
                int len = out.length();
                int nl = out.lastIndexOf("\n", len-1);
                if (nl>=0) {
                    out.insert(len, " {");
                }
                stack.push(indent);
            } else {
                while (indent < stack.peek()) {
                    stack.pop();
                    out.append("\n}");
                }
            }

            if (trimmed.endsWith(":")) {
                trimmed = trimmed.substring(0, trimmed.length()-1);
            }
            out.append("\n").append(trimmed);
        }

        while (stack.size() > 1) {
            stack.pop();
            out.append("\n}");
        }

        return out.toString();
    }

    private static int countIndentLevels(String s) {
        int level=0, i=0, n=s.length();
        while (i<n) {
            char c = s.charAt(i);
            if (c=='\t') {
                level++; i++;
            } else if (i+4<=n
                    && s.charAt(i)==' '
                    && s.charAt(i+1)==' '
                    && s.charAt(i+2)==' '
                    && s.charAt(i+3)==' ') {
                level++; i+=4;
            } else {
                break;
            }
        }
        return level;
    }

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(args[0]));
        String ccode = preprocess(lines);
        System.out.println(ccode);
    }
}
