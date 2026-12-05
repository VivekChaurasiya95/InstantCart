package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.w2;
import androidx.compose.ui.layout.c2;
import androidx.compose.ui.layout.d2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3971a;
    public Object b;

    public e1() {
        androidx.compose.animation.core.x1 x1Var = androidx.compose.animation.core.c.f2488i;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.b = new androidx.compose.animation.core.j(x1Var, fValueOf, (androidx.compose.animation.core.o) x1Var.f2695a.invoke(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // androidx.compose.ui.layout.d2
    public void a(c2 c2Var) {
        androidx.collection.h0 h0Var = (androidx.collection.h0) this.b;
        h0Var.a();
        androidx.collection.m0 m0Var = c2Var.f7619a;
        Object[] objArr = m0Var.b;
        long[] jArr = m0Var.f2166c;
        int i2 = m0Var.f2168e;
        while (i2 != Integer.MAX_VALUE) {
            int i3 = (int) ((jArr[i2] >> 31) & 2147483647L);
            Object obj = objArr[i2];
            Object objB = ((n0) this.f3971a).b(obj);
            int iD = h0Var.d(objB);
            int i4 = iD >= 0 ? h0Var.f2141c[iD] : 0;
            if (i4 == 7) {
                c2Var.remove(obj);
            } else {
                h0Var.h(i4 + 1, objB);
            }
            i2 = i3;
        }
    }

    @Override // androidx.compose.ui.layout.d2
    public boolean b(Object obj, Object obj2) {
        n0 n0Var = (n0) this.f3971a;
        return Intrinsics.e(n0Var.b(obj), n0Var.b(obj2));
    }

    public boolean c() {
        return !(((Number) ((w2) ((androidx.compose.animation.core.j) this.b).b).getValue()).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public void d() {
        kotlinx.coroutines.u1 u1Var = (kotlinx.coroutines.u1) this.f3971a;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.b = new androidx.compose.animation.core.j(androidx.compose.animation.core.c.f2488i, Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, 60);
    }

    public void e(float f2, androidx.compose.ui.unit.d dVar, kotlinx.coroutines.d0 d0Var) {
        if (f2 <= dVar.v0(1.0f)) {
            return;
        }
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            float fFloatValue = ((Number) ((w2) ((androidx.compose.animation.core.j) this.b).b).getValue()).floatValue();
            kotlinx.coroutines.u1 u1Var = (kotlinx.coroutines.u1) this.f3971a;
            if (u1Var != null) {
                u1Var.e(null);
            }
            androidx.compose.animation.core.j jVar = (androidx.compose.animation.core.j) this.b;
            if (jVar.f2575f) {
                this.b = com.facebook.appevents.f.h(jVar, fFloatValue - f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 30);
            } else {
                this.b = new androidx.compose.animation.core.j(androidx.compose.animation.core.c.f2488i, Float.valueOf(-f2), null, 60);
            }
            this.f3971a = kotlinx.coroutines.n.w(d0Var, null, null, new LazyLayoutScrollDeltaBetweenPasses$updateScrollDeltaForApproach$2$1(this, null), 3);
        } finally {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
        }
    }
}
