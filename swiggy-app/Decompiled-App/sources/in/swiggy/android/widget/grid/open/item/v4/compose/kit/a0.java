package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72619a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f72621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f72622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f72623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f72624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f72625h;

    public a0(String str, String str2, String str3, TextColor textColor, TextColor textColor2, TextColor textColor3, TextColor textColor4, boolean z) {
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        textColor4.getClass();
        this.f72619a = str;
        this.b = str2;
        this.f72620c = str3;
        this.f72621d = textColor;
        this.f72622e = textColor2;
        this.f72623f = textColor3;
        this.f72624g = textColor4;
        this.f72625h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f72619a, a0Var.f72619a) && Intrinsics.e(this.b, a0Var.b) && Intrinsics.e(this.f72620c, a0Var.f72620c) && this.f72621d == a0Var.f72621d && this.f72622e == a0Var.f72622e && this.f72623f == a0Var.f72623f && this.f72624g == a0Var.f72624g && this.f72625h == a0Var.f72625h;
    }

    public final int hashCode() {
        String str = this.f72619a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f72620c;
        return Boolean.hashCode(this.f72625h) + x0.c(this.f72624g, x0.c(this.f72623f, x0.c(this.f72622e, x0.c(this.f72621d, (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OpenItemV4RatingSlaUiModel(rating=", this.f72619a, ", ratingCount=", this.b, ", sla=");
        o6.y(sbW, this.f72620c, ", ratingIconColor=", this.f72621d, ", ratingTextColor=");
        x0.B(sbW, this.f72622e, ", ratingCountTextColor=", this.f72623f, ", slaTextColor=");
        sbW.append(this.f72624g);
        sbW.append(", showRatingCountBrackets=");
        sbW.append(this.f72625h);
        sbW.append(")");
        return sbW.toString();
    }
}
