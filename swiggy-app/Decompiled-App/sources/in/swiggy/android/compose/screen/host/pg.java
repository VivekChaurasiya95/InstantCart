package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class pg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35399a;

    public pg(String str) {
        this.f35399a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pg) && this.f35399a.equals(((pg) obj).f35399a);
    }

    public final int hashCode() {
        return this.f35399a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Open(sourceScreen=", this.f35399a, ")");
    }
}
