package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71499a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f71500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GridFooterTypeUi f71501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0 f71502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h0 f71503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f71504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f71505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f71506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final GridContentAlignmentUi f71507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f71508k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f71509l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a0 f71510m;
    public final String n;

    public b0(String str, TextStyleV2 textStyleV2, TextColor textColor, GridFooterTypeUi gridFooterTypeUi, h0 h0Var, h0 h0Var2, String str2, j jVar, float f2, GridContentAlignmentUi gridContentAlignmentUi, int i2, List list, a0 a0Var, String str3) {
        textStyleV2.getClass();
        textColor.getClass();
        gridFooterTypeUi.getClass();
        gridContentAlignmentUi.getClass();
        list.getClass();
        this.f71499a = str;
        this.b = textStyleV2;
        this.f71500c = textColor;
        this.f71501d = gridFooterTypeUi;
        this.f71502e = h0Var;
        this.f71503f = h0Var2;
        this.f71504g = str2;
        this.f71505h = jVar;
        this.f71506i = f2;
        this.f71507j = gridContentAlignmentUi;
        this.f71508k = i2;
        this.f71509l = list;
        this.f71510m = a0Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f71499a.equals(b0Var.f71499a) && this.b == b0Var.b && this.f71500c == b0Var.f71500c && this.f71501d == b0Var.f71501d && this.f71502e.equals(b0Var.f71502e) && this.f71503f.equals(b0Var.f71503f) && Intrinsics.e(this.f71504g, b0Var.f71504g) && Intrinsics.e(this.f71505h, b0Var.f71505h) && Float.compare(this.f71506i, b0Var.f71506i) == 0 && this.f71507j == b0Var.f71507j && this.f71508k == b0Var.f71508k && Intrinsics.e(this.f71509l, b0Var.f71509l) && Intrinsics.e(this.f71510m, b0Var.f71510m) && Intrinsics.e(this.n, b0Var.n);
    }

    public final int hashCode() {
        int iHashCode = (this.f71503f.hashCode() + ((this.f71502e.hashCode() + ((this.f71501d.hashCode() + com.swiggy.assure.v1.x0.c(this.f71500c, com.swiggy.gandalf.widgets.v2.h.b(this.b, this.f71499a.hashCode() * 31, 31), 31)) * 31)) * 31)) * 31;
        String str = this.f71504g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        j jVar = this.f71505h;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.f71508k, (this.f71507j.hashCode() + androidx.appcompat.widget.a1.c(this.f71506i, (iHashCode2 + (jVar == null ? 0 : jVar.hashCode())) * 31, 31)) * 31, 31), 31, this.f71509l);
        a0 a0Var = this.f71510m;
        int iHashCode3 = (iD + (a0Var == null ? 0 : a0Var.hashCode())) * 31;
        String str2 = this.n;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "GridFooterUiModel(text=" + this.f71499a + ", textStyle=" + this.b + ", textColor=" + this.f71500c + ", type=" + this.f71501d + ", margin=" + this.f71502e + ", padding=" + this.f71503f + ", backgroundColorHex=" + this.f71504g + ", border=" + this.f71505h + ", cornerRadiusDp=" + this.f71506i + ", alignment=" + this.f71507j + ", maxLines=" + this.f71508k + ", leadingImageUrls=" + this.f71509l + ", action=" + this.f71510m + ", ctaColorHex=" + this.n + ")";
    }
}
