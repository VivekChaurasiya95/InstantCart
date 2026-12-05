package androidx.compose.foundation.gestures;

import android.view.ViewTreeObserver;
import androidx.compose.foundation.MutatePriority;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f1 f3374a;
    public androidx.compose.foundation.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f3375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Orientation f3376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.input.nestedscroll.b f3378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e1 f3379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c1 f3380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3382j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public v0 f3383k = a1.b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i1 f3384l = new i1(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g1 f3385m = new g1(this, 1);

    public j1(f1 f1Var, androidx.compose.foundation.e eVar, c0 c0Var, Orientation orientation, boolean z, androidx.compose.ui.input.nestedscroll.b bVar, e1 e1Var, c1 c1Var) {
        this.f3374a = f1Var;
        this.b = eVar;
        this.f3375c = c0Var;
        this.f3376d = orientation;
        this.f3377e = z;
        this.f3378f = bVar;
        this.f3379g = e1Var;
        this.f3380h = c1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j2, ContinuationImpl continuationImpl) throws Throwable {
        ScrollingLogic$doFlingAnimation$1 scrollingLogic$doFlingAnimation$1;
        j1 j1Var;
        Throwable th;
        Ref$LongRef ref$LongRef;
        if (continuationImpl instanceof ScrollingLogic$doFlingAnimation$1) {
            scrollingLogic$doFlingAnimation$1 = (ScrollingLogic$doFlingAnimation$1) continuationImpl;
            int i2 = scrollingLogic$doFlingAnimation$1.f3237d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                scrollingLogic$doFlingAnimation$1.f3237d = i2 - Integer.MIN_VALUE;
            } else {
                scrollingLogic$doFlingAnimation$1 = new ScrollingLogic$doFlingAnimation$1(this, continuationImpl);
            }
        } else {
            scrollingLogic$doFlingAnimation$1 = new ScrollingLogic$doFlingAnimation$1(this, continuationImpl);
        }
        Object obj = scrollingLogic$doFlingAnimation$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = scrollingLogic$doFlingAnimation$1.f3237d;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$LongRef = scrollingLogic$doFlingAnimation$1.f3235a;
            try {
                kotlin.l.b(obj);
                j1Var = this;
                j1Var.f3381i = false;
                return androidx.compose.ui.unit.q.a(ref$LongRef.f87428a);
            } catch (Throwable th2) {
                th = th2;
                j1Var = this;
                j1Var.f3381i = false;
                throw th;
            }
        }
        kotlin.l.b(obj);
        Ref$LongRef ref$LongRef2 = new Ref$LongRef();
        ref$LongRef2.f87428a = j2;
        this.f3381i = true;
        try {
            MutatePriority mutatePriority = MutatePriority.Default;
            j1Var = this;
            try {
                ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(j1Var, ref$LongRef2, j2, null);
                scrollingLogic$doFlingAnimation$1.f3235a = ref$LongRef2;
                scrollingLogic$doFlingAnimation$1.f3237d = 1;
                if (j1Var.f(mutatePriority, scrollingLogic$doFlingAnimation$2, scrollingLogic$doFlingAnimation$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ref$LongRef = ref$LongRef2;
                j1Var.f3381i = false;
                return androidx.compose.ui.unit.q.a(ref$LongRef.f87428a);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                j1Var.f3381i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            j1Var = this;
        }
    }

    public final Object b(long j2, boolean z, SuspendLambda suspendLambda) {
        if (z) {
            c0 c0Var = this.f3375c;
            androidx.activity.n0 n0Var = a1.f3339a;
            if (c0Var instanceof j) {
                return Unit.f87273a;
            }
        }
        long jB = androidx.compose.ui.unit.q.b(this.f3376d == Orientation.Horizontal ? 1 : 2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2);
        ScrollingLogic$onScrollStopped$performFling$1 scrollingLogic$onScrollStopped$performFling$1 = new ScrollingLogic$onScrollStopped$performFling$1(this, null);
        androidx.compose.foundation.e eVar = this.b;
        if (eVar == null || !(this.f3374a.d() || this.f3374a.b())) {
            Object objInvoke = scrollingLogic$onScrollStopped$performFling$1.invoke(androidx.compose.ui.unit.q.a(jB), suspendLambda);
            return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : Unit.f87273a;
        }
        Object objB = eVar.b(jB, scrollingLogic$onScrollStopped$performFling$1, suspendLambda);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
    }

    public final long c(v0 v0Var, long j2, int i2) {
        androidx.compose.ui.input.nestedscroll.e eVar = this.f3378f.f7489a;
        androidx.compose.ui.input.nestedscroll.e eVarB1 = eVar != null ? eVar.b1() : null;
        long jC = eVarB1 != null ? eVarB1.C(i2, j2) : 0L;
        long jF = androidx.compose.ui.geometry.b.f(j2, jC);
        long jE = e(h(v0Var.a(g(e(this.f3376d == Orientation.Horizontal ? androidx.compose.ui.geometry.b.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jF, 1) : androidx.compose.ui.geometry.b.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jF, 2))))));
        e1 e1Var = this.f3379g;
        if (e1Var.n) {
            ViewTreeObserver viewTreeObserver = ((androidx.compose.ui.platform.u) androidx.compose.ui.node.k.k(e1Var)).getViewTreeObserver();
            try {
                if (androidx.compose.ui.platform.u.z2 == null) {
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    androidx.compose.ui.platform.u.z2 = declaredMethod;
                }
                Method method = androidx.compose.ui.platform.u.z2;
                if (method != null) {
                    method.invoke(viewTreeObserver, null);
                }
            } catch (Exception unused) {
            }
        }
        long jF2 = androidx.compose.ui.geometry.b.f(jF, jE);
        androidx.compose.ui.input.nestedscroll.e eVar2 = this.f3378f.f7489a;
        androidx.compose.ui.input.nestedscroll.e eVarB2 = eVar2 != null ? eVar2.b1() : null;
        return androidx.compose.ui.geometry.b.g(androidx.compose.ui.geometry.b.g(jC, jE), eVarB2 != null ? eVarB2.R(i2, jE, jF2) : 0L);
    }

    public final float d(float f2) {
        return this.f3377e ? f2 * (-1.0f) : f2;
    }

    public final long e(long j2) {
        return this.f3377e ? androidx.compose.ui.geometry.b.h(j2, -1.0f) : j2;
    }

    public final Object f(MutatePriority mutatePriority, Function2 function2, ContinuationImpl continuationImpl) {
        Object objC = this.f3374a.c(mutatePriority, new ScrollingLogic$scroll$2(this, null, function2), continuationImpl);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    public final float g(long j2) {
        return Float.intBitsToFloat((int) (this.f3376d == Orientation.Horizontal ? j2 >> 32 : j2 & 4294967295L));
    }

    public final long h(float f2) {
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0L;
        }
        if (this.f3376d == Orientation.Horizontal) {
            return (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) << 32);
    }

    public final float i(long j2) {
        int i2 = (int) (4294967295L & j2);
        int i3 = (int) (j2 >> 32);
        double dAtan2 = (float) Math.atan2(Math.abs(Float.intBitsToFloat(i2)), Math.abs(Float.intBitsToFloat(i3)));
        Orientation orientation = this.f3376d;
        if (dAtan2 >= 0.7853981633974483d) {
            return orientation == Orientation.Vertical ? Float.intBitsToFloat(i2) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return orientation == Orientation.Horizontal ? Float.intBitsToFloat(i3) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }
}
