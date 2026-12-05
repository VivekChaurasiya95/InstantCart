package in.swiggy.android.widget.grid.dish.first.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72264a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f72266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f72267e;

    public v(String str, boolean z, String str2, TextColor textColor, TextStyleV2 textStyleV2) {
        textColor.getClass();
        textStyleV2.getClass();
        this.f72264a = str;
        this.b = z;
        this.f72265c = str2;
        this.f72266d = textColor;
        this.f72267e = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f72264a.equals(vVar.f72264a) && this.b == vVar.b && this.f72265c.equals(vVar.f72265c) && this.f72266d == vVar.f72266d && this.f72267e == vVar.f72267e;
    }

    public final int hashCode() {
        return this.f72267e.hashCode() + x0.c(this.f72266d, defpackage.w.b(defpackage.w.c(this.f72264a.hashCode() * 31, 31, this.b), 31, this.f72265c), 31);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("GridDishFirstToingBoldV2PriceComparisonItemUi(assetId=", this.f72264a, ", isLottie=", this.b, ", text=");
        o6.y(sbR, this.f72265c, ", textColor=", this.f72266d, ", textStyle=");
        sbR.append(this.f72267e);
        sbR.append(")");
        return sbR.toString();
    }
}
