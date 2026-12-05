package in.swiggy.android.track.v4.data.mapwidget.model;

import com.google.android.gms.maps.model.LatLng;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66484a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LatLng f66485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CTA f66486d;

    public a(String str, String str2, LatLng latLng, CTA cta) {
        this.f66484a = str;
        this.b = str2;
        this.f66485c = latLng;
        this.f66486d = cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66484a, aVar.f66484a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f66485c, aVar.f66485c) && Intrinsics.e(this.f66486d, aVar.f66486d);
    }

    public final int hashCode() {
        String str = this.f66484a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LatLng latLng = this.f66485c;
        int iHashCode3 = (iHashCode2 + (latLng == null ? 0 : latLng.hashCode())) * 31;
        CTA cta = this.f66486d;
        return iHashCode3 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MapMarkerData(markerImageId=", this.f66484a, ", markerAnnotationText=", this.b, ", latLng=");
        sbW.append(this.f66485c);
        sbW.append(", cta=");
        sbW.append(this.f66486d);
        sbW.append(")");
        return sbW.toString();
    }
}
