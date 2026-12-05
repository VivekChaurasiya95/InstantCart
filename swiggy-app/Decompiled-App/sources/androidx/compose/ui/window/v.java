package androidx.compose.ui.window;

import androidx.compose.runtime.x;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8859a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8864g;

    public v(boolean z, boolean z2, boolean z3, SecureFlagPolicy secureFlagPolicy, boolean z4, boolean z5) {
        x xVar = f.f8832a;
        int i2 = !z ? 262152 : 262144;
        i2 = secureFlagPolicy == SecureFlagPolicy.SecureOn ? i2 | 8192 : i2;
        i2 = z4 ? i2 : i2 | 512;
        boolean z6 = secureFlagPolicy == SecureFlagPolicy.Inherit;
        this.f8859a = i2;
        this.b = z6;
        this.f8860c = z2;
        this.f8861d = z3;
        this.f8862e = true;
        this.f8863f = z5;
        this.f8864g = 1002;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f8859a == vVar.f8859a && this.b == vVar.b && this.f8860c == vVar.f8860c && this.f8861d == vVar.f8861d && this.f8862e == vVar.f8862e && this.f8863f == vVar.f8863f && this.f8864g == vVar.f8864g;
    }

    public final int hashCode() {
        return (defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(this.f8859a * 31, 31, this.b), 31, this.f8860c), 31, this.f8861d), 31, this.f8862e), 31, this.f8863f) + this.f8864g) * 31;
    }

    public v(int i2) {
        this((i2 & 1) == 0, true, true, SecureFlagPolicy.Inherit, (i2 & 8) != 0, false);
    }

    public v(int i2, boolean z, boolean z2, boolean z3) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? true : z2, (i2 & 4) != 0 ? true : z3, SecureFlagPolicy.Inherit, (i2 & 8) != 0, false);
    }
}
