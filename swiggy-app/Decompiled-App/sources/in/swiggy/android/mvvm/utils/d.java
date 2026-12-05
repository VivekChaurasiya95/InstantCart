package in.swiggy.android.mvvm.utils;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57952a;
    public final int b;

    public d(int i2, int i3) {
        this.f57952a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f57952a == dVar.f57952a && this.b == dVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f57952a) * 31);
    }

    public final String toString() {
        return w.l("GradientColor(color=", ", alpha=", this.f57952a, this.b, ")");
    }
}
