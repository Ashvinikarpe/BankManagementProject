package com.bank.util;

import java.util.Random;

public class AccountNumberGenerator {
    public static String generate() {
        return "BANK" + (new Random().nextInt(9000000) + 1000000);
    }
}
