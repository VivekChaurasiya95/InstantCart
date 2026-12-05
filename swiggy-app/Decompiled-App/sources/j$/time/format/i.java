package j$.time.format;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.internal.MathMethodsKt;
import j$.time.DateTimeException;
import j$.time.temporal.TemporalField;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public class i implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long[] f87079f = {0, 10, 100, 1000, 10000, 100000, Constants.Network.MAX_PAYLOAD_SIZE, 10000000, 100000000, MathMethodsKt.NANOS_PER_SECOND, 10000000000L};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemporalField f87080a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f87081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SignStyle f87082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f87083e;

    public i(TemporalField temporalField, int i2, int i3, SignStyle signStyle) {
        this.f87080a = temporalField;
        this.b = i2;
        this.f87081c = i3;
        this.f87082d = signStyle;
        this.f87083e = 0;
    }

    public boolean b(u uVar) {
        int i2 = this.f87083e;
        if (i2 != -1) {
            return i2 > 0 && this.b == this.f87081c && this.f87082d == SignStyle.NOT_NEGATIVE;
        }
        return true;
    }

    public int c(u uVar, long j2, int i2, int i3) {
        return uVar.f(this.f87080a, j2, i2, i3);
    }

    public i d() {
        if (this.f87083e == -1) {
            return this;
        }
        return new i(this.f87080a, this.b, this.f87081c, this.f87082d, -1);
    }

    public i e(int i2) {
        return new i(this.f87080a, this.b, this.f87081c, this.f87082d, this.f87083e + i2);
    }

    @Override // j$.time.format.e
    public boolean p(w wVar, StringBuilder sb) {
        TemporalField temporalField = this.f87080a;
        Long lA = wVar.a(temporalField);
        if (lA == null) {
            return false;
        }
        long jA = a(wVar, lA.longValue());
        a0 a0Var = wVar.b.f87044c;
        String string = jA == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jA));
        int length = string.length();
        int i2 = this.f87081c;
        if (length > i2) {
            throw new DateTimeException("Field " + temporalField + " cannot be printed as the value " + jA + " exceeds the maximum print width of " + i2);
        }
        a0Var.getClass();
        int i3 = this.b;
        SignStyle signStyle = this.f87082d;
        if (jA >= 0) {
            int i4 = b.f87059a[signStyle.ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    sb.append('+');
                }
            } else if (i3 < 19 && jA >= f87079f[i3]) {
                sb.append('+');
            }
        } else {
            int i5 = b.f87059a[signStyle.ordinal()];
            if (i5 == 1 || i5 == 2 || i5 == 3) {
                sb.append('-');
            } else if (i5 == 4) {
                throw new DateTimeException("Field " + temporalField + " cannot be printed as the value " + jA + " cannot be negative according to the SignStyle");
            }
        }
        for (int i6 = 0; i6 < i3 - string.length(); i6++) {
            sb.append('0');
        }
        sb.append(string);
        return true;
    }

    public String toString() {
        int i2 = this.f87081c;
        TemporalField temporalField = this.f87080a;
        SignStyle signStyle = this.f87082d;
        int i3 = this.b;
        if (i3 == 1 && i2 == 19 && signStyle == SignStyle.NORMAL) {
            return "Value(" + temporalField + ")";
        }
        if (i3 == i2 && signStyle == SignStyle.NOT_NEGATIVE) {
            return "Value(" + temporalField + "," + i3 + ")";
        }
        return "Value(" + temporalField + "," + i3 + "," + i2 + "," + signStyle + ")";
    }

    @Override // j$.time.format.e
    public int y(u uVar, CharSequence charSequence, int i2) {
        int i3;
        boolean z;
        boolean z2;
        BigInteger bigIntegerAdd;
        boolean z3;
        boolean z4;
        int i4;
        long j2;
        int length = charSequence.length();
        if (i2 == length) {
            return ~i2;
        }
        char cCharAt = charSequence.charAt(i2);
        DateTimeFormatter dateTimeFormatter = uVar.f87115a;
        dateTimeFormatter.f87044c.getClass();
        int i5 = this.f87081c;
        SignStyle signStyle = this.f87082d;
        int i6 = this.b;
        int i7 = 0;
        boolean z5 = true;
        if (cCharAt == '+') {
            boolean z6 = uVar.f87116c;
            boolean z7 = i6 == i5;
            int iOrdinal = signStyle.ordinal();
            if (iOrdinal == 0 ? z6 : !(iOrdinal == 1 || iOrdinal == 4 || (!z6 && !z7))) {
                return ~i2;
            }
            i3 = i2 + 1;
            z = false;
            z2 = true;
        } else {
            dateTimeFormatter.f87044c.getClass();
            if (cCharAt == '-') {
                boolean z8 = uVar.f87116c;
                boolean z9 = i6 == i5;
                int iOrdinal2 = signStyle.ordinal();
                if (iOrdinal2 != 0 && iOrdinal2 != 1 && iOrdinal2 != 4 && (z8 || z9)) {
                    return ~i2;
                }
                i3 = i2 + 1;
                z2 = false;
                z = true;
            } else {
                if (signStyle == SignStyle.ALWAYS && uVar.f87116c) {
                    return ~i2;
                }
                i3 = i2;
                z = false;
                z2 = false;
            }
        }
        int i8 = (uVar.f87116c || b(uVar)) ? i6 : 1;
        int i9 = i3 + i8;
        if (i9 > length) {
            return ~i3;
        }
        if (!uVar.f87116c && !b(uVar)) {
            i5 = 9;
        }
        int i10 = this.f87083e;
        int iMax = Math.max(i10, 0) + i5;
        while (true) {
            bigIntegerAdd = null;
            if (i7 >= 2) {
                z3 = z;
                z4 = z2;
                i4 = i3;
                j2 = 0;
                break;
            }
            int iMin = Math.min(i3 + iMax, length);
            boolean z10 = z5;
            long j3 = 0;
            int i11 = i3;
            while (true) {
                if (i11 >= iMin) {
                    z3 = z;
                    break;
                }
                int i12 = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                dateTimeFormatter.f87044c.getClass();
                int i13 = cCharAt2 - '0';
                z3 = z;
                if (i13 < 0 || i13 > 9) {
                    i13 = -1;
                }
                if (i13 < 0) {
                    if (i11 >= i9) {
                        break;
                    }
                    return ~i3;
                }
                if (i12 - i3 > 18) {
                    if (bigIntegerAdd == null) {
                        bigIntegerAdd = BigInteger.valueOf(j3);
                    }
                    bigIntegerAdd = bigIntegerAdd.multiply(BigInteger.TEN).add(BigInteger.valueOf(i13));
                } else {
                    j3 = (j3 * 10) + ((long) i13);
                }
                i11 = i12;
                z = z3;
                dateTimeFormatter = dateTimeFormatter;
                z2 = z2;
            }
            DateTimeFormatter dateTimeFormatter2 = dateTimeFormatter;
            z4 = z2;
            if (i10 <= 0 || i7 != 0) {
                i4 = i11;
                j2 = j3;
                break;
            }
            int iMax2 = Math.max(i8, (i11 - i3) - i10);
            i7++;
            z5 = z10;
            z = z3;
            dateTimeFormatter = dateTimeFormatter2;
            z2 = z4;
            iMax = iMax2;
        }
        BigInteger bigIntegerDivide = bigIntegerAdd;
        if (z3) {
            if (bigIntegerDivide != null) {
                if (bigIntegerDivide.equals(BigInteger.ZERO) && uVar.f87116c) {
                    return ~(i3 - 1);
                }
                bigIntegerDivide = bigIntegerDivide.negate();
            } else {
                if (j2 == 0 && uVar.f87116c) {
                    return ~(i3 - 1);
                }
                j2 = -j2;
            }
        } else if (signStyle == SignStyle.EXCEEDS_PAD && uVar.f87116c) {
            int i14 = i4 - i3;
            if (z4) {
                if (i14 <= i6) {
                    return ~(i3 - 1);
                }
            } else if (i14 > i6) {
                return ~i3;
            }
        }
        if (bigIntegerDivide == null) {
            return c(uVar, j2, i3, i4);
        }
        if (bigIntegerDivide.bitLength() > 63) {
            bigIntegerDivide = bigIntegerDivide.divide(BigInteger.TEN);
            i4--;
        }
        return c(uVar, bigIntegerDivide.longValue(), i3, i4);
    }

    public i(TemporalField temporalField, int i2, int i3, SignStyle signStyle, int i4) {
        this.f87080a = temporalField;
        this.b = i2;
        this.f87081c = i3;
        this.f87082d = signStyle;
        this.f87083e = i4;
    }

    public long a(w wVar, long j2) {
        return j2;
    }
}
