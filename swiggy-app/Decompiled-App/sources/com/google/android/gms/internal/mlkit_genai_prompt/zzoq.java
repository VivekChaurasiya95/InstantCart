package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collection;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzoq extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzpb zzc;
    final /* synthetic */ Context zzd;
    final /* synthetic */ zzpd zze;
    final /* synthetic */ Function1 zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzoq(String str, zzpb zzpbVar, Context context, zzpd zzpdVar, Function1 function1, d dVar) {
        super(2, dVar);
        this.zzb = str;
        this.zzc = zzpbVar;
        this.zzd = context;
        this.zze = zzpdVar;
        this.zzf = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        zzoq zzoqVar = new zzoq(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, dVar);
        zzoqVar.zza = obj;
        return zzoqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzoq) create((Map) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Map map = (Map) this.zza;
        String str = this.zzb;
        zzpd zzpdVar = (zzpd) map.get(str);
        if (zzpdVar != null) {
            LogInstrumentation.i("CacheFileManager", "Overwriting cache with name '" + str + "'.");
            zzpb.zzr(this.zzc, this.zzd, zzpdVar);
        }
        zzpd zzpdVar2 = this.zze;
        map.put(str, zzpdVar2);
        Function1 function1 = this.zzf;
        if (function1 != null) {
            for (zzpd zzpdVar3 : (Collection) function1.invoke(map)) {
                if (Intrinsics.e(zzpdVar3.zza(), zzpdVar2.zza())) {
                    LogInstrumentation.w("CacheFileManager", "Eviction policy attempts to delete cache being written: ".concat(String.valueOf(zzpdVar3.zza())));
                } else {
                    zzpd zzpdVar4 = (zzpd) map.remove(zzpdVar3.zza());
                    if (zzpdVar4 != null) {
                        zzpb.zzr(this.zzc, this.zzd, zzpdVar4);
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
