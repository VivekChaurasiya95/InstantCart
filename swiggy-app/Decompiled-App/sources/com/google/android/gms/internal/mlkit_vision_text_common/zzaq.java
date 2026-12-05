package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.compose.ui.unit.a;
import com.google.gson.internal.c;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzaq {
    public static int zza(int i2, String str) {
        if (i2 >= 0) {
            return i2;
        }
        c.t(a.i(i2, str, " cannot be negative but was: "));
        return 0;
    }

    public static void zzb(Object obj, Object obj2) {
        if (obj == null) {
            c.s("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            c.s(w.D("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
