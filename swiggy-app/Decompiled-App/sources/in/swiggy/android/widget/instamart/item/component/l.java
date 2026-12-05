package in.swiggy.android.widget.instamart.item.component;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.addbutton.g f73975a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f73980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f73981h;

    public l(in.swiggy.android.dls.addbutton.g gVar, String str, String str2, String str3, String str4, String str5, String str6, Float f2) {
        gVar.getClass();
        this.f73975a = gVar;
        this.b = str;
        this.f73976c = str2;
        this.f73977d = str3;
        this.f73978e = str4;
        this.f73979f = str5;
        this.f73980g = str6;
        this.f73981h = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f73975a, lVar.f73975a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f73976c, lVar.f73976c) && Intrinsics.e(this.f73977d, lVar.f73977d) && Intrinsics.e(this.f73978e, lVar.f73978e) && Intrinsics.e(this.f73979f, lVar.f73979f) && Intrinsics.e(this.f73980g, lVar.f73980g) && Intrinsics.e(this.f73981h, lVar.f73981h);
    }

    public final int hashCode() {
        int iHashCode = this.f73975a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f73976c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f73977d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f73978e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f73979f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f73980g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Float f2 = this.f73981h;
        return iHashCode7 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FestiveAddButtonDataModel(baseDataModel=");
        sb.append(this.f73975a);
        sb.append(", borderColor=");
        sb.append(this.b);
        sb.append(", backgroundColor=");
        androidx.compose.ui.unit.a.z(sb, this.f73976c, ", plusIconColor=", this.f73977d, ", minusIconColor=");
        androidx.compose.ui.unit.a.z(sb, this.f73978e, ", textColor=", this.f73979f, ", ctaColor=");
        sb.append(this.f73980g);
        sb.append(", ctaCornerRadius=");
        sb.append(this.f73981h);
        sb.append(")");
        return sb.toString();
    }
}
