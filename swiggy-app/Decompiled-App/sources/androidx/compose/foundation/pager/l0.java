package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.h1;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.w2;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements androidx.compose.foundation.gestures.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.snapping.f f4398a;
    public final f0 b;

    public l0(androidx.compose.foundation.gestures.snapping.f fVar, f0 f0Var) {
        this.f4398a = fVar;
        this.b = f0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.c0
    public final Object a(h1 h1Var, float f2, kotlin.coroutines.d dVar) throws Throwable {
        PagerWrapperFlingBehavior$performFling$1 pagerWrapperFlingBehavior$performFling$1;
        if (dVar instanceof PagerWrapperFlingBehavior$performFling$1) {
            pagerWrapperFlingBehavior$performFling$1 = (PagerWrapperFlingBehavior$performFling$1) dVar;
            int i2 = pagerWrapperFlingBehavior$performFling$1.f4348c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pagerWrapperFlingBehavior$performFling$1.f4348c = i2 - Integer.MIN_VALUE;
            } else {
                pagerWrapperFlingBehavior$performFling$1 = new PagerWrapperFlingBehavior$performFling$1(this, (ContinuationImpl) dVar);
            }
        } else {
            pagerWrapperFlingBehavior$performFling$1 = new PagerWrapperFlingBehavior$performFling$1(this, (ContinuationImpl) dVar);
        }
        Object objD = pagerWrapperFlingBehavior$performFling$1.f4347a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = pagerWrapperFlingBehavior$performFling$1.f4348c;
        if (i3 == 0) {
            kotlin.l.b(objD);
            o1 o1Var = new o1(10, this, h1Var);
            pagerWrapperFlingBehavior$performFling$1.f4348c = 1;
            objD = this.f4398a.d(h1Var, f2, o1Var, pagerWrapperFlingBehavior$performFling$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objD);
        }
        float fFloatValue = ((Number) objD).floatValue();
        f0 f0Var = this.b;
        if (f0Var.k() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && Math.abs(f0Var.k()) < 0.001d) {
            int iD = f0Var.f4370d.d();
            if (f0Var.f4377k.a()) {
                kotlinx.coroutines.n.w(((z) ((w2) f0Var.f4379m).getValue()).s, null, null, new PagerState$requestScrollToPage$1(f0Var, null), 3);
            }
            f0Var.v(iD, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false);
        } else {
            new Float(f0Var.k());
        }
        return new Float(fFloatValue);
    }
}
