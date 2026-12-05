package com.google.android.gms.internal.mlkit_genai_prompt;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
final class zzqf extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ d0 zzb;
    final /* synthetic */ Function2 zzc;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzqf(d0 d0Var, Function2 function2, d dVar) {
        super(2, dVar);
        this.zzb = d0Var;
        this.zzc = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        zzqf zzqfVar = new zzqf(this.zzb, this.zzc, dVar);
        zzqfVar.zze = obj;
        return zzqfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzqf) create((n) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.zza;
        l.b(obj);
        if (i2 == 0) {
            n nVar = (n) this.zze;
            final u1 u1VarW = kotlinx.coroutines.n.w(this.zzb, null, null, new zzqe(this.zzc, new zzqd(nVar), nVar, null), 3);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzqc
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    u1VarW.e(null);
                    return Unit.f87273a;
                }
            };
            this.zza = 1;
            if (kotlinx.coroutines.channels.l.b(nVar, function0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }
}
