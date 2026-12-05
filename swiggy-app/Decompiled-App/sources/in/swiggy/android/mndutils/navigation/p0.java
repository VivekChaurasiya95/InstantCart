package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57352a;
    public final boolean b;

    public p0(String str, boolean z) {
        this.f57352a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Intrinsics.e(this.f57352a, p0Var.f57352a) && this.b == p0Var.b;
    }

    public final int hashCode() {
        String str = this.f57352a;
        return ((Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31)) * 31) + 2908512;
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("LaunchCollectionsActivity(collectionId=", this.f57352a, ", isCollectionV2=", this.b, ", referrer=carousel)");
    }
}
