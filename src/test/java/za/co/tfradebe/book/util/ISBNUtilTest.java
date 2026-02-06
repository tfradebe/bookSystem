package za.co.tfradebe.book.util;

import org.junit.jupiter.api.Test;

import static org.springframework.test.util.AssertionErrors.assertEquals;
import static org.springframework.test.util.AssertionErrors.assertNotNull;

public class ISBNUtilTest {

    @Test
    public void testGenerateIsbn(){
        String isbn = ISBNUtil.generateIsbn();

        assertNotNull("generateIsbn", isbn);
        assertEquals("generateIsbn", 13, ISBNUtil.generateIsbn().length());

    }

    @Test
    public void calculateCheckDigit(){
        String isbn12 = "978030640615";

        int digit = ISBNUtil.calculateCheckDigit(isbn12);

        assertEquals("calculateCheckDigit",7,digit);
    }


}
