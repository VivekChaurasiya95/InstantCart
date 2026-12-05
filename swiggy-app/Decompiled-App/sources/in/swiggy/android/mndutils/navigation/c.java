package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a f57237a;

    public c(in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar) {
        aVar.getClass();
        this.f57237a = aVar;
    }

    public final in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a a() {
        return this.f57237a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f57237a, ((c) obj).f57237a);
    }

    public final int hashCode() {
        return this.f57237a.hashCode();
    }

    public final String toString() {
        return "AddBottomMediaSheet(bottomMediaSheet=" + this.f57237a + ")";
    }
}
