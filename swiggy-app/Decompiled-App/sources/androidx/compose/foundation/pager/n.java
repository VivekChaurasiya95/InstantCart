package androidx.compose.foundation.pager;

import androidx.compose.animation.core.k2;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements androidx.compose.foundation.gestures.c {
    public final f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.c f4400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutDirection f4401d;

    public n(f0 f0Var, androidx.compose.foundation.gestures.c cVar, LayoutDirection layoutDirection) {
        this.b = f0Var;
        this.f4400c = cVar;
        this.f4401d = layoutDirection;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    @Override // androidx.compose.foundation.gestures.c
    public final float a(float f2, float f3, float f4) {
        int iP;
        int iP2;
        int iP3;
        float fA = this.f4400c.a(f2, f3, f4);
        boolean z = false;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float f5 = f2 + f3;
            androidx.compose.ui.geometry.c cVar = k2.f2589a;
            if (f5 <= 1.0f) {
                z = true;
            }
        } else if (f2 + f3 > f4) {
            z = true;
        }
        float fAbs = Math.abs(fA);
        LayoutDirection layoutDirection = this.f4401d;
        f0 f0Var = this.b;
        if (fAbs != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && z) {
            if (layoutDirection == LayoutDirection.Rtl && f0Var.m().f4442e == Orientation.Horizontal) {
                iP3 = f0Var.p() + (-f0Var.f4372f);
            } else {
                iP3 = f0Var.f4372f;
            }
            float fP = iP3 * (-1.0f);
            while (fA > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fP < fA) {
                fP += f0Var.p();
            }
            while (fA < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fP > fA) {
                fP -= f0Var.p();
            }
            return fP;
        }
        if (Math.abs(f0Var.f4372f) < 1.0E-6d) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        LayoutDirection layoutDirection2 = LayoutDirection.Rtl;
        if (layoutDirection == layoutDirection2 && f0Var.m().f4442e == Orientation.Horizontal) {
            iP = f0Var.p() + (-f0Var.f4372f);
        } else {
            iP = f0Var.f4372f;
        }
        float f6 = iP * (-1.0f);
        if (layoutDirection == layoutDirection2 && f0Var.m().f4442e == Orientation.Horizontal) {
            if (!f0Var.l()) {
                iP2 = f0Var.p();
                f6 += iP2;
            }
        } else if (f0Var.l()) {
            iP2 = f0Var.p();
            f6 += iP2;
        }
        return kotlin.ranges.r.c(f6, -f4, f4);
    }
}
