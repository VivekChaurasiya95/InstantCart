package kotlinx.datetime.internal;

import androidx.camera.core.impl.utils.o;
import com.squareup.wire.internal.MathMethodsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f88358a = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public static final o a(long j2, long j3) {
        long j4;
        long j5 = 0;
        if (j2 == 0 || j3 == 0) {
            return new o(0L, 0L, 2, (byte) 0);
        }
        if (j3 == -1) {
            if (j2 == Long.MIN_VALUE) {
                j4 = 0;
            } else {
                j4 = -j2;
            }
        } else if (j3 == 1) {
            j4 = j2;
        } else {
            j4 = j2 * j3;
            if (j4 / j3 != j2) {
                j4 = 0;
            }
        }
        if (j4 != 0) {
            return new o(j4 / MathMethodsKt.NANOS_PER_SECOND, j4 % MathMethodsKt.NANOS_PER_SECOND, 2, (byte) 0);
        }
        if (j3 == MathMethodsKt.NANOS_PER_SECOND) {
            return new o(j2, 0L, 2, (byte) 0);
        }
        if (j2 == MathMethodsKt.NANOS_PER_SECOND) {
            return new o(j3, 0L, 2, (byte) 0);
        }
        long j6 = j2 >= 0 ? 0L : -1L;
        long j7 = j3 >= 0 ? 0L : -1L;
        long j8 = j2 & 4294967295L;
        long j9 = (j2 >> 32) & 4294967295L;
        long j10 = j3 & 4294967295L;
        long j11 = (j3 >> 32) & 4294967295L;
        long j12 = (j9 * j7) + (j6 * j11);
        long j13 = (j7 * j8) + (j9 * j11) + (j6 * j10);
        long j14 = j9 * j10;
        long j15 = j11 * j8;
        long j16 = j8 * j10;
        long j17 = j16 & 4294967295L;
        long j18 = (j14 & 4294967295L) + (j15 & 4294967295L) + ((j16 >> 32) & 4294967295L);
        long j19 = j18 & 4294967295L;
        long j20 = ((j18 >> 32) & 4294967295L) + (j13 & 4294967295L) + ((j14 >> 32) & 4294967295L) + ((j15 >> 32) & 4294967295L);
        long j21 = j17 | (j19 << 32);
        long j22 = (((((j20 >> 32) & 4294967295L) + ((j13 >> 32) & 4294967295L)) + (j12 & 4294967295L)) << 32) | (j20 & 4294967295L);
        int i2 = ((j22 >> 63) & 1) == 1 ? -1 : 1;
        if (i2 == -1) {
            j21 = (~j21) + 1;
            j22 = ~j22;
            if (j21 == 0) {
                j22++;
            }
        }
        int i3 = 127;
        long j23 = 0;
        long j24 = 0;
        while (-1 < i3) {
            long j25 = j5;
            long j26 = (j24 << 1) | ((i3 < 64 ? j21 >> i3 : j22 >> (i3 - 64)) & 1);
            if (j26 >= MathMethodsKt.NANOS_PER_SECOND || j26 < j25) {
                j26 -= MathMethodsKt.NANOS_PER_SECOND;
                if (i3 >= 63) {
                    kotlinx.io.a.C("The result of a multiplication followed by division overflows a long");
                    return null;
                }
                j23 |= 1 << i3;
            }
            j24 = j26;
            i3--;
            j5 = j25;
        }
        long j27 = i2;
        return new o(j23 * j27, j27 * j24, 2, (byte) 0);
    }
}
