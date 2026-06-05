public class Subset{
    public static void findSubset(String str, String ans, int index){
        //Base case
         if(index==str.length()){
            System.out.println(ans);
            return;
         }
        //yes Choice
          findSubset(str, ans+str.charAt(index), index+1);
        //No Choice
         findSubset(str, ans, index+1);
        }
    public static void main(String[] args) {
        String str ="abc";
        findSubset(str, " ", 0);
    }
}