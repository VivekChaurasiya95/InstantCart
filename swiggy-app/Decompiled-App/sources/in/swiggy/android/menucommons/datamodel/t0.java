package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56099a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56100c;

    public t0(String str, String str2, boolean z) {
        this.f56099a = str;
        this.b = str2;
        this.f56100c = z;
    }

    public final boolean a() {
        return this.f56100c;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f56099a.equals(t0Var.f56099a) && this.b.equals(t0Var.b) && this.f56100c == t0Var.f56100c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f56100c) + defpackage.w.b(this.f56099a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return defpackage.w.q(defpackage.w.w("ShowErrorState(hostName=", this.f56099a, ", message=", this.b, ", hasHostDeletedGroupCart="), this.f56100c, ")");
    }
}
