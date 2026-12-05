package in.swiggy.android.feature.dynamicAppIcon;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48642a;

    public i(String str) {
        this.f48642a = str;
    }

    @Override // in.swiggy.android.feature.dynamicAppIcon.k
    public final String a() {
        return "dowork_skipped";
    }

    @Override // in.swiggy.android.feature.dynamicAppIcon.k
    public final String b() {
        return this.f48642a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f48642a.equals(((i) obj).f48642a);
    }

    public final int hashCode() {
        return this.f48642a.hashCode();
    }

    public final String toString() {
        return w.D("Skipped(reason=", this.f48642a, ")");
    }
}
