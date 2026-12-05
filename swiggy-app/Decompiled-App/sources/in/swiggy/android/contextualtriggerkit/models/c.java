package in.swiggy.android.contextualtriggerkit.models;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39075a;

    public c(String str) {
        this.f39075a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f39075a.equals(((c) obj).f39075a);
    }

    public final int hashCode() {
        return this.f39075a.hashCode() * 31;
    }

    public final String toString() {
        return w.D("LaunchDeepLink(uri=", this.f39075a, ", meta=null)");
    }
}
