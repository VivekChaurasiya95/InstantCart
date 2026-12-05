package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
final class zzom extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzpb zzb;
    final /* synthetic */ Context zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzom(zzpb zzpbVar, Context context, d dVar) {
        super(2, dVar);
        this.zzb = zzpbVar;
        this.zzc = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzom(this.zzb, this.zzc, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzom) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.zza;
        l.b(obj);
        if (i2 == 0) {
            zzpb zzpbVar = this.zzb;
            Context context = this.zzc;
            this.zza = 1;
            if (zzpbVar.zzv(context, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }
}
