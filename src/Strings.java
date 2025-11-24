public class Strings {
    public static void main(String[] args) {
        String Str1 = "priya";
        String Str2 = new String("Diksha");
        String Str3 = "diksha";
        String Str4 = "ganesh";
        String Str5 = "level";
        System.out.println("length of string\n" + Str1.length());
        System.out.println("length of string\n" + Str1.length());
        String concatStr = Str1.concat("").concat(Str3);
        System.out.println("string concat\n" + concatStr);
        System.out.println("string index\n" + Str3.charAt(5));
        System.out.println("string equal\n" + Str1.equals(Str4));
        System.out.println("String compare\n" + Str1.compareTo(Str3));
        System.out.println("String Start with hi\n" + Str1.startsWith("hi"));
        System.out.println("end with by\n" + Str1.endsWith("by"));
        System.out.println("String uppercase\n" + Str1.toUpperCase());
        System.out.println("String lowercase\n" + Str2.toLowerCase());
        System.out.println("String replace\n" + Str1.replace('i', 'k'));
        System.out.println("String trim\n" + Str4.trim());
        System.out.println("String equalisignorecase\n" + Str4.equalsIgnoreCase(Str2));
        System.out.println("String substring\t" + Str1.substring(1));
        System.out.println("String Substring\t" + Str1.substring(1, 3));
        System.out.println("String valueof\t" + Str3.indexOf("priya", 0, 1));
    }

}
