package util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class UtilTest {

    @Test
    void toTitleCase_lowercase_capitalizesEachWord() {
        Assertions.assertEquals("Yi Wang", Util.toTitleCase("yi wang"));
    }

    @Test
    void toTitleCase_uppercase_lowercasesTheRest() {
        Assertions.assertEquals("Computer Science And Math", Util.toTitleCase("COMPUTER SCIENCE AND MATH"));
    }

    @Test
    void toTitleCase_singleWord_capitalizesIt() {
        Assertions.assertEquals("Math", Util.toTitleCase("mATH"));
    }

    @Test
    void toTitleCase_null_returnsNull() {
        Assertions.assertNull(Util.toTitleCase(null));
    }
}