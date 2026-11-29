class Solution {
    public int compress(char[] chars) {
        int write = 0; // Pointer to write compressed characters
        int read = 0;  // Pointer to read through the array

        while (read < chars.length) {
            char currentChar = chars[read];
            int count = 0;

            // Count consecutive occurrences of currentChar
            while (read < chars.length && chars[read] == currentChar) {
                read++;
                count++;
            }

            // Write the character to the array
            chars[write++] = currentChar;

            // If count > 1, convert count to characters and write each digit
            if (count > 1) {
                for (char digit : Integer.toString(count).toCharArray()) {
                    chars[write++] = digit;
                }
            }
        }

        return write; // 'write' represents the new length of the compressed array
    }
}