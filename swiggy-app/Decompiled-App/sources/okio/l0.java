package okio;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f88890a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f88891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f88892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f88893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l0 f88894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l0 f88895g;

    public l0(byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        bArr.getClass();
        this.f88890a = bArr;
        this.b = i2;
        this.f88891c = i3;
        this.f88892d = z;
        this.f88893e = z2;
    }

    public final l0 a() {
        l0 l0Var = this.f88894f;
        if (l0Var == this) {
            l0Var = null;
        }
        l0 l0Var2 = this.f88895g;
        l0Var2.getClass();
        l0Var2.f88894f = this.f88894f;
        l0 l0Var3 = this.f88894f;
        l0Var3.getClass();
        l0Var3.f88895g = this.f88895g;
        this.f88894f = null;
        this.f88895g = null;
        return l0Var;
    }

    public final void b(l0 l0Var) {
        l0Var.getClass();
        l0Var.f88895g = this;
        l0Var.f88894f = this.f88894f;
        l0 l0Var2 = this.f88894f;
        l0Var2.getClass();
        l0Var2.f88895g = l0Var;
        this.f88894f = l0Var;
    }

    public final l0 c() {
        this.f88892d = true;
        return new l0(this.f88890a, this.b, this.f88891c, true, false);
    }

    public final void d(l0 l0Var, int i2) {
        l0Var.getClass();
        byte[] bArr = l0Var.f88890a;
        if (!l0Var.f88893e) {
            defpackage.e.f("only owner can write");
            return;
        }
        int i3 = l0Var.f88891c;
        int i4 = i3 + i2;
        if (i4 > 8192) {
            if (l0Var.f88892d) {
                kotlinx.io.a.w();
                return;
            }
            int i5 = l0Var.b;
            if (i4 - i5 > 8192) {
                kotlinx.io.a.w();
                return;
            } else {
                kotlin.collections.u.f(bArr, 0, i5, i3, bArr);
                l0Var.f88891c -= l0Var.b;
                l0Var.b = 0;
            }
        }
        int i6 = l0Var.f88891c;
        int i7 = this.b;
        kotlin.collections.u.f(this.f88890a, i6, i7, i7 + i2, bArr);
        l0Var.f88891c += i2;
        this.b += i2;
    }

    public l0() {
        this.f88890a = new byte[8192];
        this.f88893e = true;
        this.f88892d = false;
    }
}
