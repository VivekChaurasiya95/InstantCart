package androidx.compose.ui.unit;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f8733e = new l(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8734a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8736d;

    public l(int i2, int i3, int i4, int i5) {
        this.f8734a = i2;
        this.b = i3;
        this.f8735c = i4;
        this.f8736d = i5;
    }

    public final int a() {
        return this.f8736d - this.b;
    }

    public final long b() {
        return (((long) this.f8734a) << 32) | (((long) this.b) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f8734a == lVar.f8734a && this.b == lVar.b && this.f8735c == lVar.f8735c && this.f8736d == lVar.f8736d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8736d) + androidx.camera.camera2.internal.l.b(this.f8735c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f8734a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.f8734a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.f8735c);
        sb.append(", ");
        return w.o(sb, this.f8736d, ')');
    }
}
