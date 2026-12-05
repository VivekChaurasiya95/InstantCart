package in.swiggy.android.dishkit;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43898a;

    public v(String str) {
        this.f43898a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && this.f43898a.equals(((v) obj).f43898a);
    }

    public final int hashCode() {
        return this.f43898a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchDeepLink(link=", this.f43898a, ")");
    }
}
