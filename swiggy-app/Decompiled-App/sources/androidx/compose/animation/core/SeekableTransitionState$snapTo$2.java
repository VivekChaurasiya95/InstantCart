package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.SeekableTransitionState$snapTo$2", f = "Transition.kt", l = {465}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SeekableTransitionState$snapTo$2 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2437a;
    public final /* synthetic */ u0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f2439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekableTransitionState$snapTo$2(u0 u0Var, q1 q1Var, Object obj, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.b = u0Var;
        this.f2438c = obj;
        this.f2439d = q1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        Object obj = this.f2438c;
        return new SeekableTransitionState$snapTo$2(this.b, this.f2439d, obj, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((SeekableTransitionState$snapTo$2) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f2;
        u0 u0Var = this.b;
        androidx.compose.runtime.h1 h1Var = u0Var.f2674c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f2437a;
        q1 q1Var = this.f2439d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            u0Var.C();
            u0Var.n = Long.MIN_VALUE;
            u0Var.G(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Object value = ((w2) u0Var.f2675d).getValue();
            Object obj2 = this.f2438c;
            if (Intrinsics.e(obj2, value)) {
                f2 = -4.0f;
            } else {
                f2 = Intrinsics.e(obj2, ((w2) h1Var).getValue()) ? -5.0f : -3.0f;
            }
            q1Var.p(obj2);
            q1Var.n(0L);
            ((w2) h1Var).setValue(obj2);
            u0Var.G(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            u0Var.n(obj2);
            q1Var.j(f2);
            if (f2 == -3.0f) {
                this.f2437a = 1;
                if (u0.z(u0Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        q1Var.i();
        return Unit.f87273a;
    }
}
