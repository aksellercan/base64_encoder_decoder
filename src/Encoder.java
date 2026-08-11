public class Encoder {
    public String encodeBase64(int[] values) {
        StringBuilder sb = new StringBuilder();
        for (int number : values) {
            sb.append(Alphabet.base64LanguageAlphabet(number));
        }
        return sb.toString();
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
            if (bitString.length() != 8) {
                int completeToEightBits = 8 - bitString.length();
                for (int j = 0; j < completeToEightBits; j++) {
                    bitString.append("0");
                }
            }
            wholeString.append(bitString.reverse());
            if (format) wholeString.append(" ");
            bitString.setLength(0);
        }
        return wholeString.toString();
    }

    public int[] calculateSlices(String slicedString) {
        String[] sliceToArray = slicedString.split(" ");
        int[] calculatedSplices = new int[sliceToArray.length];
        for (int i = 0; i < sliceToArray.length; i++) {
            String sixElementBits = sliceToArray[i].trim();
            int value = 0;
            int exponent = 0;
            for (int j = sixElementBits.length() - 1; j > -1; j--) {
                if (sixElementBits.charAt(j) == '1') {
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

    public String sliceIntoSixElementsWithBufferElement(String binaryInput) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < binaryInput.length(); i++) {
            stringBuilder.append(binaryInput.charAt(i));
            if ((i + 1) % 6 == 0) {
                stringBuilder.append(" ");
            }
        }
        return appendGarbage(stringBuilder);
    }

    private String appendGarbage(StringBuilder stringBuilder) {
        String result = stringBuilder.toString();
        int lastSeenOfSeparation = result.lastIndexOf(' ');
        //check the size of last slice and complete it to 6 bits with 0's
        int count = 0;
        StringBuilder lastBits = new StringBuilder();
        for (int i = lastSeenOfSeparation + 1; i < result.length(); i++) {
            lastBits.append(result.charAt(i));
            count++;
        }
        // if value is literally empty skip
        if (!lastBits.toString().contains("1")) {
            return result;
        }
        if (count < 6) {
            int add = 6 - count;
            for (int i = 0; i < add; i++) {
                stringBuilder.append("0");
            }
        }
        return stringBuilder.toString();
    }
}
