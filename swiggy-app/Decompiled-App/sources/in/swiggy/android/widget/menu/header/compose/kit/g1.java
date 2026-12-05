package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75526a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f75527c;

    public g1(String str, String str2, kotlinx.coroutines.flow.e0 e0Var) {
        this.f75526a = str;
        this.b = str2;
        this.f75527c = e0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g1) {
            g1 g1Var = (g1) obj;
            return this.f75526a.equals(g1Var.f75526a) && this.b.equals(g1Var.b) && this.f75527c == g1Var.f75527c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f75527c.hashCode() + defpackage.w.b(this.f75526a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuHeaderOfferUiData(title=", this.f75526a, ", logoId=", this.b, ", details=");
        sbW.append(this.f75527c);
        sbW.append(")");
        return sbW.toString();
    }
}
