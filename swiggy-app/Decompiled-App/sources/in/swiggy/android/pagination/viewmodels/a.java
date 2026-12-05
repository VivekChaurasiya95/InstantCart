package in.swiggy.android.pagination.viewmodels;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.landingkit.viewmodels.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61619a;
    public final int b;

    public a(int i2, int i3) {
        this.f61619a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f61619a == aVar.f61619a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f61619a) * 31);
    }

    public final String toString() {
        return w.l("DividerViewModel(heightRes=", ", colorRes=", this.f61619a, this.b, ")");
    }
}
