package in.swiggy.android.commonapp.search.compose.suggestion;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31803a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31804c;

    public u(int i2, int i3, int i4) {
        this.f31803a = i2;
        this.b = i3;
        this.f31804c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f31803a == uVar.f31803a && this.b == uVar.b && this.f31804c == uVar.f31804c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31804c) + androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f31803a) * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(defpackage.w.u("Content(illustrationResId=", ", titleResId=", this.f31803a, this.b, ", descriptionResId="), this.f31804c, ")");
    }
}
