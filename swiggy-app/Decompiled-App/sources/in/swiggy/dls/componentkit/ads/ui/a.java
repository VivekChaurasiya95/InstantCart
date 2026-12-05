package in.swiggy.dls.componentkit.ads.ui;

import com.google.android.gms.ads.nativead.NativeAd;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeAd f79980a;

    public a(NativeAd nativeAd) {
        this.f79980a = nativeAd;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f79980a, ((a) obj).f79980a);
    }

    public final int hashCode() {
        NativeAd nativeAd = this.f79980a;
        if (nativeAd == null) {
            return 0;
        }
        return nativeAd.hashCode();
    }

    public final String toString() {
        return "NativeAdsDataModel(nativeAd=" + this.f79980a + ")";
    }
}
