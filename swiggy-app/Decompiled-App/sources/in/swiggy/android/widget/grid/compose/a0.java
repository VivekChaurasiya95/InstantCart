package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71480a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f71482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f71483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f71484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f71485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f71486h;

    public a0(String str, String str2, String str3, TextStyleV2 textStyleV2, TextColor textColor, String str4, String str5, boolean z) {
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        this.f71480a = str;
        this.b = str2;
        this.f71481c = str3;
        this.f71482d = textStyleV2;
        this.f71483e = textColor;
        this.f71484f = str4;
        this.f71485g = str5;
        this.f71486h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f71480a, a0Var.f71480a) && Intrinsics.e(this.b, a0Var.b) && Intrinsics.e(this.f71481c, a0Var.f71481c) && this.f71482d == a0Var.f71482d && this.f71483e == a0Var.f71483e && Intrinsics.e(this.f71484f, a0Var.f71484f) && Intrinsics.e(this.f71485g, a0Var.f71485g) && this.f71486h == a0Var.f71486h;
    }

    public final int hashCode() {
        int iHashCode = this.f71480a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f71481c;
        int iC = com.swiggy.assure.v1.x0.c(this.f71483e, com.swiggy.gandalf.widgets.v2.h.b(this.f71482d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.f71484f;
        int iHashCode3 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f71485g;
        return Boolean.hashCode(this.f71486h) + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridCtaUiModel(type=", this.f71480a, ", link=", this.b, ", text=");
        sbW.append(this.f71481c);
        sbW.append(", textStyle=");
        sbW.append(this.f71482d);
        sbW.append(", textColor=");
        sbW.append(this.f71483e);
        sbW.append(", backgroundColorHex=");
        sbW.append(this.f71484f);
        sbW.append(", imageUrl=");
        return com.swiggy.assure.v1.x0.n(sbW, this.f71485g, ", showAddIcon=", this.f71486h, ")");
    }
}
