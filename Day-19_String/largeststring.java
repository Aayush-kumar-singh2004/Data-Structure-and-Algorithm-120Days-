public class largeststring{
    public static void main(String[] args) {
        String fruits [] = { "apple", "banana", "mango"};

        String largest = fruits[0];
        for(int i=1; i<fruits.length; i++){
            if( largest.compareTo(fruits[i]) < 0){
                largest = fruits[i];
            }
        }
        System.out.println(largest);
    }
}

/*

Code ka goal
Is program ka aim hai array me se lexicographically sabse largest String find karna
(lexicographical = dictionary order)

Code explanation

String fruits[] = { "apple", "banana", "mango" };


Yahan ek String array hai jisme 3 fruits ke naam stored hain.

String largest = fruits[0];


• largest variable me pehle element "apple" store kar diya
• Ye maan liya ki abhi ke liye "apple" sabse bada hai

for (int i = 1; i < fruits.length; i++) {


• Loop second element se start ho raha hai (i = 1)
• Kyunki first element already largest me hai

if (largest.compareTo(fruits[i]) < 0) {


Ye most important line hai.

compareTo() method ka matlab:

Returns 0 → dono Strings equal

Returns negative → calling String chhoti hai

Returns positive → calling String badi hai

Yahan:

largest.compareTo(fruits[i]) < 0


Matlab:
👉 agar largest current fruit se chhota hai
👉 to current fruit zyada bada hai (dictionary order me)

largest = fruits[i];


• Agar condition true hui, to largest ko update kar diya
• Ab naya bada String store ho gaya

Dry run (very important)

Initial:

largest = "apple"


i = 1 → fruits[1] = "banana"

"apple".compareTo("banana") < 0  → true
largest = "banana"


i = 2 → fruits[2] = "mango"

"banana".compareTo("mango") < 0 → true
largest = "mango"


Loop khatam.

System.out.println(largest);


Output:

mango


Important concept (exam point)
String comparison ASCII / Unicode values pe hota hai, character by character.

Example:

"a" < "b" < "m"


Final conclusion
• Program array me se lexicographically largest String nikalta hai
• compareTo() method Strings ko dictionary order me compare karta hai
• Loop ke through har element ko check karke largest update hota rehta hai

One-line exam answer
👉 This program finds the largest String in an array using the compareTo() method based on lexicographical order.

*/