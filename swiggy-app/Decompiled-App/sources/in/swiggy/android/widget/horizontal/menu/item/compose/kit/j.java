package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73188a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Float f73193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f73194h;

    public j(String str, String str2, String str3, String str4, String str5, String str6, Float f2, Integer num) {
        this.f73188a = str;
        this.b = str2;
        this.f73189c = str3;
        this.f73190d = str4;
        this.f73191e = str5;
        this.f73192f = str6;
        this.f73193g = f2;
        this.f73194h = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f73188a, jVar.f73188a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f73189c, jVar.f73189c) && Intrinsics.e(this.f73190d, jVar.f73190d) && Intrinsics.e(this.f73191e, jVar.f73191e) && Intrinsics.e(this.f73192f, jVar.f73192f) && Intrinsics.e(this.f73193g, jVar.f73193g) && Intrinsics.e(this.f73194h, jVar.f73194h);
    }

    public final int hashCode() {
        String str = this.f73188a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f73189c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f73190d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f73191e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f73192f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Float f2 = this.f73193g;
        int iHashCode7 = (iHashCode6 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f73194h;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("HorizontalMenuItemOfferUiModel(id=", this.f73188a, ", title=", this.b, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f73189c, ", textColorToken=", this.f73190d, ", backgroundColorToken=");
        androidx.compose.ui.unit.a.z(sbW, this.f73191e, ", icon=", this.f73192f, ", aspectRatio=");
        sbW.append(this.f73193g);
        sbW.append(", position=");
        sbW.append(this.f73194h);
        sbW.append(")");
        return sbW.toString();
    }
}
