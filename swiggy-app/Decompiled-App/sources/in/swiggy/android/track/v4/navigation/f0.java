package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66864a;

    public f0(String str) {
        this.f66864a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && this.f66864a.equals(((f0) obj).f66864a);
    }

    public final int hashCode() {
        return this.f66864a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ShowCustomSnackBar(message=", this.f66864a, ")");
    }
}
