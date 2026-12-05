package in.swiggy.android.listingkit.rvactions;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.listingkit.actions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55458a;

    public d(String str) {
        this.f55458a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f55458a.equals(((d) obj).f55458a);
    }

    public final int hashCode() {
        return this.f55458a.hashCode();
    }

    public final String toString() {
        return w.D("SmoothScrollToCategory(title=", this.f55458a, ")");
    }
}
