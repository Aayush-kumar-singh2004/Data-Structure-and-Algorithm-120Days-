
public class stringcomp {

    public static String compress(String str) {
        String newStr = "";

        for (int i = 0; i < str.length(); i++) {
            Integer count = 1;
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            // newStr = newStr + str.charAt(i);
            newStr += str.charAt(i);
            if (count > 1) {
                // newStr =newStr+ count.toString();
                newStr += count.toString();
                //count.toString();
                
            }
        }
        return newStr;
    }
        
    public static void main(String args[]) {
        String str = "aaabbbccde";
 
       System.out.println(compress(str));
    }
}

/*
Ab hum character-by-character (loop ke andar) dry run karenge — jaise notebook me likhte ho, bilkul detail me.

Input String

str = "aaabbbccde"
Indexes:
      0 1 2 3 4 5 6 7 8 9
      a a a b b b c c d e


Initial

newStr = ""

🔁 FOR LOOP + WHILE LOOP DRY RUN (Character Level)
1️⃣ First iteration (i = 0)
i = 0
current char = 'a'
count = 1


While loop check:

i < 9  → true
str[0] == str[1] → a == a → true


Inside while:

count = 2
i = 1


Again while:

i < 9 → true
str[1] == str[2] → a == a → true


Inside while:

count = 3
i = 2


Again while:

i < 9 → true
str[2] == str[3] → a == b → false


While loop ends.

Append to newStr:

newStr += 'a'
newStr += "3"

newStr = "a3"


FOR loop auto increment:

i = 3

2️⃣ Second iteration (i = 3)
current char = 'b'
count = 1


While:

str[3] == str[4] → b == b → true
count = 2
i = 4


Again:

str[4] == str[5] → b == b → true
count = 3
i = 5


Next:

str[5] == str[6] → b == c → false


Append:

newStr += 'b'
newStr += "3"

newStr = "a3b3"


FOR auto increment:

i = 6

3️⃣ Third iteration (i = 6)
current char = 'c'
count = 1


While:

str[6] == str[7] → c == c → true
count = 2
i = 7


Next:

str[7] == str[8] → c == d → false


Append:

newStr += 'c'
newStr += "2"

newStr = "a3b3c2"


FOR auto increment:

i = 8

4️⃣ Fourth iteration (i = 8)
current char = 'd'
count = 1


While:

str[8] == str[9] → d == e → false


Append:

newStr += 'd'

newStr = "a3b3c2d"


FOR auto increment:

i = 9

5️⃣ Fifth iteration (i = 9)
current char = 'e'
count = 1


While:

i < 9 → false


Append:

newStr += 'e'

newStr = "a3b3c2de"


FOR auto increment:

i = 10 → loop ends

✅ FINAL OUTPUT
a3b3c2de

🔥 IMPORTANT OBSERVATIONS (Exam Gold)

• i for loop + while loop dono me change ho raha hai
• While loop same characters ka count nikalta hai
• Count sirf repeat hone par print hota hai
• Continuous repetition ke liye hi kaam karta hai

One-line yaad rakhne wali line

👉 While loop same characters gin leta hai, for loop next new character pe le jata hai.
*/
