package in.swiggy.android.commonsui.swipeslider;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32375a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f32376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f32377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f32379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f32380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f32381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f32382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f32383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f32384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f32385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f32386m;

    public c(String str, String str2, TextColor textColor, TextColor textColor2, String str3, List list, List list2, boolean z, String str4, String str5, boolean z2, boolean z3, boolean z4) {
        str.getClass();
        str2.getClass();
        this.f32375a = str;
        this.b = str2;
        this.f32376c = textColor;
        this.f32377d = textColor2;
        this.f32378e = str3;
        this.f32379f = list;
        this.f32380g = list2;
        this.f32381h = z;
        this.f32382i = str4;
        this.f32383j = str5;
        this.f32384k = z2;
        this.f32385l = z3;
        this.f32386m = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f32375a, cVar.f32375a) && Intrinsics.e(this.b, cVar.b) && this.f32376c == cVar.f32376c && this.f32377d == cVar.f32377d && Intrinsics.e(this.f32378e, cVar.f32378e) && Intrinsics.e(this.f32379f, cVar.f32379f) && Intrinsics.e(this.f32380g, cVar.f32380g) && this.f32381h == cVar.f32381h && Intrinsics.e(this.f32382i, cVar.f32382i) && Intrinsics.e(this.f32383j, cVar.f32383j) && this.f32384k == cVar.f32384k && this.f32385l == cVar.f32385l && this.f32386m == cVar.f32386m;
    }

    public final int hashCode() {
        int iB = w.b(this.f32375a.hashCode() * 31, 31, this.b);
        TextColor textColor = this.f32376c;
        int iHashCode = (iB + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextColor textColor2 = this.f32377d;
        int iHashCode2 = (iHashCode + (textColor2 == null ? 0 : textColor2.hashCode())) * 31;
        String str = this.f32378e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.f32379f;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f32380g;
        int iC = w.c((iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31, 31, this.f32381h);
        String str2 = this.f32382i;
        int iHashCode5 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f32383j;
        return Boolean.hashCode(this.f32386m) + w.c(w.c((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f32384k), 31, this.f32385l);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SwipeSliderDataModel(ctaText=", this.f32375a, ", subText=", this.b, ", ctaTextColor=");
        x0.B(sbW, this.f32376c, ", subTextColor=", this.f32377d, ", dragIconImageId=");
        androidx.activity.a.A(sbW, this.f32378e, ", ctaBgColors=", this.f32379f, ", widgetBgColors=");
        sbW.append(this.f32380g);
        sbW.append(", isStatic=");
        sbW.append(this.f32381h);
        sbW.append(", adjoiningTextIcon=");
        androidx.compose.ui.unit.a.z(sbW, this.f32382i, ", adjoiningText=", this.f32383j, ", showSeparator=");
        com.airbnb.lottie.compose.a.A(sbW, this.f32384k, ", isDineCashStore=", this.f32385l, ", isDisabled=");
        return w.q(sbW, this.f32386m, ")");
    }
}
