package in.swiggy.dls.componentkit.menuitem;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f81106a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f81109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f81110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Float f81111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f81112h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f81106a, pVar.f81106a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f81107c, pVar.f81107c) && Intrinsics.e(this.f81108d, pVar.f81108d) && Intrinsics.e(this.f81109e, pVar.f81109e) && Intrinsics.e(this.f81110f, pVar.f81110f) && Intrinsics.e(this.f81111g, pVar.f81111g) && Intrinsics.e(this.f81112h, pVar.f81112h);
    }

    public final int hashCode() {
        String str = this.f81106a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f81107c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f81108d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f81109e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f81110f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Float f2 = this.f81111g;
        int iHashCode7 = (iHashCode6 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f81112h;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f81106a;
        String str2 = this.b;
        String str3 = this.f81107c;
        String str4 = this.f81108d;
        String str5 = this.f81109e;
        String str6 = this.f81110f;
        Float f2 = this.f81111g;
        Integer num = this.f81112h;
        StringBuilder sbW = defpackage.w.w("ItemLevelOfferTags(id=", str, ", title=", str2, ", subTitle=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", textColor=", str4, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", icon=", str6, ", aspectRatio=");
        sbW.append(f2);
        sbW.append(", position=");
        sbW.append(num);
        sbW.append(")");
        return sbW.toString();
    }
}
