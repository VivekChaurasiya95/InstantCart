package androidx.compose.material;

import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f5856a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.i f5857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f5858d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5861g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.runtime.q2 f5865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5866l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f5867m;
    public final n n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o1 f5859e = new o1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f5860f = new p(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.a0 f5862h = androidx.compose.runtime.t.h(new m(this, 0));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.a0 f5863i = androidx.compose.runtime.t.h(new m(this, 1));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.runtime.q2 f5864j = androidx.compose.runtime.j.o(Float.NaN);

    public q(Enum r1, Function1 function1, Function0 function0, androidx.compose.animation.core.i iVar, Function1 function2) {
        this.f5856a = function1;
        this.b = function0;
        this.f5857c = iVar;
        this.f5858d = function2;
        this.f5861g = androidx.compose.runtime.t.p(r1);
        androidx.compose.runtime.t.g(androidx.compose.runtime.w0.f6823f, new m(this, 2));
        this.f5865k = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f5866l = androidx.compose.runtime.t.p(null);
        this.f5867m = androidx.compose.runtime.t.p(new p1(kotlin.collections.p0.c()));
        this.n = new n(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(MutatePriority mutatePriority, kotlin.jvm.functions.c cVar, ContinuationImpl continuationImpl) {
        AnchoredDraggableState$anchoredDrag$1 anchoredDraggableState$anchoredDrag$1;
        if (continuationImpl instanceof AnchoredDraggableState$anchoredDrag$1) {
            anchoredDraggableState$anchoredDrag$1 = (AnchoredDraggableState$anchoredDrag$1) continuationImpl;
            int i2 = anchoredDraggableState$anchoredDrag$1.f5357c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$1.f5357c = i2 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuationImpl);
            }
        } else {
            anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuationImpl);
        }
        Object obj = anchoredDraggableState$anchoredDrag$1.f5356a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = anchoredDraggableState$anchoredDrag$1.f5357c;
        Function1 function1 = this.f5858d;
        androidx.compose.runtime.q2 q2Var = this.f5864j;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                o1 o1Var = this.f5859e;
                AnchoredDraggableState$anchoredDrag$2 anchoredDraggableState$anchoredDrag$2 = new AnchoredDraggableState$anchoredDrag$2(this, null, cVar);
                anchoredDraggableState$anchoredDrag$1.f5357c = 1;
                o1Var.getClass();
                if (kotlinx.coroutines.n.k(new InternalMutatorMutex$mutate$2(mutatePriority, o1Var, anchoredDraggableState$anchoredDrag$2, null), anchoredDraggableState$anchoredDrag$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            Object objA = d().a(q2Var.i());
            if (objA != null && Math.abs(q2Var.i() - d().d(objA)) <= 0.5f && ((Boolean) function1.invoke(objA)).booleanValue()) {
                g(objA);
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            Object objA2 = d().a(q2Var.i());
            if (objA2 != null && Math.abs(q2Var.i() - d().d(objA2)) <= 0.5f && ((Boolean) function1.invoke(objA2)).booleanValue()) {
                g(objA2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Object obj, MutatePriority mutatePriority, kotlin.jvm.functions.d dVar, ContinuationImpl continuationImpl) {
        AnchoredDraggableState$anchoredDrag$3 anchoredDraggableState$anchoredDrag$3;
        if (continuationImpl instanceof AnchoredDraggableState$anchoredDrag$3) {
            anchoredDraggableState$anchoredDrag$3 = (AnchoredDraggableState$anchoredDrag$3) continuationImpl;
            int i2 = anchoredDraggableState$anchoredDrag$3.f5364c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$3.f5364c = i2 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuationImpl);
            }
        } else {
            anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuationImpl);
        }
        Object obj2 = anchoredDraggableState$anchoredDrag$3.f5363a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = anchoredDraggableState$anchoredDrag$3.f5364c;
        androidx.compose.runtime.h1 h1Var = this.f5866l;
        Function1 function1 = this.f5858d;
        androidx.compose.runtime.q2 q2Var = this.f5864j;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj2);
                if (d().f5809a.containsKey(obj)) {
                    o1 o1Var = this.f5859e;
                    AnchoredDraggableState$anchoredDrag$4 anchoredDraggableState$anchoredDrag$4 = new AnchoredDraggableState$anchoredDrag$4(this, obj, dVar, null);
                    anchoredDraggableState$anchoredDrag$3.f5364c = 1;
                    o1Var.getClass();
                    if (kotlinx.coroutines.n.k(new InternalMutatorMutex$mutate$2(mutatePriority, o1Var, anchoredDraggableState$anchoredDrag$4, null), anchoredDraggableState$anchoredDrag$3) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    g(obj);
                }
                return Unit.f87273a;
            }
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj2);
            h1Var = (androidx.compose.runtime.w2) h1Var;
            h1Var.setValue(null);
            Object objA = d().a(q2Var.i());
            if (objA != null && Math.abs(q2Var.i() - d().d(objA)) <= 0.5f && ((Boolean) function1.invoke(objA)).booleanValue()) {
                g(objA);
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            ((androidx.compose.runtime.w2) h1Var).setValue(null);
            Object objA2 = d().a(q2Var.i());
            if (objA2 != null && Math.abs(q2Var.i() - d().d(objA2)) <= 0.5f && ((Boolean) function1.invoke(objA2)).booleanValue()) {
                g(objA2);
            }
            throw th;
        }
    }

    public final Object c(float f2, float f3, Object obj) {
        p1 p1VarD = d();
        float fD = p1VarD.d(obj);
        float fFloatValue = ((Number) this.b.invoke()).floatValue();
        if (fD != f2 && !Float.isNaN(fD)) {
            Function1 function1 = this.f5856a;
            if (fD < f2) {
                if (f3 >= fFloatValue) {
                    Object objB = p1VarD.b(f2, true);
                    objB.getClass();
                    return objB;
                }
                Object objB2 = p1VarD.b(f2, true);
                objB2.getClass();
                if (f2 >= Math.abs(Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(p1VarD.d(objB2) - fD)))).floatValue()) + fD)) {
                    return objB2;
                }
            } else {
                if (f3 <= (-fFloatValue)) {
                    Object objB3 = p1VarD.b(f2, false);
                    objB3.getClass();
                    return objB3;
                }
                Object objB4 = p1VarD.b(f2, false);
                objB4.getClass();
                float fAbs = Math.abs(fD - Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(fD - p1VarD.d(objB4))))).floatValue()));
                if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f2 <= fAbs : Math.abs(f2) >= fAbs) {
                    return objB4;
                }
            }
        }
        return obj;
    }

    public final p1 d() {
        return (p1) ((androidx.compose.runtime.w2) this.f5867m).getValue();
    }

    public final float e(float f2) {
        androidx.compose.runtime.q2 q2Var = this.f5864j;
        float fI = (Float.isNaN(q2Var.i()) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : q2Var.i()) + f2;
        float fC = d().c();
        Float fF0 = CollectionsKt.f0(d().f5809a.values());
        return kotlin.ranges.r.c(fI, fC, fF0 != null ? fF0.floatValue() : Float.NaN);
    }

    public final float f() {
        androidx.compose.runtime.q2 q2Var = this.f5864j;
        if (!Float.isNaN(q2Var.i())) {
            return q2Var.i();
        }
        defpackage.e.f("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void g(Object obj) {
        ((androidx.compose.runtime.w2) this.f5861g).setValue(obj);
    }

    public final Object h(float f2, ContinuationImpl continuationImpl) {
        Object value = ((androidx.compose.runtime.w2) this.f5861g).getValue();
        Object objC = c(f(), f2, value);
        if (((Boolean) this.f5858d.invoke(objC)).booleanValue()) {
            Object objL = l.l(this, objC, f2, continuationImpl);
            return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f87273a;
        }
        Object objL2 = l.l(this, value, f2, continuationImpl);
        return objL2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objL2 : Unit.f87273a;
    }
}
