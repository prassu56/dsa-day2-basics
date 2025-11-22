public class  CountAndRemoveSpaces{
    public static void main(String[] args) {
        String str = "Hello world, how are you?";

        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                count++;
            }
        }

        String noSpaces = str.replace(" ", "");

        System.out.println("Original: " + str);
        System.out.println("Number of spaces: " + count);
        System.out.println("After removing spaces: " + noSpaces);
    }
}
