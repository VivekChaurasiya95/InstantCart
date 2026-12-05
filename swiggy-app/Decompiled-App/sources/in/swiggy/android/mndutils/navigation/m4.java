package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class m4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57333a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f57334c;

    public m4(String str, int i2, boolean z, boolean z2) {
        str = (i2 & 2) != 0 ? "default" : str;
        z2 = (i2 & 4) != 0 ? false : z2;
        this.f57333a = z;
        this.b = str;
        this.f57334c = z2;
    }

    public final boolean a() {
        return this.f57334c;
    }

    public final boolean b() {
        return this.f57333a;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m4)) {
            return false;
        }
        m4 m4Var = (m4) obj;
        return this.f57333a == m4Var.f57333a && this.b.equals(m4Var.b) && this.f57334c == m4Var.f57334c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57334c) + defpackage.w.b(Boolean.hashCode(this.f57333a) * 31, 31, this.b);
    }

    public final String toString() {
        return defpackage.w.q(com.google.android.gms.internal.mlkit_genai_prompt.a.h("ToggleOverlays(show=", ", variant=", this.b, this.f57333a, ", forceVisible="), this.f57334c, ")");
    }
}
