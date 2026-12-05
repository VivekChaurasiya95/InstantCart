package in.swiggy.address.searchLocation.service.shareAddress.state;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28557a;

    public c(String str) {
        this.f28557a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f28557a.equals(((c) obj).f28557a);
    }

    public final int hashCode() {
        return this.f28557a.hashCode();
    }

    public final String toString() {
        return w.D("ShareAddress(message=", this.f28557a, ")");
    }
}
