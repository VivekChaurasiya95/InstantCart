package in.swiggy.android.search.navigation.tabs.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f63396a;
    public final kotlinx.collections.immutable.b b;

    public b(kotlinx.collections.immutable.b bVar, boolean z) {
        bVar.getClass();
        this.f63396a = z;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f63396a == bVar.f63396a && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f63396a) * 31);
    }

    public final String toString() {
        return "SearchTabsViewport(scrolling=" + this.f63396a + ", rawTabIds=" + this.b + ")";
    }
}
