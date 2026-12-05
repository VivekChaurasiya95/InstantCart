package in.swiggy.android.widget.grid.dish.first.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72219a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f72221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f72222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f72223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f72224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f72225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GridDishFirstValueOfferGradientDirection f72226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f72227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f72228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f72229l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextStyleV2 f72230m;
    public final TextStyleV2 n;

    public m0(String str, String str2, String str3, boolean z, kotlinx.coroutines.flow.c0 c0Var, List list, boolean z2, int i2) {
        c0Var = (i2 & 16) != 0 ? null : c0Var;
        list = (i2 & 32) != 0 ? EmptyList.f87280a : list;
        boolean z3 = (i2 & 64) == 0;
        GridDishFirstValueOfferGradientDirection gridDishFirstValueOfferGradientDirection = GridDishFirstValueOfferGradientDirection.TOP_TO_BOTTOM;
        TextColor textColor = TextColor.RATING_MEDIUM;
        TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        list.getClass();
        gridDishFirstValueOfferGradientDirection.getClass();
        textColor.getClass();
        textColor.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        textStyleV2.getClass();
        this.f72219a = str;
        this.b = str2;
        this.f72220c = str3;
        this.f72221d = z;
        this.f72222e = c0Var;
        this.f72223f = list;
        this.f72224g = z3;
        this.f72225h = z2;
        this.f72226i = gridDishFirstValueOfferGradientDirection;
        this.f72227j = textColor;
        this.f72228k = textColor;
        this.f72229l = textColor;
        this.f72230m = textStyleV2;
        this.n = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.e(this.f72219a, m0Var.f72219a) && Intrinsics.e(this.b, m0Var.b) && Intrinsics.e(this.f72220c, m0Var.f72220c) && this.f72221d == m0Var.f72221d && Intrinsics.e(this.f72222e, m0Var.f72222e) && Intrinsics.e(this.f72223f, m0Var.f72223f) && this.f72224g == m0Var.f72224g && this.f72225h == m0Var.f72225h && this.f72226i == m0Var.f72226i && this.f72227j == m0Var.f72227j && this.f72228k == m0Var.f72228k && this.f72229l == m0Var.f72229l && this.f72230m == m0Var.f72230m && this.n == m0Var.n;
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(this.f72219a.hashCode() * 31, 31, this.b), 31, this.f72220c), 31, this.f72221d);
        p0 p0Var = this.f72222e;
        return defpackage.w.c(com.swiggy.gandalf.widgets.v2.h.b(this.n, com.swiggy.gandalf.widgets.v2.h.b(this.f72230m, x0.c(this.f72229l, x0.c(this.f72228k, x0.c(this.f72227j, (this.f72226i.hashCode() + defpackage.w.c(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.d((iC + (p0Var == null ? 0 : p0Var.hashCode())) * 31, 31, this.f72223f), 31, this.f72224g), 31, this.f72225h), 31, false)) * 31, 31), 31), 31), 31), 31), 961, false);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridDishFirstValueOfferUiData(offerAmount=", this.f72219a, ", lockedMessage=", this.b, ", unlockedMessage=");
        androidx.compose.ui.unit.a.A(sbW, this.f72220c, ", isUnlocked=", this.f72221d, ", unlockState=");
        sbW.append(this.f72222e);
        sbW.append(", ratingBackgroundGradient=");
        sbW.append(this.f72223f);
        sbW.append(", isDarkOverlay=");
        com.airbnb.lottie.compose.a.A(sbW, this.f72224g, ", isBlackUser=", this.f72225h, ", hasRatingPresentation=false, ratingGradientDirection=");
        sbW.append(this.f72226i);
        sbW.append(", ratingIconColor=");
        sbW.append(this.f72227j);
        sbW.append(", ratingTextColor=");
        x0.B(sbW, this.f72228k, ", ratingCountTextColor=", this.f72229l, ", ratingTextStyle=");
        sbW.append(this.f72230m);
        sbW.append(", ratingCountTextStyle=");
        sbW.append(this.n);
        sbW.append(", isDealRush=false, dealRushHeader=null, dealRushSubHeader=null)");
        return sbW.toString();
    }
}
