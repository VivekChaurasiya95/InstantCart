package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.TransitionKt$rememberTransition$2$1", f = "Transition.kt", l = {2194}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class TransitionKt$rememberTransition$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f2455a;
    public v1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f2457d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionKt$rememberTransition$2$1(v1 v1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f2457d = v1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TransitionKt$rememberTransition$2$1(this.f2457d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TransitionKt$rememberTransition$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        v1 v1Var;
        kotlinx.coroutines.sync.c cVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f2456c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            v1 v1Var2 = this.f2457d;
            u0 u0Var = (u0) v1Var2;
            androidx.compose.runtime.snapshots.v vVar = u0Var.f2680i;
            if (vVar != null) {
                vVar.d(u0Var.f2679h, u0Var, u1.f2685a);
            }
            kotlinx.coroutines.sync.c cVar2 = u0Var.f2683l;
            this.f2455a = cVar2;
            this.b = v1Var2;
            this.f2456c = 1;
            if (cVar2.a(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            v1Var = v1Var2;
            cVar = cVar2;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v1Var = this.b;
            cVar = this.f2455a;
            kotlin.l.b(obj);
        }
        try {
            ((u0) v1Var).f2676e = ((w2) ((u0) v1Var).f2674c).getValue();
            kotlinx.coroutines.m mVar = ((u0) v1Var).f2682k;
            if (mVar != null) {
                kotlin.k kVar = Result.b;
                mVar.resumeWith(((w2) ((u0) v1Var).f2674c).getValue());
            }
            ((u0) v1Var).f2682k = null;
            return Unit.f87273a;
        } finally {
            cVar.e(null);
        }
    }
}
