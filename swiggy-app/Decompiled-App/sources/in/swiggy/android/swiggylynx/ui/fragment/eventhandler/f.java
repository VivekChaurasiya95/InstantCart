package in.swiggy.android.swiggylynx.ui.fragment.eventhandler;

import in.swiggy.android.referral.y;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f65968a;

    public f(y yVar) {
        this.f65968a = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f65968a == ((f) obj).f65968a;
    }

    public final int hashCode() {
        return this.f65968a.hashCode() + (Boolean.hashCode(false) * 31);
    }

    public final String toString() {
        return "ShowGenericLoader(showGenericLoader=false, callback=" + this.f65968a + ")";
    }
}
