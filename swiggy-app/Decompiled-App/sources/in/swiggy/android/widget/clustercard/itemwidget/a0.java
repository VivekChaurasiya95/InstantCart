package in.swiggy.android.widget.clustercard.itemwidget;

import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextStyleV2 f69352a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f69353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f69354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f69355e;

    public a0(TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextStyleV2 textStyleV4, TextStyleV2 textStyleV5, int i2) {
        textStyleV2.getClass();
        textStyleV3.getClass();
        textStyleV4.getClass();
        textStyleV5.getClass();
        this.f69352a = textStyleV2;
        this.b = textStyleV3;
        this.f69353c = textStyleV4;
        this.f69354d = textStyleV5;
        this.f69355e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f69352a == a0Var.f69352a && this.b == a0Var.b && this.f69353c == a0Var.f69353c && this.f69354d == a0Var.f69354d && this.f69355e == a0Var.f69355e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69355e) + com.swiggy.gandalf.widgets.v2.h.b(this.f69354d, com.swiggy.gandalf.widgets.v2.h.b(this.f69353c, com.swiggy.gandalf.widgets.v2.h.b(this.b, this.f69352a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SizeConfigDataModel(titleTextStyle=");
        sb.append(this.f69352a);
        sb.append(", quantityTextStyle=");
        sb.append(this.b);
        sb.append(", priceTextStyle=");
        sb.append(this.f69353c);
        sb.append(", mrpTextStyle=");
        sb.append(this.f69354d);
        sb.append(", minPriceContainerWidth=");
        return androidx.camera.camera2.internal.l.r(sb, this.f69355e, ")");
    }
}
