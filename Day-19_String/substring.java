
public class substring {

    public static String isSubstring(String str, int si, int ei) {
        String substr = "";
        for (int i = si; i < ei; i++) {
            substr += str.charAt(i);
        }
        return substr;
    }

    public static void main(String[] args) {
        String str = "HelloWorld";
        // System.err.println( isSubstring(str, si, ei));
        System.err.println(isSubstring(str, 0, 5));
    }
}
