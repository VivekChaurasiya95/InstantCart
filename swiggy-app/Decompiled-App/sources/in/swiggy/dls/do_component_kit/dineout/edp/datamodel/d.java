package in.swiggy.dls.do_component_kit.dineout.edp.datamodel;

import androidx.camera.camera2.internal.l;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f82711a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82713d;

    public d(DoTextInfoV2 doTextInfoV2, String str, String str2, String str3) {
        this.f82711a = doTextInfoV2;
        this.b = str;
        this.f82712c = str2;
        this.f82713d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f82711a.equals(dVar.f82711a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f82712c, dVar.f82712c) && Intrinsics.e(this.f82713d, dVar.f82713d);
    }

    public final int hashCode() {
        int iHashCode = this.f82711a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f82712c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82713d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfferCoupon(code=");
        sb.append(this.f82711a);
        sb.append(", backgroundColor=");
        sb.append(this.b);
        sb.append(", logo=");
        return l.w(sb, this.f82712c, ", description=", this.f82713d, ")");
    }
}
