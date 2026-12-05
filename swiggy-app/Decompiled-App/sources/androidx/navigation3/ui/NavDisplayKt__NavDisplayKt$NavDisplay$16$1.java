package androidx.navigation3.ui;

import androidx.collection.g0;
import androidx.compose.animation.core.g1;
import androidx.compose.animation.core.q1;
import androidx.compose.animation.n;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.navigation3.ui.NavDisplayKt__NavDisplayKt$NavDisplay$16$1", f = "NavDisplay.kt", l = {879}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class NavDisplayKt__NavDisplayKt$NavDisplay$16$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11163a;
    public final /* synthetic */ q1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f11164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f11165d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1 q1Var, s sVar, g0 g0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = q1Var;
        this.f11164c = sVar;
        this.f11165d = g0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(this.b, this.f11164c, this.f11165d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NavDisplayKt__NavDisplayKt$NavDisplay$16$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f11163a;
        if (i2 == 0) {
            l.b(obj);
            q1 q1Var = this.b;
            f0 f0VarY = t.y(new g1(q1Var, 2));
            n nVar = new n(q1Var, this.f11164c, this.f11165d);
            this.f11163a = 1;
            Object objCollect = f0VarY.collect(new j(nVar, 0), this);
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
