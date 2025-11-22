public class largest {
    public static void main(String[]args){
        String str="i am a java developer";
        String[] words=str.split(" ");
        String largest=words[0];
        for(int i=1;i<words.length;i++){
            if(largest.length()<words[i].length()){
                largest=words[i];

            }

        }
        System.out.println(largest);
    }
    
}
