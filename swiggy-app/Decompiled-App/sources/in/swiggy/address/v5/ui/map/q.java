package in.swiggy.address.v5.ui.map;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29197a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29198c;

    public q(int i2, boolean z, boolean z2) {
        this.f29197a = i2;
        this.b = z;
        this.f29198c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f29197a == qVar.f29197a && this.b == qVar.b && this.f29198c == qVar.f29198c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f29198c) + w.c(Integer.hashCode(this.f29197a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TowerListScrollSnapshot(firstVisibleItemIndex=");
        sb.append(this.f29197a);
        sb.append(", isScrollInProgress=");
        sb.append(this.b);
        sb.append(", isAutoScroll=");
        return w.q(sb, this.f29198c, ")");
    }
}
