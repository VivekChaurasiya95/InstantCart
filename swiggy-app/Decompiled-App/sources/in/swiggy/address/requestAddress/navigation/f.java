package in.swiggy.address.requestAddress.navigation;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28403a;

    public f(String str) {
        this.f28403a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f28403a.equals(((f) obj).f28403a);
    }

    public final int hashCode() {
        return this.f28403a.hashCode();
    }

    public final String toString() {
        return w.D("ShareAddress(message=", this.f28403a, ")");
    }
}
