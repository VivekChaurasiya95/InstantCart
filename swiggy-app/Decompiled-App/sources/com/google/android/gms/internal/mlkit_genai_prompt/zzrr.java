package com.google.android.gms.internal.mlkit_genai_prompt;

import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class zzrr extends ContinuationImpl {
    Object zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzrt zzd;
    int zze;
    String zzf;
    zzrp zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzrr(zzrt zzrtVar, d dVar) {
        super(dVar);
        this.zzd = zzrtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return zzrt.zzd(this.zzd, null, null, this);
    }
}
