package kotlin.time;

/* JADX INFO: loaded from: classes3.dex */
public class k extends i {
    public static final long b(long j2, DurationUnit durationUnit) {
        long j3;
        durationUnit.getClass();
        int i2 = j.f87582a[durationUnit.ordinal()];
        if (i2 == 1) {
            j3 = 86400000;
        } else if (i2 == 2) {
            j3 = 3600000;
        } else if (i2 == 3) {
            j3 = 60000;
        } else if (i2 == 4) {
            j3 = 1000;
        } else {
            if (i2 != 5) {
                com.google.gson.internal.c.j(durationUnit, "Wrong unit for millisMultiplier: ");
                return 0L;
            }
            j3 = 1;
        }
        if (j2 == 0) {
            return 0L;
        }
        if (j2 == 1) {
            if (j3 <= 4611686018427387903L) {
                return j3;
            }
        } else if (j3 != 1) {
            int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j2)) - Long.numberOfLeadingZeros(j3);
            if (iNumberOfLeadingZeros < 63) {
                return j2 * j3;
            }
            if (iNumberOfLeadingZeros <= 63) {
                long j4 = j2 * j3;
                if (j4 <= 4611686018427387903L) {
                    return j4;
                }
            }
        } else if (j2 <= 4611686018427387903L) {
            return j2;
        }
        return 4611686018427387903L;
    }
}
