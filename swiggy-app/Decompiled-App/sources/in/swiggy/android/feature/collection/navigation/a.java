package in.swiggy.android.feature.collection.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.f f48089a;

    public a(in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar) {
        fVar.getClass();
        this.f48089a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f48089a, ((a) obj).f48089a);
    }

    public final int hashCode() {
        return this.f48089a.hashCode();
    }

    public final String toString() {
        return "AddDynamicWidgetFragment(homePopUpWidget=" + this.f48089a + ")";
    }
}
