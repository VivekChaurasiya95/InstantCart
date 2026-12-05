package com.google.android.gms.internal.mlkit_genai_prompt;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class zzkw extends zzky implements Serializable {
    static final zzkw zza = new zzkw();

    private zzkw() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
