package com.google.android.gms.internal.mlkit_common;

import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
public class zzaa {
    public static int zza(int i2, int i3) {
        if (i3 < 0) {
            a.d("cannot store more than MAX_VALUE elements");
            return 0;
        }
        int i4 = i2 + (i2 >> 1) + 1;
        if (i4 < i3) {
            int iHighestOneBit = Integer.highestOneBit(i3 - 1);
            i4 = iHighestOneBit + iHighestOneBit;
        }
        if (i4 < 0) {
            return Integer.MAX_VALUE;
        }
        return i4;
    }
}
