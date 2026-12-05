package in.swiggy.android.widget.dish.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DishValueOfferKind f70863a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f70867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f70868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f70869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f70870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f70871j;

    public c0(DishValueOfferKind dishValueOfferKind, String str, String str2, String str3, String str4, boolean z, TextColor textColor, Integer num, Integer num2, boolean z2) {
        dishValueOfferKind.getClass();
        textColor.getClass();
        this.f70863a = dishValueOfferKind;
        this.b = str;
        this.f70864c = str2;
        this.f70865d = str3;
        this.f70866e = str4;
        this.f70867f = z;
        this.f70868g = textColor;
        this.f70869h = num;
        this.f70870i = num2;
        this.f70871j = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f70863a == c0Var.f70863a && Intrinsics.e(this.b, c0Var.b) && Intrinsics.e(this.f70864c, c0Var.f70864c) && Intrinsics.e(this.f70865d, c0Var.f70865d) && Intrinsics.e(this.f70866e, c0Var.f70866e) && this.f70867f == c0Var.f70867f && this.f70868g == c0Var.f70868g && Intrinsics.e(this.f70869h, c0Var.f70869h) && Intrinsics.e(this.f70870i, c0Var.f70870i) && this.f70871j == c0Var.f70871j;
    }

    public final int hashCode() {
        int iHashCode = this.f70863a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f70864c;
        int iC = defpackage.w.c((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, false);
        String str3 = this.f70865d;
        int iHashCode3 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f70866e;
        int iC2 = x0.c(this.f70868g, defpackage.w.c((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f70867f), 31);
        Integer num = this.f70869h;
        int iHashCode4 = (iC2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f70870i;
        return Boolean.hashCode(this.f70871j) + ((iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DishValueOfferUi(kind=");
        sb.append(this.f70863a);
        sb.append(", header=");
        sb.append(this.b);
        sb.append(", subHeader=");
        androidx.compose.ui.unit.a.z(sb, this.f70864c, ", strikeFinalPrice=false, amount=", this.f70865d, ", message=");
        androidx.compose.ui.unit.a.A(sb, this.f70866e, ", isUnlocked=", this.f70867f, ", textColor=");
        sb.append(this.f70868g);
        sb.append(", gradientStartColorArgb=");
        sb.append(this.f70869h);
        sb.append(", gradientEndColorArgb=");
        sb.append(this.f70870i);
        sb.append(", isBlackUser=");
        sb.append(this.f70871j);
        sb.append(")");
        return sb.toString();
    }
}
