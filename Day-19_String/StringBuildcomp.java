public class StringBuildcomp {
    public static String compress(String str) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            int count = 1;

            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }

            sb.append(str.charAt(i));

            if (count > 1) {
                sb.append(count);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "aaabbbccde";
        System.out.println(compress(str));
    }
}

/*
2) 🧠 Diagram (Flow Visualization)
Input String:  a a a b b b c c d e
Indexes:       0 1 2 3 4 5 6 7 8 9

Step-by-step flow
i=0 → a
count=3 → append: a3
--------------------
i=3 → b
count=3 → append: b3
--------------------
i=6 → c
count=2 → append: c2
--------------------
i=8 → d
count=1 → append: d
--------------------
i=9 → e
count=1 → append: e


Final StringBuilder content:

a3b3c2de

🔥 Key Exam / Interview Points

• while loop continuous characters count karta hai
• for loop next new character pe shift karta hai
• i manually move hota hai inside while (important!)
• StringBuilder → faster & memory efficient
*/