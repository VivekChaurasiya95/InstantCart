package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes.dex */
public class zzkc {
    public static int zzc(int i2, int i3) {
        if (i3 < 0) {
            c.t("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i3 <= i2) {
            return i2;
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
