package androidx.compose.ui.window;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8842a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SecureFlagPolicy f8843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8847g;

    public m(int i2, boolean z, boolean z2) {
        z = (i2 & 1) != 0 ? true : z;
        z2 = (i2 & 2) != 0 ? true : z2;
        boolean z3 = (i2 & 4) != 0;
        SecureFlagPolicy secureFlagPolicy = SecureFlagPolicy.Inherit;
        this.f8842a = z;
        this.b = z2;
        this.f8843c = secureFlagPolicy;
        this.f8844d = z3;
        this.f8845e = true;
        this.f8846f = "";
        this.f8847g = 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f8842a == mVar.f8842a && this.b == mVar.b && this.f8843c == mVar.f8843c && this.f8844d == mVar.f8844d && this.f8845e == mVar.f8845e && this.f8847g == mVar.f8847g;
    }

    public final int hashCode() {
        return (defpackage.w.c(defpackage.w.c((this.f8843c.hashCode() + defpackage.w.c(Boolean.hashCode(this.f8842a) * 31, 31, this.b)) * 31, 31, this.f8844d), 31, this.f8845e) + this.f8847g) * 31;
    }
}
