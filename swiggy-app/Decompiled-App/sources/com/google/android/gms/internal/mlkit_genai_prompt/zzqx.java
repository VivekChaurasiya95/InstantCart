package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.concurrent.futures.j;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
final class zzqx extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzrm zzb;
    final /* synthetic */ j zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzqx(zzrm zzrmVar, j jVar, d dVar) {
        super(2, dVar);
        this.zzb = zzrmVar;
        this.zzc = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzqx(this.zzb, this.zzc, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzqx) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (this.zza != 0) {
                l.b(obj);
            } else {
                l.b(obj);
                zzrm zzrmVar = this.zzb;
                this.zza = 1;
                if (zzrmVar.clearImplicitCaches(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            this.zzc.b(null);
        } catch (Exception e2) {
            this.zzc.d(e2);
        }
        return Unit.f87273a;
    }
}
