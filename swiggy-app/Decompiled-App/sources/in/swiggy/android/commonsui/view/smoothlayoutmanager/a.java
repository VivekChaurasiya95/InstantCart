package in.swiggy.android.commonsui.view.smoothlayoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.q1;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.s1;
import com.google.gson.internal.c;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import org.jose4j.base64url.internal.apache.commons.codec.binary.b;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends r1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f32939k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f32940l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f32941m;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f32937i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f32938j = new DecelerateInterpolator();
    public int n = 0;
    public int o = 0;

    public a(Context context, int i2, int i3) {
        float f2;
        float f3;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (i3 > -1) {
            f3 = i3;
            f2 = displayMetrics.densityDpi;
        } else {
            f2 = displayMetrics.densityDpi;
            f3 = 30.0f;
        }
        this.f32940l = f3 / f2;
        this.f32941m = i2;
    }

    @Override // androidx.recyclerview.widget.r1
    public final PointF a(int i2) {
        Object obj = this.f11539c;
        if (obj instanceof q1) {
            return ((q1) obj).a(i2);
        }
        LogInstrumentation.w("a", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + q1.class.getCanonicalName());
        return null;
    }

    @Override // androidx.recyclerview.widget.r1
    public final void h(int i2, int i3, b bVar) {
        if (this.b.n.H() == 0) {
            m();
            return;
        }
        int i4 = this.n;
        int i5 = i4 - i2;
        if (i4 * i5 <= 0) {
            i5 = 0;
        }
        this.n = i5;
        int i6 = this.o;
        int i7 = i6 - i3;
        int i8 = i6 * i7 > 0 ? i7 : 0;
        this.o = i8;
        if (i5 == 0 && i8 == 0) {
            PointF pointFA = a(this.f11538a);
            if (pointFA == null || (pointFA.x == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && pointFA.y == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                bVar.f90161e = this.f11538a;
                m();
                return;
            }
            r1.e(pointFA);
            this.f32939k = pointFA;
            this.n = (int) (pointFA.x * 14000.0f);
            this.o = (int) (pointFA.y * 14000.0f);
            bVar.b((int) (this.n * 1.2f), (int) (this.o * 1.2f), (int) (((int) Math.ceil(Math.abs(14000) * this.f32940l)) * 1.2f), this.f32937i);
        }
    }

    @Override // androidx.recyclerview.widget.r1
    public final void i() {
        this.o = 0;
        this.n = 0;
        this.f32939k = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    @Override // androidx.recyclerview.widget.r1
    public final void j(View view, s1 s1Var, b bVar) {
        int i2;
        a aVar;
        int iN;
        int i3;
        PointF pointF = this.f32939k;
        int iN2 = 0;
        if (pointF != null) {
            float f2 = pointF.x;
            if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i2 = 0;
            } else {
                i2 = f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : -1;
            }
        } else {
            i2 = 0;
        }
        d1 d1Var = this.f11539c;
        if (d1Var == null || !d1Var.p()) {
            aVar = this;
            iN = 0;
        } else {
            e1 e1Var = (e1) view.getLayoutParams();
            aVar = this;
            iN = aVar.n(d1.L(view) - ((ViewGroup.MarginLayoutParams) e1Var).leftMargin, d1.O(view) + ((ViewGroup.MarginLayoutParams) e1Var).rightMargin, d1Var.getPaddingLeft(), d1Var.n - d1Var.getPaddingRight(), i2);
        }
        PointF pointF2 = aVar.f32939k;
        if (pointF2 != null) {
            float f3 = pointF2.y;
            if (f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i3 = 0;
            } else {
                i3 = f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : -1;
            }
        } else {
            i3 = 0;
        }
        d1 d1Var2 = aVar.f11539c;
        if (d1Var2.q()) {
            e1 e1Var2 = (e1) view.getLayoutParams();
            int iP = d1.P(view) - ((ViewGroup.MarginLayoutParams) e1Var2).topMargin;
            int iK = d1.K(view) + ((ViewGroup.MarginLayoutParams) e1Var2).bottomMargin;
            int paddingTop = d1Var2.getPaddingTop();
            iN2 = aVar.n(iP, iK, paddingTop, paddingTop + (iK - iP), i3);
        }
        int iCeil = (int) Math.ceil(((double) ((int) Math.ceil(Math.abs((int) Math.sqrt((iN2 * iN2) + (iN * iN))) * aVar.f32940l))) / 0.3356d);
        if (iCeil > 0) {
            bVar.b(-iN, -iN2, iCeil, aVar.f32938j);
        }
    }

    public final int n(int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.f32941m;
        if (i6 == -1) {
            return (i4 - i2) + i7;
        }
        if (i6 != 0) {
            if (i6 == 1) {
                return (i5 - i3) + i7;
            }
            c.t("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            return 0;
        }
        int i8 = (i4 - i2) + i7;
        if (i8 > 0) {
            return i8;
        }
        int i9 = (i5 - i3) + i7;
        if (i9 < 0) {
            return i9;
        }
        return 0;
    }
}
