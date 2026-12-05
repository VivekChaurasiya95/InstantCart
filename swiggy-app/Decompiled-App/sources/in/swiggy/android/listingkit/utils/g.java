package in.swiggy.android.listingkit.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55477a;
    public final InstamartAssetExtensionReporter$AssetType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55479d;

    public g(String str, InstamartAssetExtensionReporter$AssetType instamartAssetExtensionReporter$AssetType, String str2, String str3) {
        instamartAssetExtensionReporter$AssetType.getClass();
        this.f55477a = str;
        this.b = instamartAssetExtensionReporter$AssetType;
        this.f55478c = str2;
        this.f55479d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f55477a, gVar.f55477a) && this.b == gVar.b && Intrinsics.e(this.f55478c, gVar.f55478c) && Intrinsics.e(this.f55479d, gVar.f55479d);
    }

    public final int hashCode() {
        String str = this.f55477a;
        int iHashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.f55478c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f55479d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Asset(id=");
        sb.append(this.f55477a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", bannerId=");
        return androidx.camera.camera2.internal.l.w(sb, this.f55478c, ", slot=", this.f55479d, ")");
    }
}
