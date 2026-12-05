package com.google.android.gms.internal.mlkit_vision_common;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzi {
    public static void zza(Object obj, Object obj2) {
        if (obj == null) {
            Objects.toString(obj2);
            c.s("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            c.s(l.m(obj, "null value in entry: ", "=null"));
        }
    }
}
