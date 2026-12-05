package in.swiggy.android.widget.menu.reorder.compose;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75804a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f75806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f75807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f75808f;

    public o(String str, boolean z, String str2, TextColor textColor, TextStyleV2 textStyleV2, int i2) {
        textColor.getClass();
        textStyleV2.getClass();
        this.f75804a = str;
        this.b = z;
        this.f75805c = str2;
        this.f75806d = textColor;
        this.f75807e = textStyleV2;
        this.f75808f = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f75804a.equals(oVar.f75804a) && this.b == oVar.b && this.f75805c.equals(oVar.f75805c) && this.f75806d == oVar.f75806d && this.f75807e == oVar.f75807e && this.f75808f == oVar.f75808f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f75808f) + com.swiggy.gandalf.widgets.v2.h.b(this.f75807e, x0.c(this.f75806d, defpackage.w.b(defpackage.w.c(this.f75804a.hashCode() * 31, 31, this.b), 31, this.f75805c), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("MenuReorderPriceComparisonUi(assetId=", this.f75804a, ", isLottie=", this.b, ", text=");
        o6.y(sbR, this.f75805c, ", textColor=", this.f75806d, ", textStyle=");
        sbR.append(this.f75807e);
        sbR.append(", maxLines=");
        sbR.append(this.f75808f);
        sbR.append(")");
        return sbR.toString();
    }
}
