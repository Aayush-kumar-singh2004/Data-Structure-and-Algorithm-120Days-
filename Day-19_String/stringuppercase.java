/* for a given String convert each the first letter of each world to uppercase */

public class stringuppercase{

    public static String istoUpperCase(String str){
        StringBuilder sb = new StringBuilder("");
        char ch=Character.toUpperCase(str.charAt(0));
         sb.append(ch);
         
         for(int i=0; i<str.length(); i++){
            if(str.charAt(i)== ' ' && i<str.length()-1){
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            }
            else{
                sb.append(str.charAt(i));
            }
         }
         return sb.toString();
    }
    public static void main(String[] args) {
        String str ="hi, i am aayush kumar singh";
        System.out.print(istoUpperCase(str));

    }
}

/*
 Chalo Alex, ab proper dry run karte hain — step-by-step, bilkul exam style 👍
Input string (main se aati hai):

" hi, i am aayush kumar singh"


Initial state

str = " hi, i am aayush kumar singh"
sb  = ""


Step 1: First character uppercase

char ch = Character.toUpperCase(str.charAt(0));
sb.append(ch);


• str.charAt(0) = ' ' (space)
• Character.toUpperCase(' ') = ' '

So:

sb = " "


Loop dry run (important part)

Loop starts from:

for(int i = 0; i < str.length(); i++)


i = 0

str.charAt(0) = ' '


Condition:

str.charAt(i) == ' '  → true
i < str.length()-1   → true


Inside if:

sb.append(' ')        → sb = "  "
i++                   → i = 1
sb.append(Upper(str.charAt(1)))
str.charAt(1) = 'h' → 'H'


Now:

sb = "  H"


Loop auto-increment → i = 2

i = 2

str.charAt(2) = 'i'


Not space → else runs

sb.append('i')
sb = "  Hi"


i = 3

str.charAt(3) = ','


Not space

sb = "  Hi,"


i = 4

str.charAt(4) = ' '


Space found

sb.append(' ')
i++ → i = 5
Upper(str.charAt(5)) = 'I'

sb = "  Hi, I"


i auto-increment → i = 6

i = 6

str.charAt(6) = ' '


Space again

sb.append(' ')
i++ → i = 7
Upper(str.charAt(7)) = 'A'

sb = "  Hi, I A"


i = 8

str.charAt(8) = 'm'


Else case

sb = "  Hi, I Am"


i = 9

str.charAt(9) = ' '

sb.append(' ')
i++ → i = 10
Upper(str.charAt(10)) = 'A'

sb = "  Hi, I Am A"


i = 11

str.charAt(11) = 'a'

sb = "  Hi, I Am Aa"


i = 12

str.charAt(12) = 'y'

sb = "  Hi, I Am Aay"


i = 13

str.charAt(13) = 'u'

sb = "  Hi, I Am Aayu"


i = 14

str.charAt(14) = 's'

sb = "  Hi, I Am Aayus"


i = 15

str.charAt(15) = 'h'

sb = "  Hi, I Am Aayush"


i = 16

str.charAt(16) = ' '

sb.append(' ')
i++ → i = 17
Upper(str.charAt(17)) = 'K'

sb = "  Hi, I Am Aayush K"


Similarly, remaining words:

kumar  → Kumar
singh  → Singh


Final value of sb

"  Hi, I Am Aayush Kumar Singh"


Return statement

return sb.toString();


Final Output

  Hi, I Am Aayush Kumar Singh


Important observation (exam point 🔥)
• Input string space se start ho rahi hai, isliye output me extra spaces aa rahe hain
• Best practice:

str = str.trim();


One-line dry run conclusion
👉 Program space detect karta hai, space ke baad wale character ko uppercase banata hai, aur baaki characters as-it-is add karta hai using StringBuilder.
*/



/*
Main teeno cheez ek saath dikha raha hoon:

Table (dry run)

Simplified explanation

Corrected & clean code

Dry Run in Table Format
Input:

" hi, i am aayush kumar singh"

i	str.charAt(i)	Condition (space?)	Action taken	sb (result so far)
0	' '	yes	space append + next char uppercase (H)	" H"
2	i	no	append normally	" Hi"
3	,	no	append normally	" Hi,"
4	' '	yes	space + uppercase I	" Hi, I"
6	' '	yes	space + uppercase A	" Hi, I A"
8	m	no	append	" Hi, I Am"
9	' '	yes	space + uppercase A	" Hi, I Am A"
…	…	…	same logic repeats	" Hi, I Am Aayush Kumar Singh"

Final Output:

  Hi, I Am Aayush Kumar Singh


Simplified Version (Easy Language)
• StringBuilder result ko efficiently build karta hai
• Jab bhi space milta hai, uske baad wale character ko uppercase bana deta hai
• Baaki characters as-it-is add hote rehte hain
• Isliye har word ka first letter capital ho jata hai

Corrected & Clean Code (BEST VERSION)
Problems fixed:
• Leading space handle ki
• Duplicate first character logic hata diya
• Loop clean aur safe banaya

Corrected code:

public class stringuppercase {

    public static String toUpperCaseWords(String str) {
        str = str.trim(); // remove leading & trailing spaces
        StringBuilder sb = new StringBuilder();

        sb.append(Character.toUpperCase(str.charAt(0)));

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == ' ' && i < str.length() - 1) {
                sb.append(' ');
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = " hi, i am aayush kumar singh";
        System.out.println(toUpperCaseWords(str));
    }
}


Output:

Hi, I Am Aayush Kumar Singh


One-line exam-ready conclusion
👉 This program capitalizes the first letter of each word by detecting spaces and converting the following character to uppercase using StringBuilder.
*/