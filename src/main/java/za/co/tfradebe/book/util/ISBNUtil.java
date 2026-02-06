package za.co.tfradebe.book.util;

public class ISBNUtil {
    public static String generateIsbn(){
        var randomNumbers = generate12Random();
        return randomNumbers+calculateCheckDigit(randomNumbers);
    }

    protected static String generate12Random(){
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < 12; i++){
            sb.append((char)(Math.random()*10));
        }

        return sb.toString();
    }

    protected static int calculateCheckDigit(String isbn12){
        if (isbn12 == null || isbn12.length() != 12) {
            throw new IllegalArgumentException("ISBN must be exactly 12 digits");
        }
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(isbn12.charAt(i));
            int multiplier = (i % 2 == 0) ? 1 : 3; // Alternate 1 and 3
            sum += digit * multiplier;
        }

        int remainder = sum % 10;
        return (10 - remainder) % 10;
    }
}
