package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes3.dex */
public class h0 extends r1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f11463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f11464l;
    public float n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f11461i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f11462j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11465m = false;
    public int o = 0;
    public int p = 0;

    public h0(Context context) {
        this.f11464l = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.r1
    public final void h(int i2, int i3, org.jose4j.base64url.internal.apache.commons.codec.binary.b bVar) {
        if (this.b.n.H() == 0) {
            m();
            return;
        }
        int i4 = this.o;
        int i5 = i4 - i2;
        if (i4 * i5 <= 0) {
            i5 = 0;
        }
        this.o = i5;
        int i6 = this.p;
        int i7 = i6 - i3;
        int i8 = i6 * i7 > 0 ? i7 : 0;
        this.p = i8;
        if (i5 == 0 && i8 == 0) {
            v(bVar);
        }
    }

    @Override // androidx.recyclerview.widget.r1
    public void i() {
        this.p = 0;
        this.o = 0;
        this.f11463k = null;
    }

    @Override // androidx.recyclerview.widget.r1
    public void j(View view, s1 s1Var, org.jose4j.base64url.internal.apache.commons.codec.binary.b bVar) {
        int iO = o(view, t());
        int iP = p(view, u());
        int iR = r((int) Math.sqrt((iP * iP) + (iO * iO)));
        if (iR > 0) {
            bVar.b(-iO, -iP, iR, this.f11462j);
        }
    }

    public int n(int i2, int i3, int i4, int i5, int i6) {
        if (i6 == -1) {
            return i4 - i2;
        }
        if (i6 != 0) {
            if (i6 == 1) {
                return i5 - i3;
            }
            com.google.gson.internal.c.t("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            return 0;
        }
        int i7 = i4 - i2;
        if (i7 > 0) {
            return i7;
        }
        int i8 = i5 - i3;
        if (i8 < 0) {
            return i8;
        }
        return 0;
    }

    public int o(View view, int i2) {
        d1 d1Var = this.f11539c;
        if (d1Var == null || !d1Var.p()) {
            return 0;
        }
        e1 e1Var = (e1) view.getLayoutParams();
        return n(d1.L(view) - ((ViewGroup.MarginLayoutParams) e1Var).leftMargin, d1.O(view) + ((ViewGroup.MarginLayoutParams) e1Var).rightMargin, d1Var.getPaddingLeft(), d1Var.n - d1Var.getPaddingRight(), i2);
    }

    public int p(View view, int i2) {
        d1 d1Var = this.f11539c;
        if (d1Var == null || !d1Var.q()) {
            return 0;
        }
        e1 e1Var = (e1) view.getLayoutParams();
        return n(d1.P(view) - ((ViewGroup.MarginLayoutParams) e1Var).topMargin, d1.K(view) + ((ViewGroup.MarginLayoutParams) e1Var).bottomMargin, d1Var.getPaddingTop(), d1Var.o - d1Var.getPaddingBottom(), i2);
    }

    public float q(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int r(int i2) {
        return (int) Math.ceil(((double) s(i2)) / 0.3356d);
    }

    public int s(int i2) {
        float fAbs = Math.abs(i2);
        if (!this.f11465m) {
            this.n = q(this.f11464l);
            this.f11465m = true;
        }
        return (int) Math.ceil(fAbs * this.n);
    }

    public int t() {
        PointF pointF = this.f11463k;
        if (pointF == null) {
            return 0;
        }
        float f2 = pointF.x;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        return f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : -1;
    }

    public int u() {
        PointF pointF = this.f11463k;
        if (pointF == null) {
            return 0;
        }
        float f2 = pointF.y;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        return f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : -1;
    }

    public void v(org.jose4j.base64url.internal.apache.commons.codec.binary.b bVar) {
        PointF pointFA = a(this.f11538a);
        if (pointFA == null || (pointFA.x == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && pointFA.y == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            bVar.f90161e = this.f11538a;
            m();
            return;
        }
        r1.e(pointFA);
        this.f11463k = pointFA;
        this.o = (int) (pointFA.x * 10000.0f);
        this.p = (int) (pointFA.y * 10000.0f);
        bVar.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (s(10000) * 1.2f), this.f11461i);
    }
}
