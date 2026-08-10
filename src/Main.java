import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;

public class Main {

    public static String base10ToBase2(byte[] bytes) {
        StringBuilder bitString = new StringBuilder();
        StringBuilder wholeString = new StringBuilder();
        for (int i = 0; i < bytes.length ; i++) {
            int quotient = bytes[i];
            do {
                int remainder = quotient % 2;
                quotient = quotient / 2;
                bitString.append(remainder);
            } while (quotient != 0);
            if (bitString.length() != 8) {
                int completeToEightBits = 8 - bitString.length();
                for (int j = 0; j < completeToEightBits; j++) {
                    bitString.append("0");
                }
            }
            wholeString.append(bitString.reverse());
            bitString.setLength(0);
        }
        return wholeString.toString();
    }

    public static String spliceIntoSixElementsWithBufferElement(String binaryInput) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < binaryInput.length(); i++) {
            stringBuilder.append(binaryInput.charAt(i));
            if ((i + 1) % 6 == 0) {
                stringBuilder.append(" ");
            }
        }
        return stringBuilder.toString();
    }

    public static void main(String[] args) throws IOException {
        System.out.println("Hello World!");


        while (true) {
            String input = new BufferedReader(new InputStreamReader(System.in)).readLine();
            String output = Base64.getUrlEncoder().withoutPadding().encodeToString(input.getBytes());
            System.out.printf("byte array of input %s\n", Arrays.toString(input.getBytes(StandardCharsets.UTF_8)));
            String bitArray = base10ToBase2(input.getBytes(StandardCharsets.UTF_8));
            System.out.printf("bit array of input %s and array length %d\n", bitArray, bitArray.length());
            System.out.printf("group into 6 elements %s\n", spliceIntoSixElementsWithBufferElement(bitArray));
            System.out.printf("output %s\n", output);
        }
    }
}
