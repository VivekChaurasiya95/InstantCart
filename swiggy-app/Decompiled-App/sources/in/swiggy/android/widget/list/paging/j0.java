package in.swiggy.android.widget.list.paging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f74687a;
    public final kotlinx.collections.immutable.b b;

    public j0(s sVar, kotlinx.collections.immutable.b bVar) {
        bVar.getClass();
        this.f74687a = sVar;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f74687a.equals(j0Var.f74687a) && Intrinsics.e(this.b, j0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f74687a.hashCode() * 31);
    }

    public final String toString() {
        return "WidgetPagingLoad(params=" + this.f74687a + ", items=" + this.b + ")";
    }
}
