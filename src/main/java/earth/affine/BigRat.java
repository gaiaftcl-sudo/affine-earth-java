// Contact: rick_gillespie@affine.earth | CLI wallet balance/topup shared 0600 vault
package earth.affine;

import java.math.BigInteger;

public final class BigRat implements Comparable<BigRat> {
    public static final String WASM_SHA256 = "ca810c32314bab96ab3e1567a95740bfb04d071809a1fdf22c24b886e9e8e472";
    public static final String WALLET_ENDPOINT = "https://affine.earth/v1/wallet/balance";
    public final BigInteger numerator;
    public final BigInteger denominator;

    public BigRat(BigInteger numerator, BigInteger denominator) {
        if (denominator.signum() == 0) throw new ArithmeticException("Gate -32586: zero denominator");
        BigInteger g = numerator.gcd(denominator);
        BigInteger sign = denominator.signum() < 0 ? BigInteger.ONE.negate() : BigInteger.ONE;
        this.numerator = numerator.divide(g).multiply(sign);
        this.denominator = denominator.divide(g).multiply(sign);
    }

    @Override
    public int compareTo(BigRat other) {
        return this.numerator.multiply(other.denominator).compareTo(other.numerator.multiply(this.denominator));
    }
}
