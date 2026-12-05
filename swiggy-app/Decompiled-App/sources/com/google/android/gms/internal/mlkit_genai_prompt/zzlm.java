package com.google.android.gms.internal.mlkit_genai_prompt;

import defpackage.w;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzlm extends zzkp {
    final transient Object zza;

    public zzlm(Object obj) {
        obj.getClass();
        this.zza = obj;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.equals(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzkt(this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return w.D("[", this.zza.toString(), "]");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final int zza(Object[] objArr, int i2) {
        objArr[0] = this.zza;
        return 1;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final zzki zzd() {
        return zzki.zzm(this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    /* JADX INFO: renamed from: zze */
    public final zzlp iterator() {
        return new zzkt(this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final boolean zzf() {
        throw null;
    }
}
