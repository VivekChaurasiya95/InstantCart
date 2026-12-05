package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f5425a;
    public final /* synthetic */ Orientation b;

    public a2(q qVar, Orientation orientation) {
        this.f5425a = qVar;
        this.b = orientation;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long C(int i2, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.b == Orientation.Horizontal ? j2 >> 32 : j2 & 4294967295L));
        float fI = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (fIntBitsToFloat >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || i2 != 1) {
            return 0L;
        }
        q qVar = this.f5425a;
        float fE = qVar.e(fIntBitsToFloat);
        androidx.compose.runtime.q2 q2Var = qVar.f5864j;
        if (!Float.isNaN(q2Var.i())) {
            fI = q2Var.i();
        }
        q2Var.j(fE);
        return a(fE - fI);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long R(int i2, long j2, long j3) {
        if (i2 != 1) {
            return 0L;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.b == Orientation.Horizontal ? j3 >> 32 : 4294967295L & j3));
        q qVar = this.f5425a;
        float fE = qVar.e(fIntBitsToFloat);
        androidx.compose.runtime.q2 q2Var = qVar.f5864j;
        float fI = Float.isNaN(q2Var.i()) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : q2Var.i();
        q2Var.j(fE);
        return a(fE - fI);
    }

    public final long a(float f2) {
        Orientation orientation = Orientation.Horizontal;
        Orientation orientation2 = this.b;
        float f3 = orientation2 == orientation ? f2 : 0.0f;
        if (orientation2 != Orientation.Vertical) {
            f2 = 0.0f;
        }
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (((long) Float.floatToRawIntBits(f3)) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object o(long j2, long j3, kotlin.coroutines.d dVar) {
        ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1;
        if (dVar instanceof ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) {
            modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 = (ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) dVar;
            int i2 = modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.f5389d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.f5389d = i2 - Integer.MIN_VALUE;
            } else {
                modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 = new ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1(this, (ContinuationImpl) dVar);
            }
        } else {
            modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 = new ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1(this, (ContinuationImpl) dVar);
        }
        Object obj = modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.f5389d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            float fC = this.b == Orientation.Horizontal ? androidx.compose.ui.unit.q.c(j3) : androidx.compose.ui.unit.q.d(j3);
            modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.f5387a = j3;
            modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.f5389d = 1;
            if (this.f5425a.h(fC, modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.f5387a;
            kotlin.l.b(obj);
        }
        return new androidx.compose.ui.unit.q(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object z0(long j2, kotlin.coroutines.d dVar) {
        ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1;
        if (dVar instanceof ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) {
            modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 = (ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) dVar;
            int i2 = modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.f5392d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.f5392d = i2 - Integer.MIN_VALUE;
            } else {
                modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 = new ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1(this, (ContinuationImpl) dVar);
            }
        } else {
            modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 = new ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1(this, (ContinuationImpl) dVar);
        }
        Object obj = modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.f5392d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            float fC = this.b == Orientation.Horizontal ? androidx.compose.ui.unit.q.c(j2) : androidx.compose.ui.unit.q.d(j2);
            q qVar = this.f5425a;
            float f2 = qVar.f();
            if (fC >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 <= qVar.d().c()) {
                j2 = 0;
            } else {
                modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.f5390a = j2;
                modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.f5392d = 1;
                if (qVar.h(fC, modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = modalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.f5390a;
            kotlin.l.b(obj);
        }
        return new androidx.compose.ui.unit.q(j2);
    }
}
