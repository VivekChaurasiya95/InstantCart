package in.swiggy.android.discovery.offer.halfcard;

import androidx.compose.runtime.y2;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42016a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f42020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f42021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y2 f42022h;

    public d(String str, String str2, String str3, String str4, String str5, List list, BusinessLine businessLine, y2 y2Var) {
        businessLine.getClass();
        y2Var.getClass();
        this.f42016a = str;
        this.b = str2;
        this.f42017c = str3;
        this.f42018d = str4;
        this.f42019e = str5;
        this.f42020f = list;
        this.f42021g = businessLine;
        this.f42022h = y2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f42016a, dVar.f42016a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f42017c, dVar.f42017c) && Intrinsics.e(this.f42018d, dVar.f42018d) && Intrinsics.e(this.f42019e, dVar.f42019e) && Intrinsics.e(this.f42020f, dVar.f42020f) && this.f42021g == dVar.f42021g && Intrinsics.e(this.f42022h, dVar.f42022h);
    }

    public final int hashCode() {
        String str = this.f42016a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f42017c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f42018d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f42019e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List list = this.f42020f;
        return this.f42022h.hashCode() + ((this.f42021g.hashCode() + ((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OfferHalfCardUiState(title=", this.f42016a, ", subtitle=", this.b, ", couponCode=");
        androidx.compose.ui.unit.a.z(sbW, this.f42017c, ", offerImageId=", this.f42018d, ", tncTitle=");
        androidx.activity.a.A(sbW, this.f42019e, ", tnc=", this.f42020f, ", businessLine=");
        sbW.append(this.f42021g);
        sbW.append(", copyState=");
        sbW.append(this.f42022h);
        sbW.append(")");
        return sbW.toString();
    }
}
