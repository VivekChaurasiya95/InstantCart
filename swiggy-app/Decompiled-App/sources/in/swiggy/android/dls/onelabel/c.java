package in.swiggy.android.dls.onelabel;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45180a;

    public c(String str) {
        this.f45180a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f45180a.equals(((c) obj).f45180a);
    }

    public final int hashCode() {
        return this.f45180a.hashCode();
    }

    public final String toString() {
        return w.D("WithImageType(oneType=", this.f45180a, ")");
    }
}
