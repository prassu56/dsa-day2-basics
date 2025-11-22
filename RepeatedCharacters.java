 public class RepeatedCharacters {
    public static void main(String[] args) {
        String str = "programming";
        System.out.println("Repeated characters:");

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (str.indexOf(c) != str.lastIndexOf(c)) {
                if (str.indexOf(c) == i) { 
                    System.out.println(c);
                }
            }
        }
    }
}
 