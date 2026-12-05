package in.swiggy.android.widget.dish.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70967a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f70969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f70970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f70971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f70972g;

    public v(String str, boolean z, String str2, TextColor textColor, TextStyleV2 textStyleV2, int i2, int i3) {
        str2.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        this.f70967a = str;
        this.b = z;
        this.f70968c = str2;
        this.f70969d = textColor;
        this.f70970e = textStyleV2;
        this.f70971f = i2;
        this.f70972g = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f70967a.equals(vVar.f70967a) && this.b == vVar.b && Intrinsics.e(this.f70968c, vVar.f70968c) && this.f70969d == vVar.f70969d && this.f70970e == vVar.f70970e && this.f70971f == vVar.f70971f && this.f70972g == vVar.f70972g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f70972g) + androidx.camera.camera2.internal.l.b(this.f70971f, com.swiggy.gandalf.widgets.v2.h.b(this.f70970e, x0.c(this.f70969d, defpackage.w.b(defpackage.w.c(this.f70967a.hashCode() * 31, 31, this.b), 31, this.f70968c), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("DishPriceComparisonItemUi(assetId=", this.f70967a, ", isLottie=", this.b, ", text=");
        o6.y(sbR, this.f70968c, ", textColor=", this.f70969d, ", textStyle=");
        sbR.append(this.f70970e);
        sbR.append(", textSizeSp=");
        sbR.append(this.f70971f);
        sbR.append(", maxLines=");
        return androidx.camera.camera2.internal.l.r(sbR, this.f70972g, ")");
    }
}
