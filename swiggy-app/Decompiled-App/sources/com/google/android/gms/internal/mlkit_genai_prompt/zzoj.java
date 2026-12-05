package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes4.dex */
final class zzoj extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzpb zzc;
    final /* synthetic */ Context zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzoj(String str, zzpb zzpbVar, Context context, d dVar) {
        super(2, dVar);
        this.zzb = str;
        this.zzc = zzpbVar;
        this.zzd = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        zzoj zzojVar = new zzoj(this.zzb, this.zzc, this.zzd, dVar);
        zzojVar.zza = obj;
        return zzojVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzoj) create((Map) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        zzpd zzpdVar = (zzpd) ((Map) this.zza).remove(this.zzb);
        return zzpdVar != null ? Boolean.valueOf(zzpb.zzr(this.zzc, this.zzd, zzpdVar)) : Boolean.FALSE;
    }
}
