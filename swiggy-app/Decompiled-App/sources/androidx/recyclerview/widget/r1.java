package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11538a = -1;
    public RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d1 f11539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f11542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final org.jose4j.base64url.internal.apache.commons.codec.binary.b f11543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11544h;

    public r1() {
        org.jose4j.base64url.internal.apache.commons.codec.binary.b bVar = new org.jose4j.base64url.internal.apache.commons.codec.binary.b(1);
        bVar.f90161e = -1;
        bVar.f90162f = false;
        bVar.f90163g = 0;
        bVar.b = 0;
        bVar.f90159c = 0;
        bVar.f90160d = Integer.MIN_VALUE;
        bVar.f90164h = null;
        this.f11543g = bVar;
    }

    public static void e(PointF pointF) {
        float f2 = pointF.x;
        float f3 = pointF.y;
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
        pointF.x /= fSqrt;
        pointF.y /= fSqrt;
    }

    public PointF a(int i2) {
        Object obj = this.f11539c;
        if (obj instanceof q1) {
            return ((q1) obj).a(i2);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + q1.class.getCanonicalName());
        return null;
    }

    public final int b() {
        return this.f11538a;
    }

    public final boolean c() {
        return this.f11540d;
    }

    public final boolean d() {
        return this.f11541e;
    }

    public final void f(int i2, int i3) {
        PointF pointFA;
        RecyclerView recyclerView = this.b;
        if (this.f11538a == -1 || recyclerView == null) {
            m();
        }
        if (this.f11540d && this.f11542f == null && this.f11539c != null && (pointFA = a(this.f11538a)) != null) {
            float f2 = pointFA.x;
            if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || pointFA.y != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                recyclerView.t0((int) Math.signum(f2), (int) Math.signum(pointFA.y), null);
            }
        }
        this.f11540d = false;
        View view = this.f11542f;
        org.jose4j.base64url.internal.apache.commons.codec.binary.b bVar = this.f11543g;
        if (view != null) {
            this.b.getClass();
            w1 w1VarS = RecyclerView.S(view);
            if ((w1VarS != null ? w1VarS.s() : -1) == this.f11538a) {
                j(this.f11542f, recyclerView.p1, bVar);
                bVar.a(recyclerView);
                m();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f11542f = null;
            }
        }
        if (this.f11541e) {
            s1 s1Var = recyclerView.p1;
            h(i2, i3, bVar);
            boolean z = bVar.f90161e >= 0;
            bVar.a(recyclerView);
            if (z && this.f11541e) {
                this.f11540d = true;
                recyclerView.c1.b();
            }
        }
    }

    public final void g(View view) {
        this.b.getClass();
        w1 w1VarS = RecyclerView.S(view);
        if ((w1VarS != null ? w1VarS.s() : -1) == this.f11538a) {
            this.f11542f = view;
        }
    }

    public abstract void h(int i2, int i3, org.jose4j.base64url.internal.apache.commons.codec.binary.b bVar);

    public abstract void i();

    public abstract void j(View view, s1 s1Var, org.jose4j.base64url.internal.apache.commons.codec.binary.b bVar);

    public final void k(int i2) {
        this.f11538a = i2;
    }

    public final void l(RecyclerView recyclerView, d1 d1Var) {
        v1 v1Var = recyclerView.c1;
        v1Var.f11575g.removeCallbacks(v1Var);
        v1Var.f11571c.abortAnimation();
        if (this.f11544h) {
            Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        this.b = recyclerView;
        this.f11539c = d1Var;
        int i2 = this.f11538a;
        if (i2 == -1) {
            com.google.gson.internal.c.t("Invalid target position");
            return;
        }
        recyclerView.p1.f11550a = i2;
        this.f11541e = true;
        this.f11540d = true;
        this.f11542f = recyclerView.n.C(i2);
        this.b.c1.b();
        this.f11544h = true;
    }

    public final void m() {
        if (this.f11541e) {
            this.f11541e = false;
            i();
            this.b.p1.f11550a = -1;
            this.f11542f = null;
            this.f11538a = -1;
            this.f11540d = false;
            d1 d1Var = this.f11539c;
            if (d1Var.f11422e == this) {
                d1Var.f11422e = null;
            }
            this.f11539c = null;
            this.b = null;
        }
    }
}
