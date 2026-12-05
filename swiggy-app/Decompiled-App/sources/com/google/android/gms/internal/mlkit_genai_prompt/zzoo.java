package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes4.dex */
final class zzoo extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ Map zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzoo(Map map, d dVar) {
        super(2, dVar);
        this.zzb = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        zzoo zzooVar = new zzoo(this.zzb, dVar);
        zzooVar.zza = obj;
        return zzooVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzoo) create((Map) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Map map = (Map) this.zza;
        map.clear();
        map.putAll(this.zzb);
        return Unit.f87273a;
    }
}
