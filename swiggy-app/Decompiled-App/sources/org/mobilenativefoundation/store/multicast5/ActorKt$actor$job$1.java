package org.mobilenativefoundation.store.multicast5;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.multicast5.ActorKt$actor$job$1", f = "Actor.kt", l = {GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
final class ActorKt$actor$job$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90429a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f90430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.b f90431d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActorKt$actor$job$1(kotlin.jvm.functions.c cVar, kotlinx.coroutines.channels.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f90430c = cVar;
        this.f90431d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ActorKt$actor$job$1 actorKt$actor$job$1 = new ActorKt$actor$job$1(this.f90430c, this.f90431d, dVar);
        actorKt$actor$job$1.b = obj;
        return actorKt$actor$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ActorKt$actor$job$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        d0 d0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90429a;
        kotlinx.coroutines.channels.b bVar = this.f90431d;
        if (i2 != 0) {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d0Var = (d0) this.b;
            try {
                kotlin.l.b(obj);
                if (kotlinx.coroutines.n.u(d0Var)) {
                    bVar.e(null);
                }
                return Unit.f87273a;
            } catch (Throwable th2) {
                th = th2;
                if (kotlinx.coroutines.n.u(d0Var)) {
                    bVar.e(null);
                }
                throw th;
            }
        }
        kotlin.l.b(obj);
        d0 d0Var2 = (d0) this.b;
        try {
            kotlin.jvm.functions.c cVar = this.f90430c;
            this.b = d0Var2;
            this.f90429a = 1;
            if (((StoreRealActor$1) cVar).invoke(d0Var2, bVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            d0Var = d0Var2;
            if (kotlinx.coroutines.n.u(d0Var)) {
                bVar.e(null);
            }
            return Unit.f87273a;
        } catch (Throwable th3) {
            th = th3;
            d0Var = d0Var2;
            if (kotlinx.coroutines.n.u(d0Var)) {
                bVar.e(null);
            }
            throw th;
        }
    }
}
