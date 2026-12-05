package in.swiggy.dls.im.componentkit.items.tooltip;

import android.graphics.RectF;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f84134a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f84135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f84136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CornerRadius f84137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f84138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f84139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f84140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f84141i;

    public a(float f2, float f3, float f4, float f5, CornerRadius cornerRadius, int i2, float f6, boolean z, RectF rectF) {
        this.f84134a = f2;
        this.b = f3;
        this.f84135c = f4;
        this.f84136d = f5;
        this.f84137e = cornerRadius;
        this.f84138f = i2;
        this.f84139g = f6;
        this.f84140h = z;
        this.f84141i = rectF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f84134a, aVar.f84134a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f84135c, aVar.f84135c) == 0 && Float.compare(this.f84136d, aVar.f84136d) == 0 && Intrinsics.e(this.f84137e, aVar.f84137e) && this.f84138f == aVar.f84138f && Float.compare(this.f84139g, aVar.f84139g) == 0 && this.f84140h == aVar.f84140h && Intrinsics.e(this.f84141i, aVar.f84141i);
    }

    public final int hashCode() {
        int iC = a1.c(this.f84136d, a1.c(this.f84135c, a1.c(this.b, Float.hashCode(this.f84134a) * 31, 31), 31), 31);
        CornerRadius cornerRadius = this.f84137e;
        int iC2 = w.c(a1.c(this.f84139g, l.b(this.f84138f, (iC + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31, 31), 31), 31, this.f84140h);
        RectF rectF = this.f84141i;
        return iC2 + (rectF != null ? rectF.hashCode() : 0);
    }

    public final String toString() {
        float f2 = this.f84134a;
        float f3 = this.b;
        float f4 = this.f84135c;
        float f5 = this.f84136d;
        StringBuilder sbT = w.t("SpotlightConfig(highlightX=", f2, ", highlightY=", f3, ", highlightWidth=");
        com.google.android.gms.internal.ads.a.x(sbT, f4, ", highlightHeight=", f5, ", highlightCornerRadius=");
        sbT.append(this.f84137e);
        sbT.append(", overlayColor=");
        sbT.append(this.f84138f);
        sbT.append(", overlayAlpha=");
        k.z(sbT, this.f84139g, ", isResponsiveDimensions=", this.f84140h, ", tooltipHorizontalBounds=");
        sbT.append(this.f84141i);
        sbT.append(")");
        return sbT.toString();
    }
}
