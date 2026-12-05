package in.swiggy.android.apputils.services.model;

import in.swiggy.android.menu.header.s;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f30390a;

    public a(s sVar) {
        this.f30390a = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f30390a.equals(((a) obj).f30390a);
    }

    public final int hashCode() {
        return Long.hashCode(-1L) + (this.f30390a.hashCode() * 31);
    }

    public final String toString() {
        return "AssetPreCacheRequest(asset=" + this.f30390a + ", ttlSeconds=-1)";
    }
}
