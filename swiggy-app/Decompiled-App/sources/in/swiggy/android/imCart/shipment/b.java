package in.swiggy.android.imCart.shipment;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.im.feature.model.cartdata.MetaDetails;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52450a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ServiceabilityStatus f52451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MetaDetails f52452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52453e;

    public b(String str, String str2, ServiceabilityStatus serviceabilityStatus, MetaDetails metaDetails, String str3) {
        serviceabilityStatus.getClass();
        this.f52450a = str;
        this.b = str2;
        this.f52451c = serviceabilityStatus;
        this.f52452d = metaDetails;
        this.f52453e = str3;
    }

    public final MetaDetails a() {
        return this.f52452d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f52450a.equals(bVar.f52450a) && this.b.equals(bVar.b) && this.f52451c == bVar.f52451c && Intrinsics.e(this.f52452d, bVar.f52452d) && Intrinsics.e(this.f52453e, bVar.f52453e);
    }

    public final int hashCode() {
        int iHashCode = (this.f52451c.hashCode() + w.b(this.f52450a.hashCode() * 31, 31, this.b)) * 31;
        MetaDetails metaDetails = this.f52452d;
        int iHashCode2 = (iHashCode + (metaDetails == null ? 0 : metaDetails.hashCode())) * 31;
        String str = this.f52453e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ShipmentSla(slaWithUnit=", this.f52450a, ", slaIcon=", this.b, ", serviceabilityStatus=");
        sbW.append(this.f52451c);
        sbW.append(", meta=");
        sbW.append(this.f52452d);
        sbW.append(", storeId=");
        return l.v(sbW, this.f52453e, ")");
    }
}
