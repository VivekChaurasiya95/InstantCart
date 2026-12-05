package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends in.swiggy.android.widget.compose.kit.c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35957c = "collection-filter-loading-filler";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Intrinsics.e(this.f35957c, ((z) obj).f35957c);
    }

    public final int hashCode() {
        return this.f35957c.hashCode();
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f35957c;
    }

    public final String toString() {
        return defpackage.w.D("CollectionFilterLoadFillerUiItem(id=", this.f35957c, ")");
    }
}
