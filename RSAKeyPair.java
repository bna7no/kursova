package rsa;

import java.math.BigInteger;

public class RSAKeyPair {

    private BigInteger e;
    private BigInteger d;
    private BigInteger n;

    public RSAKeyPair(BigInteger e, BigInteger d, BigInteger n) {
        this.e = e;
        this.d = d;
        this.n = n;
    }

    public BigInteger getE() {
        return e;
    }

    public BigInteger getD() {
        return d;
    }

    public BigInteger getN() {
        return n;
    }

    public int getKeySize() {
        return n.bitLength();
    }
}