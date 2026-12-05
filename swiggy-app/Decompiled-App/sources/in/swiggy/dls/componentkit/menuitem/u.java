package in.swiggy.dls.componentkit.menuitem;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81154a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f81157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f81158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f81159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f81160h;

    public u(String str, boolean z, String str2, int i2, TextColor textColor, TextStyleV2 textStyleV2, int i3, boolean z2) {
        textColor.getClass();
        textStyleV2.getClass();
        this.f81154a = str;
        this.b = z;
        this.f81155c = str2;
        this.f81156d = i2;
        this.f81157e = textColor;
        this.f81158f = textStyleV2;
        this.f81159g = i3;
        this.f81160h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f81154a, uVar.f81154a) && this.b == uVar.b && Intrinsics.e(this.f81155c, uVar.f81155c) && this.f81156d == uVar.f81156d && this.f81157e == uVar.f81157e && this.f81158f == uVar.f81158f && this.f81159g == uVar.f81159g && this.f81160h == uVar.f81160h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f81160h) + androidx.camera.camera2.internal.l.b(this.f81159g, com.swiggy.gandalf.widgets.v2.h.b(this.f81158f, x0.c(this.f81157e, androidx.camera.camera2.internal.l.b(this.f81156d, defpackage.w.b(defpackage.w.c(this.f81154a.hashCode() * 31, 31, this.b), 31, this.f81155c), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("PriceComparisonCommsItemUi(assetId=", this.f81154a, ", isLottie=", this.b, ", text=");
        androidx.compose.ui.unit.a.y(sbR, this.f81155c, ", textSizeSp=", this.f81156d, ", textColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f81157e, this.f81158f, ", textStyleV2=", ", maxLines=", sbR);
        sbR.append(this.f81159g);
        sbR.append(", showToolTip=");
        sbR.append(this.f81160h);
        sbR.append(")");
        return sbR.toString();
    }
}
