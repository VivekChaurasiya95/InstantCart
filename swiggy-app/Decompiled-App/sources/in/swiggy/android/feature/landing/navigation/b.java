package in.swiggy.android.feature.landing.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.f f49267a;

    public b(in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar) {
        fVar.getClass();
        this.f49267a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f49267a, ((b) obj).f49267a);
    }

    public final int hashCode() {
        return this.f49267a.hashCode();
    }

    public final String toString() {
        return "AddDynamicWidgetFragment(homePopUpWidget=" + this.f49267a + ")";
    }
}
