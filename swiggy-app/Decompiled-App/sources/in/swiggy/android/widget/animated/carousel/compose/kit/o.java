package in.swiggy.android.widget.animated.carousel.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f68920a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f68921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f68922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f68923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f68924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f68925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f68926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f68927i;

    public o(float f2, float f3, float f4, float f5, int i2, boolean z, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f68920a = f2;
        this.b = f3;
        this.f68921c = f4;
        this.f68922d = f5;
        this.f68923e = i2;
        this.f68924f = z;
        this.f68925g = str;
        this.f68926h = str2;
        this.f68927i = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Float.compare(this.f68920a, oVar.f68920a) == 0 && Float.compare(this.b, oVar.b) == 0 && Float.compare(this.f68921c, oVar.f68921c) == 0 && Float.compare(this.f68922d, oVar.f68922d) == 0 && this.f68923e == oVar.f68923e && this.f68924f == oVar.f68924f && Intrinsics.e(this.f68925g, oVar.f68925g) && Intrinsics.e(this.f68926h, oVar.f68926h) && this.f68927i.equals(oVar.f68927i);
    }

    public final int hashCode() {
        return this.f68927i.hashCode() + w.b(w.b(w.c(androidx.camera.camera2.internal.l.b(this.f68923e, a1.c(this.f68922d, a1.c(this.f68921c, a1.c(this.b, Float.hashCode(this.f68920a) * 31, 31), 31), 31), 31), 31, this.f68924f), 31, this.f68925g), 31, this.f68926h);
    }

    public final String toString() {
        StringBuilder sbT = w.t("CarouselDotIndicatorUiModel(activeWidthDp=", this.f68920a, ", mediumDotSizeDp=", this.b, ", smallDotSizeDp=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f68921c, ", spacingDp=", this.f68922d, ", windowSize=");
        com.swiggy.gandalf.widgets.v2.h.B(sbT, this.f68923e, ", showCount=", this.f68924f, ", activeColor=");
        androidx.compose.ui.unit.a.z(sbT, this.f68925g, ", inactiveColor=", this.f68926h, ", textColor=");
        return androidx.camera.camera2.internal.l.v(sbT, this.f68927i, ")");
    }
}
