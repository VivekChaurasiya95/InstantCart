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
final class zzok extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzpb zzb;
    final /* synthetic */ Context zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzok(zzpb zzpbVar, Context context, String str, d dVar) {
        super(2, dVar);
        this.zzb = zzpbVar;
        this.zzc = context;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzok(this.zzb, this.zzc, this.zzd, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzok) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.zza;
        l.b(obj);
        if (i2 != 0) {
            return obj;
        }
        zzpb zzpbVar = this.zzb;
        Context context = this.zzc;
        zzoj zzojVar = new zzoj(this.zzd, zzpbVar, context, null);
        this.zza = 1;
        Object objZzx = zzpbVar.zzx(context, zzojVar, this);
        return objZzx == coroutineSingletons ? coroutineSingletons : objZzx;
    }
}
