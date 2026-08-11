import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;

public class Main {

    public static String encode(String input) {
        Encoder encoder = new Encoder();
        String output = Base64.getUrlEncoder().withoutPadding().encodeToString(input.getBytes());
        System.out.printf("byte array of input %s\n", Arrays.toString(input.getBytes(StandardCharsets.UTF_8)));
        String bitArrayFormatted = encoder.base10ToBase2(input.getBytes(StandardCharsets.UTF_8), true);
        String bitArray = encoder.base10ToBase2(input.getBytes(StandardCharsets.UTF_8), false);
        String grouped = encoder.sliceIntoSixElementsWithBufferElement(bitArray);
        System.out.printf("Formatted bit array of input %s and array length %d\n", bitArrayFormatted, bitArray.length());
        System.out.printf("group into 6 elements %s\n", grouped);
        int[] values = encoder.calculateSlices(grouped);
        System.out.printf("Calculate binary groups %s\n", Arrays.toString(values));
        String myOutput = encoder.encodeBase64(values);
        System.out.printf("output \nJava Library:\t%s\nMy Own Encoder:\t%s\n", output, myOutput);
        System.out.printf("Outputs match: %s\n", (output.equals(myOutput) ? "Match" : "Not Match"));
        return myOutput;
    }

    public static String decode(String input) {
        Decoder decoder = new Decoder();
        byte[] base64ToBytes = decoder.base64ToBytes(input);
        System.out.printf("Base64 byte array of input %s\n", Arrays.toString(base64ToBytes));
        String outputNonFormat = decoder.base10ToBase2(base64ToBytes, false);
        String outputFormated = decoder.base10ToBase2(base64ToBytes, true);
        System.out.printf("Formatted bit array of input %s and array length %d\n", outputFormated, outputFormated.length());
        String sliced = decoder.sliceIntoEightElements(outputNonFormat);
        int[] calculatedValues = decoder.calculateSlices(sliced);
        System.out.printf("Calculate binary groups %s\n", Arrays.toString(calculatedValues));
        String stdLibOutput = new String(Base64.getUrlDecoder().decode(input.getBytes(StandardCharsets.UTF_8)));
        String myOwnDecoder = decoder.decode(calculatedValues);
        System.out.printf("output \nJava Library:\t%s\nMy own decoder:\t%s\n", stdLibOutput, myOwnDecoder);
        System.out.printf("Outputs match: %s\n", (stdLibOutput.equals(myOwnDecoder) ? "Match" : "Not Match"));
        return myOwnDecoder;
    }

    public static void main(String[] args) throws IOException {
        System.out.println("Hello World!");
        while (true) {
            System.out.print("Enter string to check => ");
            String input = new BufferedReader(new InputStreamReader(System.in)).readLine();
            switch (input.charAt(0)) {
                case 'e':
                    System.out.printf("%s\n", encode(input.substring(input.indexOf(' ')+1)) != null ? "Success" : "Failed");
                    break;
                case 'd':
                    System.out.printf("%s\n", decode(input.substring(input.indexOf(' ')+1)) != null ? "Success" : "Failed");
                    break;
                default:
                    System.out.println("Invalid input: e to encode d to decode string");
            }
        }
    }
}
