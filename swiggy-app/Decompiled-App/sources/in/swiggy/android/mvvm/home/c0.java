package in.swiggy.android.mvvm.home;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57561a;
    public final boolean b;

    public c0(String str, boolean z) {
        this.f57561a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f57561a.equals(c0Var.f57561a) && this.b == c0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f57561a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("LaunchWebAssetDownloader(networkType=", this.f57561a, ", fromPageSkeleton=", this.b, ")");
    }
}
