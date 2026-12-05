package androidx.compose.animation.core;

import androidx.compose.runtime.q2;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1 f2601a;
    public final androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t0 f2604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f1 f2605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q2 f2607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o f2610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u2 f2611l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2612m;
    public final x0 n;
    public final /* synthetic */ q1 o;

    public n1(q1 q1Var, Object obj, o oVar, x1 x1Var) {
        this.o = q1Var;
        this.f2601a = x1Var;
        androidx.compose.runtime.h1 h1VarP = androidx.compose.runtime.t.p(obj);
        this.b = h1VarP;
        Object objInvoke = null;
        androidx.compose.runtime.h1 h1VarP2 = androidx.compose.runtime.t.p(c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7));
        this.f2602c = h1VarP2;
        this.f2603d = androidx.compose.runtime.t.p(new f1((b0) ((w2) h1VarP2).getValue(), x1Var, obj, ((w2) h1VarP).getValue(), oVar));
        this.f2606g = androidx.compose.runtime.t.p(Boolean.TRUE);
        this.f2607h = androidx.compose.runtime.j.o(-1.0f);
        this.f2609j = androidx.compose.runtime.t.p(obj);
        this.f2610k = oVar;
        this.f2611l = androidx.compose.runtime.t.n(b().d());
        Float f2 = (Float) k2.b.get(x1Var);
        if (f2 != null) {
            float fFloatValue = f2.floatValue();
            o oVar2 = (o) x1Var.f2695a.invoke(obj);
            int iB = oVar2.b();
            for (int i2 = 0; i2 < iB; i2++) {
                oVar2.e(fFloatValue, i2);
            }
            objInvoke = this.f2601a.b.invoke(oVar2);
        }
        this.n = c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, objInvoke, 3);
    }

    public final f1 b() {
        return (f1) ((w2) this.f2603d).getValue();
    }

    public final void c(long j2) {
        if (this.f2607h.i() == -1.0f) {
            this.f2612m = true;
            if (Intrinsics.e(b().f2518c, b().f2519d)) {
                d(b().f2518c);
            } else {
                d(b().f(j2));
                this.f2610k = b().b(j2);
            }
        }
    }

    public final void d(Object obj) {
        ((w2) this.f2609j).setValue(obj);
    }

    public final void f(Object obj, boolean z) {
        f1 f1Var = this.f2605f;
        Object obj2 = f1Var != null ? f1Var.f2518c : null;
        w2 w2Var = (w2) this.b;
        boolean zE = Intrinsics.e(obj2, w2Var.getValue());
        u2 u2Var = this.f2611l;
        androidx.compose.runtime.h1 h1Var = this.f2603d;
        b0 b0Var = this.n;
        if (zE) {
            ((w2) h1Var).setValue(new f1(b0Var, this.f2601a, obj, obj, this.f2610k.c()));
            this.f2608i = true;
            u2Var.j(b().d());
            return;
        }
        androidx.compose.runtime.h1 h1Var2 = this.f2602c;
        if (!z || this.f2612m || (((b0) ((w2) h1Var2).getValue()) instanceof x0)) {
            b0Var = (b0) ((w2) h1Var2).getValue();
        }
        q1 q1Var = this.o;
        long jE = q1Var.e();
        androidx.compose.runtime.h1 h1Var3 = q1Var.f2636h;
        ((w2) h1Var).setValue(new f1(jE <= 0 ? b0Var : new y0(b0Var, q1Var.e()), this.f2601a, obj, w2Var.getValue(), this.f2610k));
        u2Var.j(b().d());
        this.f2608i = false;
        ((w2) h1Var3).setValue(Boolean.TRUE);
        if (q1Var.g()) {
            SnapshotStateList snapshotStateList = q1Var.f2637i;
            int size = snapshotStateList.size();
            long jMax = 0;
            for (int i2 = 0; i2 < size; i2++) {
                n1 n1Var = (n1) snapshotStateList.get(i2);
                jMax = Math.max(jMax, n1Var.f2611l.i());
                n1Var.c(0L);
            }
            ((w2) h1Var3).setValue(Boolean.FALSE);
        }
    }

    public final void g(Object obj, Object obj2, b0 b0Var) {
        ((w2) this.b).setValue(obj2);
        ((w2) this.f2602c).setValue(b0Var);
        if (Intrinsics.e(b().f2519d, obj) && Intrinsics.e(b().f2518c, obj2)) {
            return;
        }
        f(obj, false);
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return ((w2) this.f2609j).getValue();
    }

    public final void h(Object obj, b0 b0Var) {
        if (this.f2608i) {
            f1 f1Var = this.f2605f;
            if (Intrinsics.e(obj, f1Var != null ? f1Var.f2518c : null)) {
                return;
            }
        }
        androidx.compose.runtime.h1 h1Var = this.b;
        boolean zE = Intrinsics.e(((w2) h1Var).getValue(), obj);
        q2 q2Var = this.f2607h;
        if (zE && q2Var.i() == -1.0f) {
            return;
        }
        ((w2) h1Var).setValue(obj);
        ((w2) this.f2602c).setValue(b0Var);
        Object value = q2Var.i() == -3.0f ? obj : ((w2) this.f2609j).getValue();
        androidx.compose.runtime.h1 h1Var2 = this.f2606g;
        f(value, !((Boolean) ((w2) h1Var2).getValue()).booleanValue());
        ((w2) h1Var2).setValue(Boolean.valueOf(q2Var.i() == -3.0f));
        if (q2Var.i() >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            d(b().f((long) (q2Var.i() * b().d())));
        } else if (q2Var.i() == -3.0f) {
            d(obj);
        }
        this.f2608i = false;
        q2Var.j(-1.0f);
    }

    public final String toString() {
        return "current value: " + ((w2) this.f2609j).getValue() + ", target: " + ((w2) this.b).getValue() + ", spec: " + ((b0) ((w2) this.f2602c).getValue());
    }
}
