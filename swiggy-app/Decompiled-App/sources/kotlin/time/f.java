package kotlin.time;

import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.squareup.wire.internal.MathMethodsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Comparable {

    @NotNull
    public static final e b = new e(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f87576c = com.google.android.play.core.appupdate.b.R(4611686018427387903L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f87577d = com.google.android.play.core.appupdate.b.R(-4611686018427387903L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f87578e = 9223372036854759646L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87579a;

    public static final long a(long j2, long j3) {
        long j4 = j3 / Constants.Network.MAX_PAYLOAD_SIZE;
        long jH = com.google.android.play.core.appupdate.b.H(j2, j4);
        if (-4611686018426L > jH || jH >= 4611686018427L) {
            return com.google.android.play.core.appupdate.b.R(jH);
        }
        return com.google.android.play.core.appupdate.b.T((jH * Constants.Network.MAX_PAYLOAD_SIZE) + (j3 - (j4 * Constants.Network.MAX_PAYLOAD_SIZE)));
    }

    public static final void b(StringBuilder sb, int i2, int i3, int i4, String str, boolean z) {
        sb.append(i2);
        if (i3 != 0) {
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            String strW = StringsKt.W(i4, String.valueOf(i3));
            int i5 = -1;
            int length = strW.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i6 = length - 1;
                    if (strW.charAt(length) != '0') {
                        i5 = length;
                        break;
                    } else if (i6 < 0) {
                        break;
                    } else {
                        length = i6;
                    }
                }
            }
            int i7 = i5 + 1;
            if (z || i7 >= 3) {
                sb.append((CharSequence) strW, 0, ((i5 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strW, 0, i7);
            }
        }
        sb.append(str);
    }

    public static int c(long j2, long j3) {
        long j4 = j2 ^ j3;
        if (j4 < 0 || (((int) j4) & 1) == 0) {
            return Intrinsics.g(j2, j3);
        }
        int i2 = (((int) j2) & 1) - (((int) j3) & 1);
        return i(j2) ? -i2 : i2;
    }

    public static final boolean d(long j2, long j3) {
        return j2 == j3;
    }

    public static final long e(long j2) {
        return ((((int) j2) & 1) != 1 || h(j2)) ? k(j2, DurationUnit.MILLISECONDS) : j2 >> 1;
    }

    public static final long f(long j2) {
        long j3 = j2 >> 1;
        if ((((int) j2) & 1) == 0) {
            return j3;
        }
        if (j3 > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (j3 < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return j3 * Constants.Network.MAX_PAYLOAD_SIZE;
    }

    public static final int g(long j2) {
        if (h(j2)) {
            return 0;
        }
        return (int) ((((int) j2) & 1) == 1 ? ((j2 >> 1) % 1000) * Constants.Network.MAX_PAYLOAD_SIZE : (j2 >> 1) % MathMethodsKt.NANOS_PER_SECOND);
    }

    public static final boolean h(long j2) {
        return j2 == f87576c || j2 == f87577d;
    }

    public static final boolean i(long j2) {
        return j2 < 0;
    }

    public static final long j(long j2, long j3) {
        int i2 = ((int) j2) & 1;
        if (i2 != (((int) j3) & 1)) {
            return i2 == 1 ? a(j2 >> 1, j3 >> 1) : a(j3 >> 1, j2 >> 1);
        }
        if (i2 == 0) {
            long j4 = (j2 >> 1) + (j3 >> 1);
            return (-4611686018426999999L > j4 || j4 >= 4611686018427000000L) ? com.google.android.play.core.appupdate.b.R(j4 / Constants.Network.MAX_PAYLOAD_SIZE) : com.google.android.play.core.appupdate.b.T(j4);
        }
        long jH = com.google.android.play.core.appupdate.b.H(j2 >> 1, j3 >> 1);
        if (jH != 9223372036854759646L) {
            return (jH == 4611686018427387903L || jH == -4611686018427387903L) ? com.google.android.play.core.appupdate.b.R(jH) : com.google.android.play.core.appupdate.b.S(jH);
        }
        com.google.gson.internal.c.t("Summing infinite durations of different signs yields an undefined result.");
        return 0L;
    }

    public static final long k(long j2, DurationUnit durationUnit) {
        durationUnit.getClass();
        if (j2 == f87576c) {
            return Long.MAX_VALUE;
        }
        if (j2 == f87577d) {
            return Long.MIN_VALUE;
        }
        long j3 = j2 >> 1;
        DurationUnit durationUnit2 = (((int) j2) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
        durationUnit2.getClass();
        return durationUnit.getTimeUnit().convert(j3, durationUnit2.getTimeUnit());
    }

    public static final long l(long j2) {
        long j3 = ((-(j2 >> 1)) << 1) + ((long) (((int) j2) & 1));
        b.getClass();
        int i2 = g.f87580a;
        return j3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.f87579a, ((f) obj).f87579a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f87579a == ((f) obj).f87579a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f87579a);
    }

    public final String toString() {
        long jL = this.f87579a;
        if (jL == 0) {
            return "0s";
        }
        if (jL == f87576c) {
            return "Infinity";
        }
        if (jL == f87577d) {
            return "-Infinity";
        }
        boolean zI = i(jL);
        StringBuilder sb = new StringBuilder();
        if (zI) {
            sb.append('-');
        }
        if (i(jL)) {
            jL = l(jL);
        }
        long jK = k(jL, DurationUnit.DAYS);
        int i2 = 0;
        int iK = h(jL) ? 0 : (int) (k(jL, DurationUnit.HOURS) % 24);
        int iK2 = h(jL) ? 0 : (int) (k(jL, DurationUnit.MINUTES) % 60);
        int iK3 = h(jL) ? 0 : (int) (k(jL, DurationUnit.SECONDS) % 60);
        int iG = g(jL);
        boolean z = jK != 0;
        boolean z2 = iK != 0;
        boolean z3 = iK2 != 0;
        boolean z4 = (iK3 == 0 && iG == 0) ? false : true;
        if (z) {
            sb.append(jK);
            sb.append('d');
            i2 = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i3 = i2 + 1;
            if (i2 > 0) {
                sb.append(SafeJsonPrimitive.NULL_CHAR);
            }
            sb.append(iK);
            sb.append('h');
            i2 = i3;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i4 = i2 + 1;
            if (i2 > 0) {
                sb.append(SafeJsonPrimitive.NULL_CHAR);
            }
            sb.append(iK2);
            sb.append('m');
            i2 = i4;
        }
        if (z4) {
            int i5 = i2 + 1;
            if (i2 > 0) {
                sb.append(SafeJsonPrimitive.NULL_CHAR);
            }
            if (iK3 != 0 || z || z2 || z3) {
                b(sb, iK3, iG, 9, "s", false);
            } else if (iG >= 1000000) {
                b(sb, iG / 1000000, iG % 1000000, 6, "ms", false);
            } else if (iG >= 1000) {
                b(sb, iG / 1000, iG % 1000, 3, "us", false);
            } else {
                sb.append(iG);
                sb.append("ns");
            }
            i2 = i5;
        }
        if (zI && i2 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
