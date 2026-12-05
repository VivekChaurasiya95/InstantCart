package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.pager.b0;
import androidx.compose.foundation.pager.f0;
import androidx.compose.foundation.pager.q;
import androidx.compose.foundation.pager.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import java.util.List;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f3454a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f3455c;

    public d(f0 f0Var, q qVar, b0 b0Var) {
        this.f3454a = f0Var;
        this.b = qVar;
        this.f3455c = b0Var;
    }

    @Override // androidx.compose.foundation.gestures.snapping.i
    public final float a(float f2) {
        f0 f0Var = this.f3454a;
        j jVar = f0Var.m().n;
        List list = f0Var.m().f4439a;
        int size = list.size();
        float f3 = Float.POSITIVE_INFINITY;
        float f4 = Float.NEGATIVE_INFINITY;
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.foundation.pager.i iVar = (androidx.compose.foundation.pager.i) list.get(i2);
            int iU = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.u(f0Var.m());
            int i3 = -f0Var.m().f4443f;
            int i4 = f0Var.m().f4441d;
            int i5 = f0Var.m().b;
            int i6 = iVar.f4392j;
            f0Var.n();
            float fA = i6 - jVar.a(iU, i5, i3, i4);
            if (fA <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fA > f4) {
                f4 = fA;
            }
            if (fA >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fA < f3) {
                f3 = fA;
            }
        }
        if (f4 == Float.NEGATIVE_INFINITY) {
            f4 = f3;
        }
        if (f3 == Float.POSITIVE_INFINITY) {
            f3 = f4;
        }
        if (!f0Var.d()) {
            if (in.swiggy.android.listingkit.e.H(f0Var, f2)) {
                f4 = 0.0f;
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
        }
        if (!f0Var.b()) {
            f4 = 0.0f;
            if (!in.swiggy.android.listingkit.e.H(f0Var, f2)) {
                f3 = 0.0f;
            }
        }
        Float fValueOf = Float.valueOf(f4);
        Float fValueOf2 = Float.valueOf(f3);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float fFloatValue3 = ((Number) this.b.invoke(Float.valueOf(f2), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
        if (fFloatValue3 != fFloatValue && fFloatValue3 != fFloatValue2 && fFloatValue3 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            androidx.compose.foundation.internal.a.c("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
        }
        return (fFloatValue3 == Float.POSITIVE_INFINITY || fFloatValue3 == Float.NEGATIVE_INFINITY) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : fFloatValue3;
    }

    @Override // androidx.compose.foundation.gestures.snapping.i
    public final float b(float f2, float f3) {
        f0 f0Var = this.f3454a;
        int iO = f0Var.o();
        h1 h1Var = f0Var.f4379m;
        int i2 = ((z) ((w2) h1Var).getValue()).f4440c + iO;
        if (i2 == 0) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        int i3 = f0Var.f4371e;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            i3++;
        }
        int iD = r.d(((int) (f3 / i2)) + i3, 0, f0Var.n());
        f0Var.o();
        int i4 = ((z) ((w2) h1Var).getValue()).f4440c;
        long j2 = i3;
        this.f3455c.getClass();
        long j3 = j2 - 1;
        if (j3 < 0) {
            j3 = 0;
        }
        int i5 = (int) j3;
        long j4 = j2 + 1;
        if (j4 > 2147483647L) {
            j4 = 2147483647L;
        }
        int iAbs = Math.abs((r.d(r.d(iD, i5, (int) j4), 0, f0Var.n()) - i3) * i2) - i2;
        int i6 = iAbs >= 0 ? iAbs : 0;
        if (i6 == 0) {
            return i6;
        }
        return Math.signum(f2) * i6;
    }
}
