package rsa;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class RSAService {

    static SecureRandom random = new SecureRandom();

    public static RSAKeyPair generateKeys(int bits) {

        BigInteger p = BigInteger.probablePrime(bits / 2, random);
        BigInteger q = BigInteger.probablePrime(bits / 2, random);

        while (p.equals(q)) {
            q = BigInteger.probablePrime(bits / 2, random);
        }

        BigInteger n = p.multiply(q);
        BigInteger phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));

        BigInteger e = BigInteger.valueOf(65537);

        while (phi.gcd(e).intValue() != 1) {
            e = e.add(BigInteger.TWO);
        }

        BigInteger d = e.modInverse(phi);

        return new RSAKeyPair(e, d, n);
    }

    public static List<BigInteger> encrypt(String text, BigInteger e, BigInteger n) {

        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);

        List<BigInteger> list = new ArrayList<>();

        for (int i = 0; i < bytes.length; i++) {

            int code = bytes[i] & 255;

            BigInteger m = BigInteger.valueOf(code);

            BigInteger enc = m.modPow(e, n);

            list.add(enc);
        }

        return list;
    }

    public static String decrypt(List<BigInteger> cipher, BigInteger d, BigInteger n) {

        byte[] bytes = new byte[cipher.size()];

        for (int i = 0; i < cipher.size(); i++) {

            BigInteger num = cipher.get(i);

            BigInteger dec = num.modPow(d, n);

            bytes[i] = dec.byteValue();
        }

        return new String(bytes, StandardCharsets.UTF_8);
    }

    public static String cipherToString(List<BigInteger> cipher) {

        StringBuilder str = new StringBuilder();

        for (int i = 0; i < cipher.size(); i++) {

            str.append(cipher.get(i).toString(16));
            str.append(" ");
        }

        return str.toString();
    }
}