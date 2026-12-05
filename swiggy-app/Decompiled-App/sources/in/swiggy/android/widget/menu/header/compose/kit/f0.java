package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75520a;
    public final boolean b;

    public f0(String str, boolean z) {
        this.f75520a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f75520a.equals(f0Var.f75520a) && this.b == f0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f75520a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("Active(title=", this.f75520a, ", isHost=", this.b, ")");
    }
}
