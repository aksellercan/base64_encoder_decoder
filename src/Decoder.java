public class Decoder {

    public byte[] base64ToBytes(String encodedString) {
        byte[] values = new byte[encodedString.length()];
        for (int i  = 0; i < encodedString.length(); i++) {
            char c = encodedString.charAt(i);
            values[i] = (byte) Alphabet.getValueOfChar(c);
        }
        return values;
    }

    public String base10ToBase2(byte[] bytes, boolean format) {
        StringBuilder bitString = new StringBuilder();
        StringBuilder wholeString = new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            int quotient = bytes[i];
            do {
                int remainder = quotient % 2;
                quotient = quotient / 2;
                bitString.append(remainder);
            } while (quotient != 0);
            if (bitString.length() != 6) {
                int completeToSixBits = 6 - bitString.length();
                for (int j = 0; j < completeToSixBits; j++) {
                    bitString.append("0");
                }
            }
            wholeString.append(bitString.reverse());
            if (format) wholeString.append(" ");
            bitString.setLength(0);
        }
        return wholeString.toString();
    }

    public String sliceIntoEightElements(String binaryInput) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < binaryInput.length(); i++) {
            stringBuilder.append(binaryInput.charAt(i));
            if ((i + 1) % 8 == 0) {
                stringBuilder.append(" ");
            }
        }
        return stringBuilder.toString();
    }

    public int[] calculateSlices(String slicedString) {
        String[] sliceToArray = slicedString.split(" ");
        int[] calculatedSplices = new int[sliceToArray.length];
        for (int i = 0; i < sliceToArray.length; i++) {
            String eightElementBits = sliceToArray[i].trim();
            int value = 0;
            int exponent = 0;
            for (int j = eightElementBits.length() - 1; j > -1; j--) {
                if (eightElementBits.charAt(j) == '1') {
                    //base 2 = 2^x
                    value = (int) (value + Math.pow(2, exponent++));
                    continue;
                }
                exponent++;
            }
            calculatedSplices[i] = value;
        }
        return calculatedSplices;
    }

    public char valueToAsciiChar(int value) {
        return (char) value;
    }

    public String decode(int[] calculatedSlices) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int number : calculatedSlices) {
            stringBuilder.append(valueToAsciiChar(number));
        }
        // remove last char if its null
        if (stringBuilder.charAt(stringBuilder.length()-1) == 0) {
            stringBuilder.deleteCharAt(stringBuilder.length() - 1);
        }
        return stringBuilder.toString();
    }
}
