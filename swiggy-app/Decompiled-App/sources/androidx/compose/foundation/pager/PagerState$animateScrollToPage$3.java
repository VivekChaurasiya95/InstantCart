package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.v0;
import androidx.compose.runtime.s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3", f = "PagerState.kt", l = {672}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/v0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v0;)V"}, k = 3, mv = {2, 1, 0})
final class PagerState$animateScrollToPage$3 extends SuspendLambda implements Function2<v0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4334a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f4335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f4337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.i f4338f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerState$animateScrollToPage$3(f0 f0Var, int i2, float f2, androidx.compose.animation.core.i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f4335c = f0Var;
        this.f4336d = i2;
        this.f4337e = f2;
        this.f4338f = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PagerState$animateScrollToPage$3 pagerState$animateScrollToPage$3 = new PagerState$animateScrollToPage$3(this.f4335c, this.f4336d, this.f4337e, this.f4338f, dVar);
        pagerState$animateScrollToPage$3.b = obj;
        return pagerState$animateScrollToPage$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PagerState$animateScrollToPage$3) create((v0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f4334a;
        if (i3 == 0) {
            kotlin.l.b(obj);
            f0 f0Var = this.f4335c;
            final androidx.compose.foundation.lazy.a0 a0Var = new androidx.compose.foundation.lazy.a0((v0) this.b, f0Var, 2);
            this.f4334a = 1;
            j0 j0Var = k0.f4397a;
            int i4 = this.f4336d;
            ((s2) f0Var.q).j(f0Var.j(new Integer(i4).intValue()));
            boolean z = i4 > f0Var.f4371e;
            int iE = (a0Var.e() - f0Var.f4371e) + 1;
            if (((z && i4 > a0Var.e()) || (!z && i4 < f0Var.f4371e)) && Math.abs(i4 - f0Var.f4371e) >= 3) {
                if (z) {
                    i2 = i4 - iE;
                    int i5 = f0Var.f4371e;
                    if (i2 < i5) {
                        i2 = i5;
                    }
                } else {
                    int i6 = iE + i4;
                    i2 = f0Var.f4371e;
                    if (i6 <= i2) {
                        i2 = i6;
                    }
                }
                a0Var.f(i2, 0);
            }
            float fB = a0Var.b(i4) + this.f4337e;
            final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            Object objD = androidx.compose.animation.core.r.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fB, this.f4338f, new Function2() { // from class: androidx.compose.foundation.pager.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    float fFloatValue = ((Float) obj3).floatValue();
                    ((Float) obj4).getClass();
                    Ref$FloatRef ref$FloatRef2 = ref$FloatRef;
                    ref$FloatRef2.f87426a += a0Var.b.a(fFloatValue - ref$FloatRef2.f87426a);
                    return Unit.f87273a;
                }
            }, this, 4);
            if (objD != obj2) {
                objD = Unit.f87273a;
            }
            if (objD == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
