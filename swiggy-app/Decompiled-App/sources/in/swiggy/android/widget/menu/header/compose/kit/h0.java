package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f75529a;
    public final String b;

    public h0(boolean z, String str) {
        this.f75529a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f75529a == h0Var.f75529a && this.b.equals(h0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f75529a) * 31);
    }

    public final String toString() {
        return com.appsflyer.internal.k.h("Inactive(showFtue=", ", ftueImageId=", this.b, this.f75529a, ")");
    }
}
