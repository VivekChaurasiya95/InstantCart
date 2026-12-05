package in.swiggy.address.searchLocation.sources.searchAddress.state;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28627a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28628c;

    public h(String str, String str2, String str3) {
        this.f28627a = str;
        this.b = str2;
        this.f28628c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f28627a, hVar.f28627a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f28628c, hVar.f28628c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(false) * 31;
        String str = this.f28627a;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.b;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28628c;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return l.v(w.w("ReturnResultToPinPage(pickCurrentLocation=false, placeId=", this.f28627a, ", placeAreaName=", this.b, ", searchedString="), this.f28628c, ")");
    }
}
