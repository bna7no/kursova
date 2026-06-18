package rsa;

import java.math.BigInteger;
import java.util.List;

public class RSATester {

    public static void runTests() {

        System.out.println("\n===== ТЕСТ RSA =====");

        testText("Hello RSA", "Тест 1");
        testText("Привіт RSA", "Тест 2");

        testKey();

        System.out.println("Тести завершено.");
    }

    private static void testText(String text, String name) {

        RSAKeyPair keys = RSAService.generateKeys(512);

        List<BigInteger> cipher =
                RSAService.encrypt(text, keys.getE(), keys.getN());

        String result =
                RSAService.decrypt(cipher, keys.getD(), keys.getN());

        if(text.equals(result)) {
            System.out.println(name + " OK");
        } else {
            System.out.println(name + " ERROR");
        }
    }

    private static void testKey() {

        RSAKeyPair keys = RSAService.generateKeys(512);

        if(keys.getKeySize() >= 500) {
            System.out.println("Ключ OK");
        } else {
            System.out.println("Ключ ERROR");
        }
    }
}