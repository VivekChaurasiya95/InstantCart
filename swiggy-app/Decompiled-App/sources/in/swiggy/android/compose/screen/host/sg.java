package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class sg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35588a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35589c;

    public sg(int i2, boolean z, boolean z2) {
        this.f35588a = i2;
        this.b = z;
        this.f35589c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sg)) {
            return false;
        }
        sg sgVar = (sg) obj;
        return this.f35588a == sgVar.f35588a && this.b == sgVar.b && this.f35589c == sgVar.f35589c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35589c) + defpackage.w.c(Integer.hashCode(this.f35588a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrimaryFilterRefreshPlan(successPrefixEndExclusive=");
        sb.append(this.f35588a);
        sb.append(", retainPrimaryFilter=");
        sb.append(this.b);
        sb.append(", replacePageFromTop=");
        return defpackage.w.q(sb, this.f35589c, ")");
    }
}
