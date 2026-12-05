package in.swiggy.dls.common_component_kit.view.hump;

import com.google.android.material.shape.e;
import com.google.android.material.shape.y;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends e {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f79903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f79904d;

    public b(float f2, float f3, float f4) {
        super(0);
        this.b = f2;
        this.f79903c = f3;
        this.f79904d = f4;
    }

    @Override // com.google.android.material.shape.e
    public final void p(float f2, float f3, float f4, y yVar) {
        yVar.getClass();
        float f5 = -this.f79904d;
        float f6 = this.b;
        float f7 = f5 + f6;
        float f8 = this.f79903c;
        float f9 = -f8;
        float f10 = f6 + f8;
        float f11 = f7 - f9;
        float f12 = f10 * f10;
        float f13 = f11 * f11;
        if (f12 < f13 || f8 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            yVar.d(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            return;
        }
        float fSqrt = (float) Math.sqrt(f12 - f13);
        float f14 = f3 - fSqrt;
        float f15 = f3 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan2(f11, fSqrt));
        yVar.d(f14, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float f16 = f9 - f8;
        float f17 = f9 + f8;
        float f18 = degrees - 90.0f;
        yVar.a(f14 - f8, f16, f14 + f8, f17, 90.0f, f18);
        yVar.a(f3 - f6, f7 - f6, f3 + f6, f7 + f6, degrees + 180.0f, 180.0f - (2.0f * degrees));
        yVar.a(f15 - f8, f16, f15 + f8, f17, 180.0f - degrees, f18);
        yVar.d(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }
}
