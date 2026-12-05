package in.swiggy.android.feature.dynamicAppIcon;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48641a;

    public h(String str) {
        this.f48641a = str;
    }

    @Override // in.swiggy.android.feature.dynamicAppIcon.k
    public final String a() {
        return "dowork_retry";
    }

    @Override // in.swiggy.android.feature.dynamicAppIcon.k
    public final String b() {
        return this.f48641a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f48641a.equals(((h) obj).f48641a);
    }

    public final int hashCode() {
        return this.f48641a.hashCode();
    }

    public final String toString() {
        return w.D("Retry(reason=", this.f48641a, ")");
    }
}
