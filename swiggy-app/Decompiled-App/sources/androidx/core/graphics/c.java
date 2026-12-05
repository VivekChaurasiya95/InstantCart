package androidx.core.graphics;

import android.graphics.Insets;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f9750e = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9751a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9753d;

    public c(int i2, int i3, int i4, int i5) {
        this.f9751a = i2;
        this.b = i3;
        this.f9752c = i4;
        this.f9753d = i5;
    }

    public static c a(c cVar, c cVar2) {
        return c(Math.max(cVar.f9751a, cVar2.f9751a), Math.max(cVar.b, cVar2.b), Math.max(cVar.f9752c, cVar2.f9752c), Math.max(cVar.f9753d, cVar2.f9753d));
    }

    public static c b(c cVar, c cVar2) {
        return c(Math.min(cVar.f9751a, cVar2.f9751a), Math.min(cVar.b, cVar2.b), Math.min(cVar.f9752c, cVar2.f9752c), Math.min(cVar.f9753d, cVar2.f9753d));
    }

    public static c c(int i2, int i3, int i4, int i5) {
        return (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) ? f9750e : new c(i2, i3, i4, i5);
    }

    public static c d(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets e() {
        return androidx.compose.ui.graphics.b.f(this.f9751a, this.b, this.f9752c, this.f9753d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f9753d == cVar.f9753d && this.f9751a == cVar.f9751a && this.f9752c == cVar.f9752c && this.b == cVar.b;
    }

    public final int hashCode() {
        return (((((this.f9751a * 31) + this.b) * 31) + this.f9752c) * 31) + this.f9753d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f9751a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.f9752c);
        sb.append(", bottom=");
        return w.o(sb, this.f9753d, '}');
    }
}
