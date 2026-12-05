package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzlg extends zzkp {
    private final transient zzkl zza;
    private final transient zzki zzb;

    public zzlg(zzkl zzklVar, zzki zzkiVar) {
        this.zza = zzklVar;
        this.zzb = zzkiVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final int zza(Object[] objArr, int i2) {
        return this.zzb.zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final zzki zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    /* JADX INFO: renamed from: zze */
    public final zzlp iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final boolean zzf() {
        throw null;
    }
}
