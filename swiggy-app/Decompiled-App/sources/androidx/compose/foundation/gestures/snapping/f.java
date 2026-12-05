package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.u;
import androidx.compose.foundation.gestures.a1;
import androidx.compose.foundation.gestures.c0;
import androidx.compose.foundation.gestures.h1;
import androidx.compose.foundation.gestures.l1;
import androidx.compose.foundation.gestures.v0;
import androidx.compose.foundation.gestures.x0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f3458a;
    public final u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.i f3459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0 f3460d = a1.f3340c;

    public f(i iVar, u uVar, androidx.compose.animation.core.i iVar2) {
        this.f3458a = iVar;
        this.b = uVar;
        this.f3459c = iVar2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object b(f fVar, v0 v0Var, float f2, float f3, e eVar, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$tryApproach$1 snapFlingBehavior$tryApproach$1;
        if (continuationImpl instanceof SnapFlingBehavior$tryApproach$1) {
            snapFlingBehavior$tryApproach$1 = (SnapFlingBehavior$tryApproach$1) continuationImpl;
            int i2 = snapFlingBehavior$tryApproach$1.f3442c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$tryApproach$1.f3442c = i2 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$tryApproach$1 = new SnapFlingBehavior$tryApproach$1(fVar, continuationImpl);
            }
        } else {
            snapFlingBehavior$tryApproach$1 = new SnapFlingBehavior$tryApproach$1(fVar, continuationImpl);
        }
        SnapFlingBehavior$tryApproach$1 snapFlingBehavior$tryApproach$2 = snapFlingBehavior$tryApproach$1;
        Object objP = snapFlingBehavior$tryApproach$2.f3441a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = snapFlingBehavior$tryApproach$2.f3442c;
        if (i3 == 0) {
            l.b(objP);
            if (Math.abs(f2) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Math.abs(f3) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return com.facebook.appevents.f.a(f2, f3, 28);
            }
            snapFlingBehavior$tryApproach$2.f3442c = 1;
            u uVar = fVar.b;
            objP = (Math.abs(androidx.compose.animation.core.c.b(uVar, f3)) >= Math.abs(f2) ? new com.google.android.gms.auth.api.signin.internal.h(uVar, 12) : new f.b(fVar.f3459c)).p(v0Var, new Float(f2), new Float(f3), eVar, snapFlingBehavior$tryApproach$2);
            if (objP == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objP);
        }
        return ((a) objP).b;
    }

    @Override // androidx.compose.foundation.gestures.c0
    public Object a(h1 h1Var, float f2, kotlin.coroutines.d dVar) {
        return d(h1Var, f2, l1.f3396a, (ContinuationImpl) dVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(v0 v0Var, float f2, Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        SnapFlingBehavior$fling$1 snapFlingBehavior$fling$1;
        Function1 function2;
        if (continuationImpl instanceof SnapFlingBehavior$fling$1) {
            snapFlingBehavior$fling$1 = (SnapFlingBehavior$fling$1) continuationImpl;
            int i2 = snapFlingBehavior$fling$1.f3433d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$fling$1.f3433d = i2 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$fling$1 = new SnapFlingBehavior$fling$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$fling$1 = new SnapFlingBehavior$fling$1(this, continuationImpl);
        }
        Object objD = snapFlingBehavior$fling$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = snapFlingBehavior$fling$1.f3433d;
        if (i3 == 0) {
            l.b(objD);
            SnapFlingBehavior$fling$result$1 snapFlingBehavior$fling$result$1 = new SnapFlingBehavior$fling$result$1(this, f2, function1, v0Var, null);
            snapFlingBehavior$fling$1.f3431a = function1;
            snapFlingBehavior$fling$1.f3433d = 1;
            objD = n.D(this.f3460d, snapFlingBehavior$fling$result$1, snapFlingBehavior$fling$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            function2 = function1;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function2 = snapFlingBehavior$fling$1.f3431a;
            l.b(objD);
        }
        a aVar = (a) objD;
        function2.invoke(new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(v0 v0Var, float f2, Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        SnapFlingBehavior$performFling$1 snapFlingBehavior$performFling$1;
        if (continuationImpl instanceof SnapFlingBehavior$performFling$1) {
            snapFlingBehavior$performFling$1 = (SnapFlingBehavior$performFling$1) continuationImpl;
            int i2 = snapFlingBehavior$performFling$1.f3440c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$performFling$1.f3440c = i2 - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$performFling$1 = new SnapFlingBehavior$performFling$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$performFling$1 = new SnapFlingBehavior$performFling$1(this, continuationImpl);
        }
        Object objC = snapFlingBehavior$performFling$1.f3439a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = snapFlingBehavior$performFling$1.f3440c;
        if (i3 == 0) {
            l.b(objC);
            snapFlingBehavior$performFling$1.f3440c = 1;
            objC = c(v0Var, f2, function1, snapFlingBehavior$performFling$1);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objC);
        }
        a aVar = (a) objC;
        float fFloatValue = aVar.f3452a.floatValue();
        androidx.compose.animation.core.j jVar = aVar.b;
        float fFloatValue2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (fFloatValue != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fFloatValue2 = ((Number) jVar.b()).floatValue();
        }
        return new Float(fFloatValue2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Intrinsics.e(fVar.f3459c, this.f3459c) && Intrinsics.e(fVar.b, this.b) && Intrinsics.e(fVar.f3458a, this.f3458a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3458a.hashCode() + ((this.b.hashCode() + (this.f3459c.hashCode() * 31)) * 31);
    }
}
