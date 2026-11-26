public class Alphabet {
    public static String base64Alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_";

    public static char base64LanguageAlphabet(int value) {
        return Alphabet.base64Alphabet.charAt(value);
    }

    public static int getValueOfChar(char encode) {
        return Alphabet.base64Alphabet.indexOf(encode);
    }
}
