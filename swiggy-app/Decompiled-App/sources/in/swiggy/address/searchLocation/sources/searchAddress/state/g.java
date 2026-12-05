package in.swiggy.address.searchLocation.sources.searchAddress.state;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28625a;
    public final SearchedLocationUiDataConfiguration b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28626c;

    public g(String str, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str2) {
        this.f28625a = str;
        this.b = searchedLocationUiDataConfiguration;
        this.f28626c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f28625a, gVar.f28625a) && this.b.equals(gVar.b) && Intrinsics.e(this.f28626c, gVar.f28626c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(false) * 31;
        String str = this.f28625a;
        int iHashCode2 = (this.b.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f28626c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RedirectToPinPageForSelection(pickCurrentLocation=false, googlePlaceId=");
        sb.append(this.f28625a);
        sb.append(", searchConfigDataConfiguration=");
        sb.append(this.b);
        sb.append(", searchedString=");
        return l.v(sb, this.f28626c, ")");
    }
}
