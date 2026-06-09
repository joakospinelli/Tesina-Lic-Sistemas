import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;

public class Topografia {
    // Simple immutable rational number using BigInteger
    static final class Fraction {
        final BigInteger num;
        final BigInteger den;

        Fraction(BigInteger n, BigInteger d) {
            if (d.signum() < 0) {
                n = n.negate();
                d = d.negate();
            }
            if (n.equals(BigInteger.ZERO)) {
                this.num = BigInteger.ZERO;
                this.den = BigInteger.ONE;
            } else {
                BigInteger g = n.gcd(d);
                this.num = n.divide(g);
                this.den = d.divide(g);
            }
        }

        static Fraction of(long n, long d) {
            return new Fraction(BigInteger.valueOf(n), BigInteger.valueOf(d));
        }

        Fraction add(Fraction other) {
            BigInteger n = this.num.multiply(other.den).add(other.num.multiply(this.den));
            BigInteger d = this.den.multiply(other.den);
            return new Fraction(n, d);
        }

        Fraction div(long k) {
            return new Fraction(this.num, this.den.multiply(BigInteger.valueOf(k)));
        }

        @Override
        public String toString() {
            if (den.equals(BigInteger.ONE)) return num.toString();
            return num + "/" + den;
        }
    }

    // Parser for the preorder representation: A (agua)=1, T (tierra)=0, M (mixta)=4 children
    static final class Parser {
        private final String s;
        private int idx = 0;

        Parser(String s) {
            this.s = s;
        }

        // skip whitespace handled by caller; here we expect compact string
        boolean hasNext() {
            return idx < s.length();
        }

        char nextChar() {
            return s.charAt(idx++);
        }

        Fraction parseNode() {
            if (!hasNext()) throw new IllegalArgumentException("Unexpected end of input");
            char c = Character.toUpperCase(nextChar());
            switch (c) {
                case 'A': // agua
                    return Fraction.of(1, 1);
                case 'T': // tierra
                    return Fraction.of(0, 1);
                case 'M': { // mixta: four components
                    Fraction sum = Fraction.of(0, 1);
                    for (int i = 0; i < 4; i++) {
                        // skip any whitespace inside representation (shouldn't be present here)
                        while (hasNext() && Character.isWhitespace(s.charAt(idx))) idx++;
                        sum = sum.add(parseNode());
                    }
                    return sum.div(4);
                }
                default:
                    throw new IllegalArgumentException("Invalid character: " + c);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;
        boolean any = false;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            // Remove whitespace to simplify parsing (parser handles compact strings)
            String compact = line.replaceAll("\\s+", "");
            Parser p = new Parser(compact);
            Fraction result = p.parseNode();
            System.out.println(result.toString());
            any = true;
        }
        if (!any) {
            System.err.println("Esperaba entrada por línea con una representación preorden usando A,T,M.");
        }
    }
}
