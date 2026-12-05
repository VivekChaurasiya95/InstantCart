package in.swiggy.address.v5.ui.errorDialog.data;

import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29038a;
    public final SearchedLocationUiDataConfiguration b;

    public e(String str, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration) {
        this.f29038a = str;
        this.b = searchedLocationUiDataConfiguration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f29038a.equals(eVar.f29038a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f29038a.hashCode() * 31;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.b;
        return iHashCode + (searchedLocationUiDataConfiguration == null ? 0 : searchedLocationUiDataConfiguration.hashCode());
    }

    public final String toString() {
        return "RETRY_PLACE_ID_RG_CALL(placeId=" + this.f29038a + ", searchedLocationData=" + this.b + ")";
    }
}
