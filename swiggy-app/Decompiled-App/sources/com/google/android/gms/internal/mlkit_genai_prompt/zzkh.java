package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzkh extends zzki {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzki zzc;

    public zzkh(zzki zzkiVar, int i2, int i3) {
        Objects.requireNonNull(zzkiVar);
        this.zzc = zzkiVar;
        this.zza = i2;
        this.zzb = i3;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        zziw.zza(i2, this.zzb, FirebaseAnalytics.Param.INDEX);
        return this.zzc.get(i2 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final Object[] zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzki, java.util.List
    /* JADX INFO: renamed from: zzi */
    public final zzki subList(int i2, int i3) {
        zziw.zzg(i2, i3, this.zzb);
        int i4 = this.zza;
        return this.zzc.subList(i2 + i4, i3 + i4);
    }
}
