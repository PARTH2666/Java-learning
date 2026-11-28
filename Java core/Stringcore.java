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
    }
}