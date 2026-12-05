package in.swiggy.dls.common_component_kit.radialfilterwidget.arc;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.s1;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.ranges.r;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/common_component_kit/radialfilterwidget/arc/ArcLayoutManager;", "Landroidx/recyclerview/widget/d1;", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ArcLayoutManager extends d1 {
    public final Context p;
    public int q;
    public int r;
    public final float s;

    public ArcLayoutManager(Context context) {
        context.getClass();
        this.p = context;
        this.q = 0;
        this.r = -1;
        this.s = 80.0f * context.getResources().getDisplayMetrics().density;
    }

    @Override // androidx.recyclerview.widget.d1
    public final int C0(int i2, l1 l1Var, s1 s1Var) {
        float fN;
        View viewD;
        int iQ = Q();
        float f2 = b.DEFAULT_ASPECT_RATIO;
        if (iQ == 0) {
            fN = 0.0f;
        } else {
            int iQ2 = Q();
            fN = 0.0f;
            for (int i3 = 0; i3 < iQ2; i3++) {
                if (l1Var != null && (viewD = l1Var.d(i3)) != null) {
                    Z(viewD);
                    fN += d1.N(viewD);
                    l1Var.i(viewD);
                }
            }
        }
        float f3 = fN - this.n;
        if (f3 >= b.DEFAULT_ASPECT_RATIO) {
            f2 = f3;
        }
        int i4 = this.q;
        int i5 = i2 + i4;
        this.q = i5;
        int iD = r.d(i5, 0, (int) f2);
        this.q = iD;
        int i6 = iD - i4;
        Q0(l1Var);
        return i6;
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 D() {
        return new e1(-1, -2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void D0(int i2) {
        this.r = i2;
        B0();
    }

    public final void Q0(l1 l1Var) {
        l1 l1Var2 = l1Var;
        if (l1Var2 == null) {
            return;
        }
        B(l1Var);
        int i2 = -this.q;
        ArrayList<Triple> arrayList = new ArrayList();
        int iQ = Q();
        int i3 = 0;
        float f2 = Float.MAX_VALUE;
        while (i3 < iQ) {
            View viewD = l1Var2.d(i3);
            viewD.getClass();
            l(viewD);
            Z(viewD);
            int iN = d1.N(viewD);
            int iM = d1.M(viewD);
            float f3 = iN / 2.0f;
            Context context = this.p;
            double d2 = context.getResources().getDisplayMetrics().widthPixels;
            double d3 = d2 / 2.0d;
            float f4 = this.s;
            int i4 = i2;
            double d4 = ((d3 * d3) + ((double) (f4 * f4))) / ((double) (f4 * 2.0f));
            double d5 = ((double) (i2 + f3)) / d2;
            double dAcos = Math.acos(d3 / d4);
            double d6 = ((3.141592653589793d - (2.0d * dAcos)) * d5) + dAcos;
            Float fValueOf = Float.valueOf((float) (d4 - (Math.sin(d6) * d4)));
            Double dValueOf = Double.valueOf(d6);
            float fFloatValue = fValueOf.floatValue();
            double dDoubleValue = dValueOf.doubleValue();
            viewD.setPivotX(f3);
            viewD.setPivotY(iM / 2.0f);
            viewD.setRotation(((float) (dDoubleValue * 57.29577951308232d)) - 90.0f);
            viewD.setCameraDistance(8000.0f * context.getResources().getDisplayMetrics().density);
            arrayList.add(new Triple(viewD, Integer.valueOf(iN), Float.valueOf(fFloatValue)));
            if (fFloatValue < f2) {
                f2 = fFloatValue;
            }
            i2 = i4 + iN;
            i3++;
            l1Var2 = l1Var;
        }
        float paddingTop = getPaddingTop();
        float f5 = b.DEFAULT_ASPECT_RATIO;
        if (f2 < b.DEFAULT_ASPECT_RATIO) {
            f5 = -f2;
        }
        float f6 = paddingTop + f5;
        int i5 = -this.q;
        for (Triple triple : arrayList) {
            View view = (View) triple.f87271a;
            int iIntValue = ((Number) triple.b).intValue() + i5;
            float fFloatValue2 = ((Number) triple.f87272c).floatValue() + f6;
            d1.Y(view, i5, (int) fFloatValue2, iIntValue, (int) (fFloatValue2 + d1.M(view)));
            i5 = iIntValue;
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean p() {
        return true;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void q0(l1 l1Var, s1 s1Var) {
        if (Q() == 0 || s1Var == null) {
            if (l1Var == null) {
                return;
            }
            B(l1Var);
            return;
        }
        int i2 = this.r;
        if (i2 != -1 && l1Var != null) {
            float fN = b.DEFAULT_ASPECT_RATIO;
            for (int i3 = 0; i3 < i2; i3++) {
                View viewD = l1Var.d(i3);
                viewD.getClass();
                Z(viewD);
                fN += d1.N(viewD);
                l1Var.i(viewD);
            }
            this.q = (int) fN;
            this.r = -1;
        }
        Q0(l1Var);
    }
}
