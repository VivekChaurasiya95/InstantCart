package com.google.android.gms.internal.mlkit_genai_prompt;

import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzkj {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    public zzkj(Object obj, Object obj2, Object obj3) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = obj3;
    }

    public final IllegalArgumentException zza() {
        Object obj = this.zzc;
        Object obj2 = this.zzb;
        Object obj3 = this.zza;
        String strValueOf = String.valueOf(obj3);
        String strValueOf2 = String.valueOf(obj2);
        return new IllegalArgumentException(w.p(w.w("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and "), String.valueOf(obj3), "=", String.valueOf(obj)));
    }
}
