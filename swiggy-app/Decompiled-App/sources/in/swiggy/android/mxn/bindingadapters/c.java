package in.swiggy.android.mxn.bindingadapters;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends h0 {
    public final /* synthetic */ int q = 0;
    public final Object r;
    public final Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        context.getClass();
        this.r = new in.swiggy.android.commons.utils.interpolator.a(0.11f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.s = new in.swiggy.android.commons.utils.interpolator.a(0.45f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.55f, 1.0f);
    }

    @Override // androidx.recyclerview.widget.h0, androidx.recyclerview.widget.r1
    public final void j(View view, s1 s1Var, org.jose4j.base64url.internal.apache.commons.codec.binary.b bVar) {
        int i2 = this.q;
        Object obj = this.s;
        view.getClass();
        s1Var.getClass();
        switch (i2) {
            case 0:
                int iO = o(view, -1);
                int iP = p(view, u());
                int iR = r((int) Math.sqrt((iP * iP) + (iO * iO)));
                if (iR > 0) {
                    bVar.b(-iO, -iP, iR, (in.swiggy.android.commons.utils.interpolator.a) obj);
                }
                break;
            default:
                int[] iArrC = ((in.swiggy.android.mxn_common.helpers.a) this.r).c((d1) obj, view);
                int i3 = iArrC[0];
                int i4 = iArrC[1];
                int iR2 = r(Math.max(Math.abs(i3), Math.abs(i4)));
                if (iR2 > 0) {
                    bVar.b(i3, i4, iR2, this.f11462j);
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public final float q(DisplayMetrics displayMetrics) {
        float f2;
        float f3;
        int i2 = this.q;
        displayMetrics.getClass();
        switch (i2) {
            case 0:
                f2 = displayMetrics.densityDpi;
                f3 = 100.0f;
                break;
            default:
                f2 = displayMetrics.densityDpi;
                f3 = 50.0f;
                break;
        }
        return f3 / f2;
    }

    @Override // androidx.recyclerview.widget.h0
    public int s(int i2) {
        switch (this.q) {
            case 1:
                return Math.min(50, super.s(i2));
            default:
                return super.s(i2);
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public int t() {
        switch (this.q) {
            case 0:
                return -1;
            default:
                return super.t();
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public void v(org.jose4j.base64url.internal.apache.commons.codec.binary.b bVar) {
        switch (this.q) {
            case 0:
                PointF pointFA = a(this.f11538a);
                if (pointFA == null || (pointFA.x == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && pointFA.y == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    bVar.f90161e = this.f11538a;
                    m();
                } else {
                    r1.e(pointFA);
                    this.f11463k = pointFA;
                    this.o = (int) (pointFA.x * 10000.0f);
                    this.p = (int) (10000.0f * pointFA.y);
                    bVar.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (s(10000) * 1.2f), (in.swiggy.android.commons.utils.interpolator.a) this.r);
                }
                break;
            default:
                super.v(bVar);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(in.swiggy.android.mxn_common.helpers.a aVar, d1 d1Var, Context context) {
        super(context);
        this.r = aVar;
        this.s = d1Var;
    }
}
