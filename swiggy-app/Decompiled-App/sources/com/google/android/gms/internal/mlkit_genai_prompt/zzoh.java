package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes4.dex */
final class zzoh extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzpb zzb;
    final /* synthetic */ Context zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzoh(zzpb zzpbVar, Context context, d dVar) {
        super(2, dVar);
        this.zzb = zzpbVar;
        this.zzc = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        zzoh zzohVar = new zzoh(this.zzb, this.zzc, dVar);
        zzohVar.zza = obj;
        return zzohVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzoh) create((Map) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Iterator it = ((Map) this.zza).entrySet().iterator();
        while (it.hasNext()) {
            zzpb.zzr(this.zzb, this.zzc, (zzpd) ((Map.Entry) it.next()).getValue());
            it.remove();
        }
        return Unit.f87273a;
    }
}
