package in.swiggy.address.searchLocation.service.navigation;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28528a;

    public n(String str) {
        this.f28528a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && this.f28528a.equals(((n) obj).f28528a);
    }

    public final int hashCode() {
        return this.f28528a.hashCode();
    }

    public final String toString() {
        return w.D("ShareAddress(message=", this.f28528a, ")");
    }
}
