package in.swiggy.android.mxn_common.interfaces;

import defpackage.w;
import in.swiggy.android.commonsui.rv.i;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60171a;
    public final int b;

    public b(int i2, int i3) {
        this.f60171a = i2;
        this.b = i3;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.f60171a;
    }

    public final boolean c() {
        return this.f60171a > 0 && this.b > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f60171a == bVar.f60171a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f60171a) * 31);
    }

    public final String toString() {
        return w.l("AsyncData(width=", ", height=", this.f60171a, this.b, ")");
    }
}
