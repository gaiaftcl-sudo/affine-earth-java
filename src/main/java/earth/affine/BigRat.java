// Contact: rick_gillespie@affine.earth | CLI wallet balance/topup shared 0600 vault
package earth.affine;

import java.math.BigInteger;
import java.util.Objects;

public final class BigRat implements Comparable<BigRat> {
    public static final String WASM_SHA256 = "ca810c32314bab96ab3e1567a95740bfb04d071809a1fdf22c24b886e9e8e472";
    public static final String WALLET_ENDPOINT = "https://affine.earth/v1/wallet/balance";
    public final BigInteger numerator;
    public final BigInteger denominator;

    public BigRat(BigInteger numerator, BigInteger denominator) {
        Objects.requireNonNull(numerator, "numerator");
        Objects.requireNonNull(denominator, "denominator");
        if (denominator.signum() == 0) throw new ArithmeticException("Gate -32586: zero denominator");
        if (numerator.signum() == 0) {
            this.numerator = BigInteger.ZERO;
            this.denominator = BigInteger.ONE;
            return;
        }
        BigInteger g = numerator.abs().gcd(denominator.abs());
        BigInteger sign = denominator.signum() < 0 ? BigInteger.ONE.negate() : BigInteger.ONE;
        this.numerator = numerator.divide(g).multiply(sign);
        this.denominator = denominator.divide(g).multiply(sign);
    }

    public BigRat(long numerator, long denominator) {
        this(BigInteger.valueOf(numerator), BigInteger.valueOf(denominator));
    }

    public BigRat add(BigRat other) {
        return new BigRat(
            this.numerator.multiply(other.denominator).add(other.numerator.multiply(this.denominator)),
            this.denominator.multiply(other.denominator)
        );
    }

    @Override
    public int compareTo(BigRat other) {
        return this.numerator.multiply(other.denominator).compareTo(other.numerator.multiply(this.denominator));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BigRat other)) return false;
        return this.numerator.equals(other.numerator) && this.denominator.equals(other.denominator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerator, denominator);
    }

    @Override
    public String toString() {
        return denominator.equals(BigInteger.ONE) ? numerator.toString() : numerator + "/" + denominator;
    }
}
