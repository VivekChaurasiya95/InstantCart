package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzle extends zzki {
    final /* synthetic */ zzlf zza;

    public zzle(zzlf zzlfVar) {
        Objects.requireNonNull(zzlfVar);
        this.zza = zzlfVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i2) {
        zzlf zzlfVar = this.zza;
        zziw.zza(i2, zzlfVar.zzc, FirebaseAnalytics.Param.INDEX);
        int i3 = i2 + i2;
        Object obj = zzlfVar.zzb[i3];
        Objects.requireNonNull(obj);
        Object obj2 = zzlfVar.zzb[i3 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final boolean zzf() {
        return true;
    }
}
