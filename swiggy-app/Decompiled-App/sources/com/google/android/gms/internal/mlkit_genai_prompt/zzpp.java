package com.google.android.gms.internal.mlkit_genai_prompt;

import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
final class zzpp extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    /* synthetic */ Object zze;
    final /* synthetic */ zzpx zzf;
    int zzg;
    zzpx zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzpp(zzpx zzpxVar, d dVar) {
        super(dVar);
        this.zzf = zzpxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zze = obj;
        this.zzg |= Integer.MIN_VALUE;
        return zzpx.zzc(this.zzf, this);
    }
}
