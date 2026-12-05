package in.swiggy.android.widget.grid.dish.first.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72155a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f72157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f72158e;

    public e0(String str, boolean z, String str2, TextColor textColor, TextStyleV2 textStyleV2) {
        textColor.getClass();
        textStyleV2.getClass();
        this.f72155a = str;
        this.b = z;
        this.f72156c = str2;
        this.f72157d = textColor;
        this.f72158e = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f72155a.equals(e0Var.f72155a) && this.b == e0Var.b && this.f72156c.equals(e0Var.f72156c) && this.f72157d == e0Var.f72157d && this.f72158e == e0Var.f72158e;
    }

    public final int hashCode() {
        return this.f72158e.hashCode() + x0.c(this.f72157d, defpackage.w.b(defpackage.w.c(this.f72155a.hashCode() * 31, 31, this.b), 31, this.f72156c), 31);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("GridDishFirstToingV2PriceComparisonItemUi(assetId=", this.f72155a, ", isLottie=", this.b, ", text=");
        o6.y(sbR, this.f72156c, ", textColor=", this.f72157d, ", textStyle=");
        sbR.append(this.f72158e);
        sbR.append(")");
        return sbR.toString();
    }
}
