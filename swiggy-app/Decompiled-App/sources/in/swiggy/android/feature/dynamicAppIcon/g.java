package in.swiggy.android.feature.dynamicAppIcon;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48640a;

    public g(String str) {
        this.f48640a = str;
    }

    @Override // in.swiggy.android.feature.dynamicAppIcon.k
    public final String a() {
        return "dowork_failure";
    }

    @Override // in.swiggy.android.feature.dynamicAppIcon.k
    public final String b() {
        return this.f48640a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f48640a.equals(((g) obj).f48640a);
    }

    public final int hashCode() {
        return this.f48640a.hashCode();
    }

    public final String toString() {
        return w.D("Failure(reason=", this.f48640a, ")");
    }
}
