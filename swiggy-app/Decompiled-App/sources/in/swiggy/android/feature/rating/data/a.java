package in.swiggy.android.feature.rating.data;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49902a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f49905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f49906f;

    public a(String str, String str2, String str3, String str4, Float f2, List list) {
        str.getClass();
        str3.getClass();
        this.f49902a = str;
        this.b = str2;
        this.f49903c = str3;
        this.f49904d = str4;
        this.f49905e = f2;
        this.f49906f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f49902a, aVar.f49902a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f49903c, aVar.f49903c) && Intrinsics.e(this.f49904d, aVar.f49904d) && Intrinsics.e(this.f49905e, aVar.f49905e) && Intrinsics.e(this.f49906f, aVar.f49906f);
    }

    public final int hashCode() {
        int iHashCode = this.f49902a.hashCode() * 31;
        String str = this.b;
        int iB = w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 961, 31, this.f49903c);
        String str2 = this.f49904d;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f2 = this.f49905e;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        List list = this.f49906f;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DeliveryRatingData(id=", this.f49902a, ", deliveryTitle=", this.b, ", deliveryPartnerName=, orderId=");
        androidx.compose.ui.unit.a.z(sbW, this.f49903c, ", deliveryPartnerImage=", this.f49904d, ", rating=");
        sbW.append(this.f49905e);
        sbW.append(", dispositions=");
        sbW.append(this.f49906f);
        sbW.append(")");
        return sbW.toString();
    }
}
