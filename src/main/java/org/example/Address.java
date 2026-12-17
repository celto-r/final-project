package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
/*
 * represents a Canadian address with a validated postal code
 */
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    /*
     * abbreviations of all provinces and territories in Canada
     */
    public enum Province {
        AB, BC, MB, NB, NS, NL, NT, NU, ON, PE, QC, SK, YT
    }

    /**
     * checks if a postal code is valid
     * a valid postal code has 6 characters in the format CDCDCD,
     * where C is a letter and D is a digit (e.g. A1B2C3)
     *
     * @param postalCode the postal code to check
     * @return true if the postal code is valid, false otherwise
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }
        String letters = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String code = postalCode.toLowerCase(); // makes it lowercase so that it matches the two previously created strings

        for (int i = 0; i < 6; i++) {
            if (i % 2 == 0) {
                String chosen = code.substring(i, i + 1);
                if (!letters.contains(chosen)) {
                    return false;
                }
            } else {
                String chosen = code.substring(i, i + 1);
                if (!digits.contains(chosen)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * creates an address, the postal code is checked first: if it is valid,
     * all fields are set and the postal code is stored in uppercase,
     * otherwise all fields are set to null
     *
     * @param streetNo   the street number
     * @param street     the street name
     * @param city       the city
     * @param province   the province
     * @param postalCode the postal code
     */
    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (!isPostalCodeValid(postalCode)) {
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
            return;
        }
        this.streetNo = streetNo;
        this.street = street;
        this.city = city;
        this.province = province;
        this.postalCode = postalCode.toUpperCase();
    }

    /**
     * sets the postal code in uppercase, only if it is valid
     * an invalid postal code leaves the current value unchanged
     *
     * @param postalCode the new postal code
     */
    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}
