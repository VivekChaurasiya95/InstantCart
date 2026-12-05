package in.swiggy.android.widget.list.paging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f74679a;
    public final z b;

    public /* synthetic */ h() {
        this(new y(false), new y(true));
    }

    public static h a(h hVar, w wVar, z zVar, int i2) {
        z zVar2 = wVar;
        if ((i2 & 1) != 0) {
            zVar2 = hVar.f74679a;
        }
        if ((i2 & 2) != 0) {
            zVar = hVar.b;
        }
        hVar.getClass();
        zVar2.getClass();
        zVar.getClass();
        return new h(zVar2, zVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f74679a, hVar.f74679a) && Intrinsics.e(this.b, hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f74679a.hashCode() * 31);
    }

    public final String toString() {
        return "WidgetCombinedLoadStates(refresh=" + this.f74679a + ", append=" + this.b + ")";
    }

    public h(z zVar, z zVar2) {
        this.f74679a = zVar;
        this.b = zVar2;
    }
}
