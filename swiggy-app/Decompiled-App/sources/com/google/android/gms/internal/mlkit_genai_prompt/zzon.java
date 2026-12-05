package com.google.android.gms.internal.mlkit_genai_prompt;

import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class zzon extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzpb zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzon(zzpb zzpbVar, d dVar) {
        super(dVar);
        this.zzb = zzpbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzv(null, this);
    }
}
