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
final class zzoy extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ Function2 zzc;
    final /* synthetic */ zzpb zzd;
    final /* synthetic */ Context zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzoy(Function2 function2, zzpb zzpbVar, Context context, d dVar) {
        super(2, dVar);
        this.zzc = function2;
        this.zzd = zzpbVar;
        this.zze = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        zzoy zzoyVar = new zzoy(this.zzc, this.zzd, this.zze, dVar);
        zzoyVar.zzb = obj;
        return zzoyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzoy) create((Map) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.zza;
        if (i2 == 0) {
            l.b(obj);
            map = (Map) this.zzb;
            Function2 function2 = this.zzc;
            this.zzb = map;
            this.zza = 1;
            obj = function2.invoke(map, this);
            if (obj != coroutineSingletons) {
            }
        }
        Object obj2 = this.zzb;
        if (i2 != 1) {
            l.b(obj);
            return obj2;
        }
        map = (Map) obj2;
        l.b(obj);
        zzpb zzpbVar = this.zzd;
        Context context = this.zze;
        this.zzb = obj;
        this.zza = 2;
        return zzpbVar.zzz(context, map, this) != coroutineSingletons ? obj : coroutineSingletons;
    }
}
