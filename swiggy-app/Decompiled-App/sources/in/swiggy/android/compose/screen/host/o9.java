package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class o9 implements r9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35330a;

    public o9(String str) {
        this.f35330a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o9) && this.f35330a.equals(((o9) obj).f35330a);
    }

    public final int hashCode() {
        return this.f35330a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("MinimumOrderValue(message=", this.f35330a, ")");
    }
}
