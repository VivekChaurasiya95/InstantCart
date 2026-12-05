package in.swiggy.android.widget.dish.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f70973a;
    public final DishGradientOrientation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f70974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f70975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f70976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f70977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f70978g;

    public w(List list, DishGradientOrientation dishGradientOrientation, TextColor textColor, TextColor textColor2, TextColor textColor3, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3) {
        list.getClass();
        dishGradientOrientation.getClass();
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        this.f70973a = list;
        this.b = dishGradientOrientation;
        this.f70974c = textColor;
        this.f70975d = textColor2;
        this.f70976e = textColor3;
        this.f70977f = textStyleV2;
        this.f70978g = textStyleV3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f70973a, wVar.f70973a) && this.b == wVar.b && this.f70974c == wVar.f70974c && this.f70975d == wVar.f70975d && this.f70976e == wVar.f70976e && this.f70977f == wVar.f70977f && this.f70978g == wVar.f70978g;
    }

    public final int hashCode() {
        return this.f70978g.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f70977f, x0.c(this.f70976e, x0.c(this.f70975d, x0.c(this.f70974c, (this.b.hashCode() + (this.f70973a.hashCode() * 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DishRatingConfigUi(gradientColors=");
        sb.append(this.f70973a);
        sb.append(", gradientOrientation=");
        sb.append(this.b);
        sb.append(", iconColor=");
        x0.B(sb, this.f70974c, ", ratingTextColor=", this.f70975d, ", ratingCountTextColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f70976e, this.f70977f, ", ratingTextStyle=", ", ratingCountTextStyle=", sb);
        sb.append(this.f70978g);
        sb.append(")");
        return sb.toString();
    }
}
