public class foreach {

    public static void main(String[] args) {
        String str = "  i love india. ";
        int count = 0;
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                count++;
            } else {
                result = result + str.charAt(i);
            }
        }

        System.out.println("Original string: \"" + str + "\"");
        System.out.println("Number of spaces: " + count);
        System.out.println("String without spaces: \"" + result + "\"");
    }
}
