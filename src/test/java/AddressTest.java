import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AddressTest {

    @Test
    void isPostalCodeValid_validCode_returnsTrue() {
        Assertions.assertTrue(Address.isPostalCodeValid("A1B2C3"));
    }

    @Test
    void isPostalCodeValid_lowercase_returnsTrue() {
        Assertions.assertTrue(Address.isPostalCodeValid("h3a1b2"));
    }

    @Test
    void isPostalCodeValid_wrongLength_returnsFalse() {
        Assertions.assertFalse(Address.isPostalCodeValid("A1B2C"));
    }

    @Test
    void isPostalCodeValid_wrongPattern_returnsFalse() {
        Assertions.assertFalse(Address.isPostalCodeValid("1A2B3C"));
    }

    @Test
    void isPostalCodeValid_null_returnsFalse() {
        Assertions.assertFalse(Address.isPostalCodeValid(null));
    }

    @Test
    void constructor_validPostalCode_setsFieldsAndUppercases() {
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "h3a1b2");
        Assertions.assertEquals(123, address.getStreetNo());
        Assertions.assertEquals("Main Street", address.getStreet());
        Assertions.assertEquals("Montreal", address.getCity());
        Assertions.assertEquals(Address.Province.QC, address.getProvince());
        Assertions.assertEquals("H3A1B2", address.getPostalCode());
    }

    @Test
    void constructor_invalidPostalCode_setsFieldsToNull() {
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "123456");
        Assertions.assertNull(address.getStreet());
        Assertions.assertNull(address.getCity());
        Assertions.assertNull(address.getProvince());
        Assertions.assertNull(address.getPostalCode());
    }

    @Test
    void setPostalCode_valid_updatesInUppercase() {
        Address address = new Address(1, "A Street", "Laval", Address.Province.QC, "A1B2C3");
        address.setPostalCode("x9y8z7");
        Assertions.assertEquals("X9Y8Z7", address.getPostalCode());
    }

    @Test
    void setPostalCode_invalid_keepsOldValue() {
        Address address = new Address(1, "A Street", "Laval", Address.Province.QC, "A1B2C3");
        address.setPostalCode("bad");
        Assertions.assertEquals("A1B2C3", address.getPostalCode());
    }
}