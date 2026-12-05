package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77671a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f77672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RigRestaurantCardSlaIcon f77673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f77676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p0 f77677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RigRestaurantCardDeliveryStyle f77678i;

    public d0(String str, String str2, TextColor textColor, RigRestaurantCardSlaIcon rigRestaurantCardSlaIcon, String str3, String str4, TextColor textColor2, p0 p0Var, RigRestaurantCardDeliveryStyle rigRestaurantCardDeliveryStyle) {
        textColor.getClass();
        textColor2.getClass();
        rigRestaurantCardDeliveryStyle.getClass();
        this.f77671a = str;
        this.b = str2;
        this.f77672c = textColor;
        this.f77673d = rigRestaurantCardSlaIcon;
        this.f77674e = str3;
        this.f77675f = str4;
        this.f77676g = textColor2;
        this.f77677h = p0Var;
        this.f77678i = rigRestaurantCardDeliveryStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f77671a, d0Var.f77671a) && Intrinsics.e(this.b, d0Var.b) && this.f77672c == d0Var.f77672c && this.f77673d == d0Var.f77673d && Intrinsics.e(this.f77674e, d0Var.f77674e) && Intrinsics.e(this.f77675f, d0Var.f77675f) && this.f77676g == d0Var.f77676g && Intrinsics.e(this.f77677h, d0Var.f77677h) && this.f77678i == d0Var.f77678i;
    }

    public final int hashCode() {
        String str = this.f77671a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iC = com.swiggy.assure.v1.x0.c(this.f77672c, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        RigRestaurantCardSlaIcon rigRestaurantCardSlaIcon = this.f77673d;
        int iHashCode2 = (iC + (rigRestaurantCardSlaIcon == null ? 0 : rigRestaurantCardSlaIcon.hashCode())) * 31;
        String str3 = this.f77674e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f77675f;
        int iC2 = com.swiggy.assure.v1.x0.c(this.f77676g, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        p0 p0Var = this.f77677h;
        return this.f77678i.hashCode() + ((iC2 + (p0Var != null ? p0Var.hashCode() : 0)) * 961);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("RigRestaurantCardDeliveryUiModel(sla=", this.f77671a, ", slaContentDescription=", this.b, ", slaTextColor=");
        sbW.append(this.f77672c);
        sbW.append(", slaIcon=");
        sbW.append(this.f77673d);
        sbW.append(", freeDeliveryText=");
        androidx.compose.ui.unit.a.z(sbW, this.f77674e, ", freeDeliveryContentDescription=", this.f77675f, ", freeDeliveryTextColor=");
        sbW.append(this.f77676g);
        sbW.append(", leadingIcon=");
        sbW.append(this.f77677h);
        sbW.append(", one=null, style=");
        sbW.append(this.f77678i);
        sbW.append(")");
        return sbW.toString();
    }
}
