package in.swiggy.android.swiggylynx.ui.fragment.eventhandler;

import in.swiggy.android.referral.y;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f65963a;

    public a(y yVar) {
        this.f65963a = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f65963a == ((a) obj).f65963a;
    }

    public final int hashCode() {
        return this.f65963a.hashCode();
    }

    public final String toString() {
        return "ClearWebViews(onCleared=" + this.f65963a + ")";
    }
}
