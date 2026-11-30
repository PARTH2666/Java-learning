import java.util.Arrays;

public class Stringcore {
    public static void main(String[] args) {

        // two way to create string
        String s = "Hello, World";
        String greet = new String("Hello, World");

        // string methods
        System.out.println(s.charAt(0));

        System.out.println(s.substring(7));
        System.out.println(s.substring(0, 7));

        System.out.println(s.indexOf("o"));
        System.out.println(s.lastIndexOf("o"));

        System.out.println(s.contains("o"));
        System.out.println(s.startsWith("Hello"));
        System.out.println(s.endsWith("WoRld"));

        String string1 = "  test  ";
        System.out.println(string1.trim());
        System.out.print(string1.strip());

        System.out.println("   ".isEmpty());
        System.out.println("".isEmpty());
        System.out.println("  ".isBlank());

        System.out.println(s.replace("Hello", "Parth"));

        // string reverse
        String result = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            result += s.charAt(i);
        }
        System.out.println(result);

        // split and join
        String line = "apple,banana,cherry";
        String[] array = line.split(",");
        System.out.println(Arrays.toString(array));

        for (String t : array) {
            System.out.println("t: " + t);
        }

        // Splitting problems with space
        String text = "I am learning  java";
        System.out.println(text.split(" ").length);
        System.out.println(text.split("\\s+").length);

        System.out.println(Arrays.toString("a.b.c".split("\\.")));

        // join
        String text_join = String.join("-", "Java", "is", "Good");
        System.out.println(text_join);

        System.out.println(String.join(" ", array));

        // campare to
        String[] alpha = { "a", "c", "b", "e", "d" };
        String[] sorted_alpha = new String[alpha.length];

        for (int i = 0; i < alpha.length - 1; i++) {
            int minIndex = i;
            for (int j = i; j < alpha.length; j++) {
                if (alpha[j].compareTo(alpha[minIndex]) < 0) {
                    minIndex = j;
                }
                String temp = alpha[i];
                alpha[i] = alpha[minIndex];
                alpha[minIndex] = temp;
            }
        }
        System.out.println(Arrays.toString(alpha));

        // ===================================  StringBuilder and StringBuffer ====================================
        StringBuilder sb = new StringBuilder("");

        sb.append("Hello").append(0).append('A');
        
        // insert
        sb.insert(0, ",");

        // delete and deleteChartAt
        sb.delete(0, 0);
        sb.deleteCharAt(6);

        // replace
        sb.replace(0, 1, "java");

        // reverse
        sb.reverse();
        System.out.println(sb);
    }
}