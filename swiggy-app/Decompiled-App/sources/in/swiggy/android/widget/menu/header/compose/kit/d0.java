package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75499a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f75501d;

    public d0(String str, String str2, String str3, boolean z) {
        this.f75499a = str;
        this.b = str2;
        this.f75500c = str3;
        this.f75501d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f75499a.equals(d0Var.f75499a) && this.b.equals(d0Var.b) && this.f75500c.equals(d0Var.f75500c) && this.f75501d == d0Var.f75501d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f75501d) + defpackage.w.b(defpackage.w.b(this.f75499a.hashCode() * 31, 31, this.b), 31, this.f75500c);
    }

    public final String toString() {
        return com.swiggy.assure.v1.x0.n(defpackage.w.w("MenuHeaderExclusivityCommsUiData(message=", this.f75499a, ", leadingIconId=", this.b, ", trailingIconId="), this.f75500c, ", isClickable=", this.f75501d, ")");
    }
}
