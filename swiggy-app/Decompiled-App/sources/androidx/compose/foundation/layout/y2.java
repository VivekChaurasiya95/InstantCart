package androidx.compose.foundation.layout;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class y2 {
    public static final WeakHashMap v = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3693a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f3694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f3695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f3696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f3697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f3698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f3699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f3700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u2 f3701j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3702k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u2 f3703l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u2 f3704m;
    public final u2 n;
    public final u2 o;
    public final u2 p;
    public final u2 q;
    public final u2 r;
    public final boolean s;
    public int t;
    public final f1 u;

    public y2(View view) {
        b bVarN = com.moengage.core.internal.utils.a.n(4, "captionBar");
        this.f3693a = bVarN;
        b bVarN2 = com.moengage.core.internal.utils.a.n(128, "displayCutout");
        this.b = bVarN2;
        b bVarN3 = com.moengage.core.internal.utils.a.n(8, "ime");
        this.f3694c = bVarN3;
        b bVarN4 = com.moengage.core.internal.utils.a.n(32, "mandatorySystemGestures");
        this.f3695d = bVarN4;
        b bVarN5 = com.moengage.core.internal.utils.a.n(2, "navigationBars");
        this.f3696e = bVarN5;
        b bVarN6 = com.moengage.core.internal.utils.a.n(1, "statusBars");
        this.f3697f = bVarN6;
        b bVarN7 = com.moengage.core.internal.utils.a.n(519, "systemBars");
        this.f3698g = bVarN7;
        b bVarN8 = com.moengage.core.internal.utils.a.n(16, "systemGestures");
        this.f3699h = bVarN8;
        b bVarN9 = com.moengage.core.internal.utils.a.n(64, "tappableElement");
        this.f3700i = bVarN9;
        u2 u2Var = new u2(new k1(0, 0, 0, 0), "waterfall");
        this.f3701j = u2Var;
        this.f3702k = androidx.compose.runtime.t.p(null);
        new r2(new r2(new r2(bVarN7, bVarN3), bVarN2), new r2(new r2(new r2(bVarN9, bVarN4), bVarN8), u2Var));
        this.f3703l = com.moengage.core.internal.utils.a.o(4, "captionBarIgnoringVisibility");
        this.f3704m = com.moengage.core.internal.utils.a.o(2, "navigationBarsIgnoringVisibility");
        this.n = com.moengage.core.internal.utils.a.o(1, "statusBarsIgnoringVisibility");
        this.o = com.moengage.core.internal.utils.a.o(519, "systemBarsIgnoringVisibility");
        this.p = com.moengage.core.internal.utils.a.o(64, "tappableElementIgnoringVisibility");
        this.q = new u2(new k1(0, 0, 0, 0), "imeAnimationTarget");
        this.r = new u2(new k1(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(androidx.compose.ui.s.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.s = bool != null ? bool.booleanValue() : false;
        this.u = new f1(this);
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        androidx.core.view.k2 k2VarA = androidx.core.view.p0.a(view);
        if (k2VarA != null) {
            androidx.core.view.h2 h2Var = k2VarA.f9964a;
            bVarN.f(h2Var.q(4));
            bVarN2.f(h2Var.q(128));
            bVarN3.f(h2Var.q(8));
            bVarN4.f(h2Var.q(32));
            bVarN5.f(h2Var.q(2));
            bVarN6.f(h2Var.q(1));
            bVarN7.f(h2Var.q(519));
            bVarN8.f(h2Var.q(16));
            bVarN9.f(h2Var.q(64));
        }
    }

    public static void b(y2 y2Var, androidx.core.view.k2 k2Var) {
        boolean z = false;
        y2Var.f3693a.g(k2Var, 0);
        y2Var.f3694c.g(k2Var, 0);
        y2Var.b.g(k2Var, 0);
        y2Var.f3696e.g(k2Var, 0);
        y2Var.f3697f.g(k2Var, 0);
        y2Var.f3698g.g(k2Var, 0);
        y2Var.f3699h.g(k2Var, 0);
        y2Var.f3700i.g(k2Var, 0);
        y2Var.f3695d.g(k2Var, 0);
        y2Var.f3703l.f(c.h(k2Var.f9964a.h(4)));
        y2Var.f3704m.f(c.h(k2Var.f9964a.h(2)));
        y2Var.n.f(c.h(k2Var.f9964a.h(1)));
        y2Var.o.f(c.h(k2Var.f9964a.h(519)));
        y2Var.p.f(c.h(k2Var.f9964a.h(64)));
        androidx.core.view.k kVarF = k2Var.f9964a.f();
        y2Var.f3701j.f(c.h(kVarF != null ? kVarF.a() : androidx.core.graphics.c.f9750e));
        androidx.compose.ui.graphics.l lVar = null;
        if (kVarF != null) {
            Path pathA = Build.VERSION.SDK_INT >= 31 ? androidx.core.view.j.a(kVarF.f9955a) : null;
            if (pathA != null) {
                lVar = new androidx.compose.ui.graphics.l(pathA);
            }
        }
        ((androidx.compose.runtime.w2) y2Var.f3702k).setValue(lVar);
        synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
            androidx.collection.q0 q0Var = androidx.compose.runtime.snapshots.m.f6756j.f6699h;
            if (q0Var != null && q0Var.h()) {
                z = true;
            }
        }
        if (z) {
            androidx.compose.runtime.snapshots.m.a();
        }
    }

    public final void a(View view) {
        if (this.t == 0) {
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            f1 f1Var = this.u;
            androidx.core.view.o0.m(view, f1Var);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(f1Var);
            androidx.core.view.x0.q(view, f1Var);
        }
        this.t++;
    }
}
