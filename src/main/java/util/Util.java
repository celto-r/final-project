package util;

/**
 * utility methods used by other classes
 */
public class Util {

    /**
     * converts each word in a string to title case
     * words are separated by spaces, e.g. "computer SCIENCE" becomes "Computer Science"
     *
     * @param str the string to convert
     * @return the string in title case, or null if str is null
     */
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }

        String[] words = str.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }
            if (i < words.length - 1) {
                result += " ";
            }
        }

        return result;
    }
}