package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
final class zzkt extends zzlp {
    private final Object zza;
    private boolean zzb;

    public zzkt(Object obj) {
        this.zza = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.zzb;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zzb) {
            retrofit2.b.a();
            return null;
        }
        this.zzb = true;
        return this.zza;
    }
}
