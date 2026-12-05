package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.prompt.GenerateContentRequest;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class zzrf extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzrm zzc;
    int zzd;
    GenerateContentRequest zze;
    String zzf;
    zzpn zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzrf(zzrm zzrmVar, d dVar) {
        super(dVar);
        this.zzc = zzrmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzu(null, null, null, this);
    }
}
