package com.google.android.gms.internal.mlkit_common;

import com.google.gson.internal.c;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzw {
    public static void zza(Object obj, Object obj2) {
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
