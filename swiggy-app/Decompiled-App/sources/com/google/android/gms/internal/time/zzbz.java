package com.google.android.gms.internal.time;

import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbz {
    public static long zza(long j2, long j3) {
        long j4 = j2 + j3;
        zzd(((j2 ^ j3) < 0) | ((j2 ^ j4) >= 0), "checkedAdd", j2, j3);
        return j4;
    }

    public static long zzb(long j2, long j3) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j3) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2);
        long j4 = j2 * j3;
        if (iNumberOfLeadingZeros > 65) {
            return j4;
        }
        zzd(iNumberOfLeadingZeros >= 64, "checkedMultiply", j2, j3);
        zzd((j2 >= 0) | (j3 != Long.MIN_VALUE), "checkedMultiply", j2, j3);
        zzd(j2 == 0 || j4 / j2 == j3, "checkedMultiply", j2, j3);
        return j4;
    }

    public static long zzc(long j2, long j3) {
        long j4 = j2 - j3;
        zzd(((j2 ^ j3) >= 0) | ((j2 ^ j4) >= 0), "checkedSubtract", j2, j3);
        return j4;
    }

    private static void zzd(boolean z, String str, long j2, long j3) {
        if (z) {
            return;
        }
        a.C(androidx.compose.ui.unit.a.k(j3, ", ", ")", androidx.compose.ui.unit.a.o(j2, "overflow: ", str, "(")));
    }
}
