package in.swiggy.android.widget.deal.and.offer.compose;

import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.ui.graphics.Path$Direction;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.o0;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f70208a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f70210d;

    public s(float f2, float f3, float f4, boolean z) {
        this.f70208a = f2;
        this.b = f3;
        this.f70209c = f4;
        this.f70210d = z;
    }

    @Override // androidx.compose.ui.graphics.z0
    public final i0 a(long j2, LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar) {
        layoutDirection.getClass();
        dVar.getClass();
        float fV0 = dVar.v0(this.f70208a);
        float fV1 = dVar.v0(this.b);
        float fV2 = dVar.v0(this.f70209c);
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        float fMin = Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)) / 2.0f;
        float f2 = fV0 > fMin ? fMin : fV0;
        float f3 = f2 * 0.4f;
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i3);
        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
        lVarA.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2);
        lVarA.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float f4 = fIntBitsToFloat - f2;
        lVarA.h(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float f5 = fIntBitsToFloat - f3;
        float f6 = f2;
        lVarA.f(f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat, f3, fIntBitsToFloat, f6);
        float f7 = fIntBitsToFloat2 - f6;
        lVarA.h(fIntBitsToFloat, f7);
        float f8 = fIntBitsToFloat2 - f3;
        lVarA.f(fIntBitsToFloat, f8, f5, fIntBitsToFloat2, f4, fIntBitsToFloat2);
        lVarA.h(f6, fIntBitsToFloat2);
        lVarA.f(f3, fIntBitsToFloat2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7);
        lVarA.e();
        if (fV1 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fV2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return new o0(lVarA);
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat(i2) / 2.0f;
        float fIntBitsToFloat4 = this.f70210d ? fV2 - fV1 : (Float.intBitsToFloat(i3) - fV2) + fV1;
        androidx.compose.ui.graphics.l lVarA2 = androidx.compose.ui.graphics.p.a();
        float f9 = fIntBitsToFloat3 - fV1;
        float f10 = fIntBitsToFloat4 - fV1;
        float f11 = fIntBitsToFloat3 + fV1;
        float f12 = fIntBitsToFloat4 + fV1;
        Path$Direction path$Direction = Path$Direction.CounterClockwise;
        if (lVarA2.b == null) {
            lVarA2.b = new RectF();
        }
        RectF rectF = lVarA2.b;
        rectF.getClass();
        rectF.set(f9, f10, f11, f12);
        Path path = lVarA2.f7125a;
        RectF rectF2 = lVarA2.b;
        rectF2.getClass();
        path.addOval(rectF2, androidx.compose.ui.graphics.p.b(path$Direction));
        androidx.compose.ui.graphics.l lVarA3 = androidx.compose.ui.graphics.p.a();
        lVarA3.j(lVarA, lVarA2, 0);
        return new o0(lVarA3);
    }
}
