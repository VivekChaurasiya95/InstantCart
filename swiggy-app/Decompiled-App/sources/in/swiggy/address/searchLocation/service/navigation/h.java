package in.swiggy.address.searchLocation.service.navigation;

import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28520a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SearchedLocationUiDataConfiguration f28521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28522d;

    public h(boolean z, String str, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str2) {
        this.f28520a = z;
        this.b = str;
        this.f28521c = searchedLocationUiDataConfiguration;
        this.f28522d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f28520a == hVar.f28520a && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f28521c, hVar.f28521c) && Intrinsics.e(this.f28522d, hVar.f28522d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f28520a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.f28521c;
        int iHashCode3 = (iHashCode2 + (searchedLocationUiDataConfiguration == null ? 0 : searchedLocationUiDataConfiguration.hashCode())) * 31;
        String str2 = this.f28522d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("RedirectToPinPageForSelection(pickCurrentLocation=", ", googlePlaceId=", this.b, this.f28520a, ", searchConfigDataConfiguration=");
        sbH.append(this.f28521c);
        sbH.append(", searchedString=");
        sbH.append(this.f28522d);
        sbH.append(")");
        return sbH.toString();
    }
}
