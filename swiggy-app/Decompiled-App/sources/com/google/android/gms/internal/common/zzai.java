package com.google.android.gms.internal.common;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes.dex */
public final class zzai {
    public static Object[] zza(Object[] objArr, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                c.s(l.u(new StringBuilder(String.valueOf(i3).length() + 9), "at index ", i3));
                return null;
            }
        }
        return objArr;
    }
}
