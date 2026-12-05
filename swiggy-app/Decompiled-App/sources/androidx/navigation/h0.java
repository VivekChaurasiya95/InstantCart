package androidx.navigation;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10984a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10991i;

    public h0(boolean z, boolean z2, int i2, boolean z3, boolean z4, int i3, int i4, int i5, int i6) {
        this.f10984a = z;
        this.b = z2;
        this.f10985c = i2;
        this.f10986d = z3;
        this.f10987e = z4;
        this.f10988f = i3;
        this.f10989g = i4;
        this.f10990h = i5;
        this.f10991i = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f10984a == h0Var.f10984a && this.b == h0Var.b && this.f10985c == h0Var.f10985c && this.f10986d == h0Var.f10986d && this.f10987e == h0Var.f10987e && this.f10988f == h0Var.f10988f && this.f10989g == h0Var.f10989g && this.f10990h == h0Var.f10990h && this.f10991i == h0Var.f10991i;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f10984a ? 1 : 0) * 31) + (this.b ? 1 : 0)) * 31) + this.f10985c) * 923521) + (this.f10986d ? 1 : 0)) * 31) + (this.f10987e ? 1 : 0)) * 31) + this.f10988f) * 31) + this.f10989g) * 31) + this.f10990h) * 31) + this.f10991i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(h0.class.getSimpleName());
        sb.append("(");
        if (this.f10984a) {
            sb.append("launchSingleTop ");
        }
        if (this.b) {
            sb.append("restoreState ");
        }
        int i2 = this.f10991i;
        int i3 = this.f10990h;
        int i4 = this.f10989g;
        int i5 = this.f10988f;
        if (i5 != -1 || i4 != -1 || i3 != -1 || i2 != -1) {
            sb.append("anim(enterAnim=0x");
            sb.append(Integer.toHexString(i5));
            sb.append(" exitAnim=0x");
            sb.append(Integer.toHexString(i4));
            sb.append(" popEnterAnim=0x");
            sb.append(Integer.toHexString(i3));
            sb.append(" popExitAnim=0x");
            sb.append(Integer.toHexString(i2));
            sb.append(")");
        }
        return sb.toString();
    }
}
