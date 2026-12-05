package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3594a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3596d;

    public k1(int i2, int i3, int i4, int i5) {
        this.f3594a = i2;
        this.b = i3;
        this.f3595c = i4;
        this.f3596d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return this.f3594a == k1Var.f3594a && this.b == k1Var.b && this.f3595c == k1Var.f3595c && this.f3596d == k1Var.f3596d;
    }

    public final int hashCode() {
        return (((((this.f3594a * 31) + this.b) * 31) + this.f3595c) * 31) + this.f3596d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.f3594a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.f3595c);
        sb.append(", bottom=");
        return defpackage.w.o(sb, this.f3596d, ')');
    }
}
