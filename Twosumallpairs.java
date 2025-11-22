public class Twosumallpairs {
     public static void main(String[]args){
        int target=10;
        int[] arr={3,5,6,8,7,4,3,6,2};
        System.out.println(target(arr,target));
    }
    public static int target(int[] arr,int tr){
        boolean status=false;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==tr){
                    status=true;
                    System.out.println( arr[i]+"+"+arr[j]+"="+tr);
                }
            }
        }
     if(!status){
         System.out.println("target not found !");
     }
     return 0;
    }
}

