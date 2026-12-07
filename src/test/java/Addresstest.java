import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Addresstest {

    @Test
    void testisPostalCodeValid_CDCDCD() {
        String postalCode = "A0A0A0";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(postalCode);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testisPostalCodeValid_DCDCDC() {
        String postalCode = "0A0A0A";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testisPostalCodeValid_empty() {
        String postalCode = "";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testisPostalCodeValid_CCCCCC() {
        String postalCode = "AAAAAA";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testisPostalCodeValid_DDDDDD() {
        String postalCode = "000000";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        Assertions.assertEquals(expected, result);
    }
}
