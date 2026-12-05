package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57872a;
    public final boolean b;

    public x(String str, boolean z) {
        this.f57872a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.f57872a, xVar.f57872a) && this.b == xVar.b;
    }

    public final int hashCode() {
        String str = this.f57872a;
        return (((Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 961)) * 31) + 1208185313) * 961;
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("LaunchMenuFromId(restId=", this.f57872a, ", restUuid=null, isSld=", this.b, ", referrer=ux4-home-page, source=null, meta=null)");
    }
}
