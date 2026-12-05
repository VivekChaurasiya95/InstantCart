package androidx.compose.foundation.lazy.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4039a;
    public final int b;

    public p(int i2, int i3) {
        this.f4039a = i2;
        this.b = i3;
        if (!(i2 >= 0)) {
            androidx.compose.foundation.internal.a.a("negative start index");
        }
        if (i3 >= i2) {
            return;
        }
        androidx.compose.foundation.internal.a.a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f4039a == pVar.f4039a && this.b == pVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f4039a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.f4039a);
        sb.append(", end=");
        return defpackage.w.o(sb, this.b, ')');
    }
}
