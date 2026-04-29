package org.example;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class PasswordGenerator {
    private static final String DIGITS = "0123456789";
    private static final String LOWERS = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String SPECIALS = "#.,!@&^%*";
    private static final String ALL_CHARS = DIGITS + LOWERS + UPPERS + SPECIALS;

    public static String generate() {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        int length = rnd.nextInt(8, 17); // от 8 до 16 включительно

        char digit = DIGITS.charAt(rnd.nextInt(DIGITS.length()));
        char lower = LOWERS.charAt(rnd.nextInt(LOWERS.length()));
        char upper = UPPERS.charAt(rnd.nextInt(UPPERS.length()));
        char special = SPECIALS.charAt(rnd.nextInt(SPECIALS.length()));

        List<Character> password = new ArrayList<>();
        password.add(digit);
        password.add(lower);
        password.add(upper);
        password.add(special);

        for (int i = 4; i < length; i++) {
            password.add(ALL_CHARS.charAt(rnd.nextInt(ALL_CHARS.length())));
        }

        Collections.shuffle(password, rnd);
        StringBuilder sb = new StringBuilder();
        for (char c : password) sb.append(c);
        return sb.toString();
    }
}