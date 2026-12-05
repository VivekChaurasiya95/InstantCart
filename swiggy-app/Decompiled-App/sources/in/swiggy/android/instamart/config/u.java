package in.swiggy.android.instamart.config;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f53447a;
    public final String b;

    public u(v vVar, String str) {
        this.f53447a = vVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f53447a.equals(uVar.f53447a) && Intrinsics.e(this.b, uVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f53447a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ReelsShimmerAssets(spec=" + this.f53447a + ", url=" + this.b + ")";
    }
}
