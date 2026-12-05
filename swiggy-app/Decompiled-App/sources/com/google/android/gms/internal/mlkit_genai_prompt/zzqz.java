package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.prompt.GenerateContentRequest;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
final class zzqz extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzrm zzb;
    final /* synthetic */ GenerateContentRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzqz(zzrm zzrmVar, GenerateContentRequest generateContentRequest, d dVar) {
        super(2, dVar);
        this.zzb = zzrmVar;
        this.zzc = generateContentRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzqz(this.zzb, this.zzc, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzqz) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.zza;
        l.b(obj);
        if (i2 != 0) {
            return obj;
        }
        zzrm zzrmVar = this.zzb;
        GenerateContentRequest generateContentRequest = this.zzc;
        this.zza = 1;
        Object objCountTokens = zzrmVar.countTokens(generateContentRequest, this);
        return objCountTokens == coroutineSingletons ? coroutineSingletons : objCountTokens;
    }
}
