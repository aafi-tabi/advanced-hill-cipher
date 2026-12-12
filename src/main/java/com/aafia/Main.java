package com.aafia;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        // 1. Encrypt → qXATj6ttg40=
        System.out.println(AdvancedHillCipher.encrypt("hello", "Hello"));

// 2. Decrypt → hello
        System.out.println(AdvancedHillCipher.decrypt("qXATj6ttg40=", "Hello"));

// 3. Round-trip with 0, 3, 4 and 8 characters
        String[] texts = {"", "abc", "abcd", "abcdefgh"};
        for (String t : texts) {
            String back = AdvancedHillCipher.decrypt(AdvancedHillCipher.encrypt(t, "Hello"), "Hello");
            System.out.println("[" + t + "] -> [" + back + "] " + t.equals(back));
        }

// 4. Urdu text and emoji round-trip
        String[] special = {"سلام", "hi 😀"};
        for (String t : special) {
            String back = AdvancedHillCipher.decrypt(AdvancedHillCipher.encrypt(t, "Hello"), "Hello");
            System.out.println(t + " -> " + back + " " + t.equals(back));
        }

// 5. Wrong key → error, or garbage text
        try {
            System.out.println(AdvancedHillCipher.decrypt("qXATj6ttg40=", "abcde"));
        } catch (IllegalArgumentException e) {
            System.out.println("Wrong key: " + e.getMessage());
        }

// 6. Invalid Base64 → "Ciphertext is not valid Base64"
        try {
            System.out.println(AdvancedHillCipher.decrypt("!!!", "Hello"));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }


    }
}
