package in.swiggy.dls.im.componentkit.items;

/* JADX INFO: loaded from: classes8.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84195a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f84198e;

    public x0(String str, String str2, String str3, boolean z, boolean z2) {
        this.f84195a = str;
        this.b = str2;
        this.f84196c = z;
        this.f84197d = str3;
        this.f84198e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f84195a.equals(x0Var.f84195a) && this.b.equals(x0Var.b) && this.f84196c == x0Var.f84196c && this.f84197d.equals(x0Var.f84197d) && this.f84198e == x0Var.f84198e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f84198e) + defpackage.w.b(defpackage.w.c(defpackage.w.b(this.f84195a.hashCode() * 31, 31, this.b), 31, this.f84196c), 31, this.f84197d);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SiblingItemInfo(title=", this.f84195a, ", offerText=", this.b, ", isInStock=");
        androidx.compose.ui.unit.a.B(sbW, this.f84196c, ", shortDescription=", this.f84197d, ", inventoryTextPresent=");
        return defpackage.w.q(sbW, this.f84198e, ")");
    }
}
