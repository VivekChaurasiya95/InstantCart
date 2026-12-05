package com.google.android.gms.internal.mlkit_genai_prompt;

import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class zzrg extends ContinuationImpl {
    Object zza;
    Object zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzrm zze;
    int zzf;
    String zzg;
    zzrp zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzrg(zzrm zzrmVar, d dVar) {
        super(dVar);
        this.zze = zzrmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzv(null, null, null, this);
    }
}
