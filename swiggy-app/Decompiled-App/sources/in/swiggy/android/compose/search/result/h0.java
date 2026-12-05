package in.swiggy.android.compose.search.result;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36880a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f36881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f36882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f36884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f36885g;

    public h0(String str, String str2, TextColor textColor, TextColor textColor2, String str3, String str4, j0 j0Var) {
        str.getClass();
        str2.getClass();
        textColor.getClass();
        textColor2.getClass();
        this.f36880a = str;
        this.b = str2;
        this.f36881c = textColor;
        this.f36882d = textColor2;
        this.f36883e = str3;
        this.f36884f = str4;
        this.f36885g = j0Var;
    }

    public final String a() {
        return this.f36880a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.f36880a, h0Var.f36880a) && Intrinsics.e(this.b, h0Var.b) && this.f36881c == h0Var.f36881c && this.f36882d == h0Var.f36882d && Intrinsics.e(this.f36883e, h0Var.f36883e) && Intrinsics.e(this.f36884f, h0Var.f36884f) && Intrinsics.e(this.f36885g, h0Var.f36885g);
    }

    public final int hashCode() {
        int iC = x0.c(this.f36882d, x0.c(this.f36881c, defpackage.w.b(this.f36880a.hashCode() * 31, 31, this.b), 31), 31);
        String str = this.f36883e;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f36884f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        j0 j0Var = this.f36885g;
        return iHashCode2 + (j0Var != null ? j0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchResultTab(id=", this.f36880a, ", title=", this.b, ", selectedTextColor=");
        x0.B(sbW, this.f36881c, ", unselectedTextColor=", this.f36882d, ", requestId=");
        androidx.compose.ui.unit.a.z(sbW, this.f36883e, ", widgetId=", this.f36884f, ", serverAnalytics=");
        sbW.append(this.f36885g);
        sbW.append(")");
        return sbW.toString();
    }
}
