package j$.time;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.internal.MathMethodsKt;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class Duration implements TemporalAmount, Comparable<Duration>, Serializable {
    public static final Duration ZERO = new Duration(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f86961a;
    public final int b;

    static {
        BigInteger.valueOf(MathMethodsKt.NANOS_PER_SECOND);
    }

    public Duration(long j2, int i2) {
        this.f86961a = j2;
        this.b = i2;
    }

    public static Duration between(Temporal temporal, Temporal temporal2) {
        try {
            return ofNanos(temporal.l(temporal2, j$.time.temporal.a.NANOS));
        } catch (DateTimeException | ArithmeticException unused) {
            long jL = temporal.l(temporal2, j$.time.temporal.a.SECONDS);
            long j2 = 0;
            try {
                ChronoField chronoField = ChronoField.NANO_OF_SECOND;
                long j3 = temporal2.j(chronoField) - temporal.j(chronoField);
                if (jL > 0 && j3 < 0) {
                    jL++;
                } else if (jL < 0 && j3 > 0) {
                    jL--;
                }
                j2 = j3;
            } catch (DateTimeException unused2) {
            }
            return ofSeconds(jL, j2);
        }
    }

    public static Duration ofMillis(long j2) {
        long j3 = j2 / 1000;
        int i2 = (int) (j2 % 1000);
        if (i2 < 0) {
            i2 += 1000;
            j3--;
        }
        return y(j3, i2 * 1000000);
    }

    public static Duration ofMinutes(long j2) {
        return y(Math.multiplyExact(j2, 60L), 0);
    }

    public static Duration ofNanos(long j2) {
        long j3 = j2 / MathMethodsKt.NANOS_PER_SECOND;
        int i2 = (int) (j2 % MathMethodsKt.NANOS_PER_SECOND);
        if (i2 < 0) {
            i2 = (int) (((long) i2) + MathMethodsKt.NANOS_PER_SECOND);
            j3--;
        }
        return y(j3, i2);
    }

    public static Duration ofSeconds(long j2, long j3) {
        return y(Math.addExact(j2, Math.floorDiv(j3, MathMethodsKt.NANOS_PER_SECOND)), (int) Math.floorMod(j3, MathMethodsKt.NANOS_PER_SECOND));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 1, this);
    }

    public static Duration y(long j2, int i2) {
        return (((long) i2) | j2) == 0 ? ZERO : new Duration(j2, i2);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Duration duration) {
        Duration duration2 = duration;
        int iCompare = Long.compare(this.f86961a, duration2.f86961a);
        return iCompare != 0 ? iCompare : this.b - duration2.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Duration) {
            Duration duration = (Duration) obj;
            if (this.f86961a == duration.f86961a && this.b == duration.b) {
                return true;
            }
        }
        return false;
    }

    public int getNano() {
        return this.b;
    }

    public long getSeconds() {
        return this.f86961a;
    }

    public int hashCode() {
        long j2 = this.f86961a;
        return (this.b * 51) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public boolean isNegative() {
        return this.f86961a < 0;
    }

    public boolean isZero() {
        return (this.f86961a | ((long) this.b)) == 0;
    }

    @Override // j$.time.temporal.TemporalAmount
    public final Temporal p(Temporal temporal) {
        long j2 = this.f86961a;
        if (j2 != 0) {
            temporal = temporal.b(j2, j$.time.temporal.a.SECONDS);
        }
        int i2 = this.b;
        return i2 != 0 ? temporal.b(i2, j$.time.temporal.a.NANOS) : temporal;
    }

    public long toMillis() {
        long j2 = this.f86961a;
        long j3 = this.b;
        if (j2 < 0) {
            j2++;
            j3 -= MathMethodsKt.NANOS_PER_SECOND;
        }
        return Math.addExact(Math.multiplyExact(j2, 1000L), j3 / Constants.Network.MAX_PAYLOAD_SIZE);
    }

    public long toNanos() {
        long j2 = this.f86961a;
        long j3 = this.b;
        if (j2 < 0) {
            j2++;
            j3 -= MathMethodsKt.NANOS_PER_SECOND;
        }
        return Math.addExact(Math.multiplyExact(j2, MathMethodsKt.NANOS_PER_SECOND), j3);
    }

    public final String toString() {
        if (this == ZERO) {
            return "PT0S";
        }
        long j2 = this.f86961a;
        if (j2 < 0 && this.b > 0) {
            j2++;
        }
        long j3 = j2 / 3600;
        int i2 = (int) ((j2 % 3600) / 60);
        int i3 = (int) (j2 % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j3 != 0) {
            sb.append(j3);
            sb.append('H');
        }
        if (i2 != 0) {
            sb.append(i2);
            sb.append('M');
        }
        if (i3 == 0 && this.b == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (this.f86961a >= 0 || this.b <= 0 || i3 != 0) {
            sb.append(i3);
        } else {
            sb.append("-0");
        }
        if (this.b > 0) {
            int length = sb.length();
            long j4 = this.f86961a;
            int i4 = this.b;
            if (j4 < 0) {
                sb.append(2000000000 - ((long) i4));
            } else {
                sb.append(((long) i4) + MathMethodsKt.NANOS_PER_SECOND);
            }
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, FilenameUtils.EXTENSION_SEPARATOR);
        }
        sb.append('S');
        return sb.toString();
    }

    public static Duration ofSeconds(long j2) {
        return y(j2, 0);
    }
}
