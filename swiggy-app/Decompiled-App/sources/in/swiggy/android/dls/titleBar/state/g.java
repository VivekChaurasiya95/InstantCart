package in.swiggy.android.dls.titleBar.state;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.grid.di.a f45298a;
    public final in.swiggy.android.discovery.b b;

    public /* synthetic */ g(p pVar, int i2) {
        this((i2 & 1) != 0 ? q.f45310a : pVar, c.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f45298a, gVar.f45298a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f45298a.hashCode() * 31);
    }

    public final String toString() {
        return "IconContainerState(startIcon=" + this.f45298a + ", endContainer=" + this.b + ")";
    }

    public g(in.swiggy.android.widget.instamart.grid.di.a aVar, in.swiggy.android.discovery.b bVar) {
        aVar.getClass();
        this.f45298a = aVar;
        this.b = bVar;
    }
}
