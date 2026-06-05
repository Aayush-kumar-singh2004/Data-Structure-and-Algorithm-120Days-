public class linearSearch1 {
    public static int linearSearch(String []arr, String target){
      for(int i=0; i<arr.length; i++){
        // element found
        if( arr[i].equals(target)){
            return i;
        }
      }
    //   element found
      return-1;
    }
    public static void main(String[] args) {
        String []nums = {"apple", "banana", "mango"};
        String target = "banana";

        int index = linearSearch(nums, target);
        if(index == -1){
            System.out.println("Element not found");
        }else{
            System.out.println("Element found at index " + index);
        }
    }

}
/*
Dry Run (DSA thinking)
Array → {"apple", "banana", "mango"}
Target → "banana"

i = 0 → "apple".equals("banana") ❌
i = 1 → "banana".equals("banana") ✅ → return 1

Output: Element found at index 1

🔑Interview Concepts You Just Learned

Linear search works for any data type
For String comparison → use .equals() not ==
Return type must match variable type
-1 is standard value for “not found”

⭐ Perfect Interview Answer (One Line)
“To perform linear search on a String array in Java, we use .equals() for comparison and return the index if found, otherwise -1.”
*/