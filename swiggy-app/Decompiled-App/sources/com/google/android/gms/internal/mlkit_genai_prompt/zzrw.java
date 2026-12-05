package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.prompt.GenerateContentRequest;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class zzrw extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzrx zzb;
    int zzc;
    zzrx zzd;
    GenerateContentRequest zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzrw(zzrx zzrxVar, d dVar) {
        super(dVar);
        this.zzb = zzrxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return zzrx.zze(this.zzb, null, null, null, this);
    }
}
