package in.swiggy.address.v5.ui;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends in.swiggy.android.swiggylynx.utils.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29199a;

    public n(String str) {
        this.f29199a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && this.f29199a.equals(((n) obj).f29199a);
    }

    public final int hashCode() {
        return this.f29199a.hashCode();
    }

    public final String toString() {
        return w.D("Custom(searchedData=", this.f29199a, ")");
    }
}
