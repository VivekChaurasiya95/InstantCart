package com.google.android.gms.internal.mlkit_vision_barcode;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes.dex */
public final class zzdj {
    public static Object[] zza(Object[] objArr, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                c.s(l.i(i3, "at index "));
                return null;
            }
        }
        return objArr;
    }
}
