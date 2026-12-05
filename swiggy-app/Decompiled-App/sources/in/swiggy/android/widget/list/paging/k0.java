package in.swiggy.android.widget.list.paging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f74689a;
    public final boolean b;

    public k0(kotlinx.collections.immutable.b bVar, boolean z) {
        bVar.getClass();
        this.f74689a = bVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.e(this.f74689a, k0Var.f74689a) && this.b == k0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f74689a.hashCode() * 31);
    }

    public final String toString() {
        return "WidgetPagingUpdate(items=" + this.f74689a + ", shouldAutoAppend=" + this.b + ")";
    }
}
