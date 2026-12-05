package in.swiggy.android.imCart.models.discount;

import com.appsflyer.internal.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52398a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f52399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f52400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f52402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f52403g;

    public c(String str, Integer num, Integer num2, Boolean bool, String str2, Boolean bool2, Boolean bool3) {
        this.f52398a = str;
        this.b = num;
        this.f52399c = num2;
        this.f52400d = bool;
        this.f52401e = str2;
        this.f52402f = bool2;
        this.f52403g = bool3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f52398a, cVar.f52398a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f52399c, cVar.f52399c) && Intrinsics.e(this.f52400d, cVar.f52400d) && Intrinsics.e(this.f52401e, cVar.f52401e) && Intrinsics.e(this.f52402f, cVar.f52402f) && Intrinsics.e(this.f52403g, cVar.f52403g);
    }

    public final int hashCode() {
        String str = this.f52398a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f52399c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.f52400d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.f52401e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.f52402f;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f52403g;
        return iHashCode6 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = k.m("CouponLessOffer(text=", this.f52398a, ", progressiveBarPercentage=", ", timeout=", this.b);
        sbM.append(this.f52399c);
        sbM.append(", movCrossed=");
        sbM.append(this.f52400d);
        sbM.append(", icon=");
        k.B(sbM, this.f52401e, ", maxItemsReached=", this.f52402f, ", sampleItemsMaxAdded=");
        return k.j(sbM, this.f52403g, ")");
    }
}
