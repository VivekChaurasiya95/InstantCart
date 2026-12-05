package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes4.dex */
final class zzkg extends zzki {
    private final transient zzki zza;

    public zzkg(zzki zzkiVar) {
        this.zza = zzkiVar;
    }

    private final int zzq(int i2) {
        return (this.zza.size() - 1) - i2;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzki, com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        zzki zzkiVar = this.zza;
        zziw.zza(i2, zzkiVar.size(), FirebaseAnalytics.Param.INDEX);
        return zzkiVar.get(zzq(i2));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzki, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.zza.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return zzq(iLastIndexOf);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzki, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.zza.indexOf(obj);
        if (iIndexOf >= 0) {
            return zzq(iIndexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final boolean zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzki
    public final zzki zzh() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzki, java.util.List
    /* JADX INFO: renamed from: zzi */
    public final zzki subList(int i2, int i3) {
        zzki zzkiVar = this.zza;
        zziw.zzg(i2, i3, zzkiVar.size());
        return zzkiVar.subList(zzkiVar.size() - i3, zzkiVar.size() - i2).zzh();
    }
}
