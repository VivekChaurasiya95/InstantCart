package j$.time.format;

import j$.time.temporal.TemporalField;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Objects;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f87077g;

    public f(TemporalField temporalField, int i2, int i3, boolean z) {
        this(temporalField, i2, i3, z, 0);
        Objects.requireNonNull(temporalField, "field");
        j$.time.temporal.q qVarRange = temporalField.range();
        if (qVarRange.f87164a != qVarRange.b || qVarRange.f87165c != qVarRange.f87166d) {
            throw new IllegalArgumentException(j$.time.b.a("Field must have a fixed set of values: ", temporalField));
        }
        if (i2 < 0 || i2 > 9) {
            j$.time.g.k("Minimum width must be from 0 to 9 inclusive but was ", i2);
            throw null;
        }
        if (i3 < 1 || i3 > 9) {
            j$.time.g.k("Maximum width must be from 1 to 9 inclusive but was ", i3);
            throw null;
        }
        if (i3 >= i2) {
            return;
        }
        throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i3 + " < " + i2);
    }

    @Override // j$.time.format.i
    public final boolean b(u uVar) {
        return uVar.f87116c && this.b == this.f87081c && !this.f87077g;
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.f87083e == -1) {
            return this;
        }
        return new f(this.f87080a, this.b, this.f87081c, this.f87077g, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i2) {
        return new f(this.f87080a, this.b, this.f87081c, this.f87077g, this.f87083e + i2);
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final boolean p(w wVar, StringBuilder sb) {
        TemporalField temporalField = this.f87080a;
        Long lA = wVar.a(temporalField);
        if (lA == null) {
            return false;
        }
        a0 a0Var = wVar.b.f87044c;
        long jLongValue = lA.longValue();
        j$.time.temporal.q qVarRange = temporalField.range();
        qVarRange.b(jLongValue, temporalField);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(qVarRange.f87164a);
        BigDecimal bigDecimalAdd = BigDecimal.valueOf(qVarRange.f87166d).subtract(bigDecimalValueOf).add(BigDecimal.ONE);
        BigDecimal bigDecimalSubtract = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal bigDecimalDivide = bigDecimalSubtract.divide(bigDecimalAdd, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (bigDecimalDivide.compareTo(bigDecimal) != 0) {
            bigDecimal = bigDecimalDivide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalDivide.stripTrailingZeros();
        }
        int iScale = bigDecimal.scale();
        boolean z = this.f87077g;
        int i2 = this.b;
        if (iScale != 0) {
            String strSubstring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i2), this.f87081c), roundingMode).toPlainString().substring(2);
            a0Var.getClass();
            if (z) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            sb.append(strSubstring);
            return true;
        }
        if (i2 > 0) {
            if (z) {
                a0Var.getClass();
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            for (int i3 = 0; i3 < i2; i3++) {
                a0Var.getClass();
                sb.append('0');
            }
        }
        return true;
    }

    @Override // j$.time.format.i
    public final String toString() {
        return "Fraction(" + this.f87080a + "," + this.b + "," + this.f87081c + (this.f87077g ? ",DecimalPoint" : "") + ")";
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final int y(u uVar, CharSequence charSequence, int i2) {
        boolean z = uVar.f87116c;
        DateTimeFormatter dateTimeFormatter = uVar.f87115a;
        int i3 = (z || b(uVar)) ? this.b : 0;
        int i4 = (uVar.f87116c || b(uVar)) ? this.f87081c : 9;
        int length = charSequence.length();
        if (i2 != length) {
            if (this.f87077g) {
                char cCharAt = charSequence.charAt(i2);
                dateTimeFormatter.f87044c.getClass();
                if (cCharAt == '.') {
                    i2++;
                } else if (i3 > 0) {
                    return ~i2;
                }
            }
            int i5 = i2;
            int i6 = i3 + i5;
            if (i6 > length) {
                return ~i5;
            }
            int iMin = Math.min(i4 + i5, length);
            int i7 = 0;
            int i8 = i5;
            while (i8 < iMin) {
                int i9 = i8 + 1;
                char cCharAt2 = charSequence.charAt(i8);
                dateTimeFormatter.f87044c.getClass();
                int i10 = cCharAt2 - '0';
                if (i10 < 0 || i10 > 9) {
                    i10 = -1;
                }
                if (i10 < 0) {
                    if (i9 >= i6) {
                        break;
                    }
                    return ~i5;
                }
                i7 = (i7 * 10) + i10;
                i8 = i9;
            }
            BigDecimal bigDecimalMovePointLeft = new BigDecimal(i7).movePointLeft(i8 - i5);
            j$.time.temporal.q qVarRange = this.f87080a.range();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(qVarRange.f87164a);
            return uVar.f(this.f87080a, bigDecimalMovePointLeft.multiply(BigDecimal.valueOf(qVarRange.f87166d).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact(), i5, i8);
        }
        if (i3 > 0) {
            return ~i2;
        }
        return i2;
    }

    public f(TemporalField temporalField, int i2, int i3, boolean z, int i4) {
        super(temporalField, i2, i3, SignStyle.NOT_NEGATIVE, i4);
        this.f87077g = z;
    }
}
