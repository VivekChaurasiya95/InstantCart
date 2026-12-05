package in.swiggy.address.searchLocation.service.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28525a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28527d;

    public k(String str, String str2, String str3, boolean z) {
        this.f28525a = z;
        this.b = str;
        this.f28526c = str2;
        this.f28527d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f28525a == kVar.f28525a && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f28526c, kVar.f28526c) && Intrinsics.e(this.f28527d, kVar.f28527d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f28525a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f28526c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28527d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(com.google.android.gms.internal.mlkit_genai_prompt.a.h("ReturnResultToPinPage(pickCurrentLocation=", ", placeId=", this.b, this.f28525a, ", placeAreaName="), this.f28526c, ", searchedString=", this.f28527d, ")");
    }
}
