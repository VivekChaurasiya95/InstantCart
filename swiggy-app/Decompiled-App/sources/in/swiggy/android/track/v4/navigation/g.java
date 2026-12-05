package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a f66866a;

    public g(in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar) {
        aVar.getClass();
        this.f66866a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f66866a, ((g) obj).f66866a);
    }

    public final int hashCode() {
        return this.f66866a.hashCode();
    }

    public final String toString() {
        return "AddBottomMediaSheet(bottomMediaSheet=" + this.f66866a + ")";
    }
}
