package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzow extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzpd zzc;
    final /* synthetic */ zzpb zzd;
    final /* synthetic */ Context zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzow(String str, zzpd zzpdVar, zzpb zzpbVar, Context context, d dVar) {
        super(2, dVar);
        this.zzb = str;
        this.zzc = zzpdVar;
        this.zzd = zzpbVar;
        this.zze = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        zzow zzowVar = new zzow(this.zzb, this.zzc, this.zzd, this.zze, dVar);
        zzowVar.zza = obj;
        return zzowVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzow) create((Map) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Map map = (Map) this.zza;
        String str = this.zzb;
        zzpd zzpdVar = (zzpd) map.get(str);
        if (zzpdVar != null) {
            LogInstrumentation.i("CacheFileManager", "Overwriting cache with name '" + str + "'.");
            if (!Intrinsics.e(zzpdVar.zzb(), this.zzc.zzb())) {
                zzpb.zzr(this.zzd, this.zze, zzpdVar);
            }
        }
        map.put(str, this.zzc);
        return Unit.f87273a;
    }
}
