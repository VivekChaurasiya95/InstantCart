package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73320a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Float f73325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f73326h;

    public j(String str, String str2, String str3, String str4, String str5, String str6, Float f2, Integer num) {
        this.f73320a = str;
        this.b = str2;
        this.f73321c = str3;
        this.f73322d = str4;
        this.f73323e = str5;
        this.f73324f = str6;
        this.f73325g = f2;
        this.f73326h = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f73320a, jVar.f73320a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f73321c, jVar.f73321c) && Intrinsics.e(this.f73322d, jVar.f73322d) && Intrinsics.e(this.f73323e, jVar.f73323e) && Intrinsics.e(this.f73324f, jVar.f73324f) && Intrinsics.e(this.f73325g, jVar.f73325g) && Intrinsics.e(this.f73326h, jVar.f73326h);
    }

    public final int hashCode() {
        String str = this.f73320a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f73321c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f73322d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f73323e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f73324f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Float f2 = this.f73325g;
        int iHashCode7 = (iHashCode6 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f73326h;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("HorizontalMenuItemV2OfferUiModel(id=", this.f73320a, ", title=", this.b, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f73321c, ", textColorToken=", this.f73322d, ", backgroundColorToken=");
        androidx.compose.ui.unit.a.z(sbW, this.f73323e, ", icon=", this.f73324f, ", aspectRatio=");
        sbW.append(this.f73325g);
        sbW.append(", position=");
        sbW.append(this.f73326h);
        sbW.append(")");
        return sbW.toString();
    }
}
