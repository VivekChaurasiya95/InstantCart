package in.swiggy.android.feature.address.reverseGeocode;

import androidx.appcompat.widget.a1;
import com.google.android.gms.maps.model.LatLng;
import defpackage.w;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f47647a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f47648c;

    public a(LatLng latLng, String str, List list) {
        this.f47647a = latLng;
        this.b = str;
        this.f47648c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f47647a.equals(aVar.f47647a) && this.b.equals(aVar.b) && this.f47648c.equals(aVar.f47648c);
    }

    public final int hashCode() {
        return this.f47648c.hashCode() + w.b(this.f47647a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecommendsMapUiConfig(latLng=");
        sb.append(this.f47647a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", bounds=");
        return a1.m(sb, this.f47648c, ")");
    }
}
