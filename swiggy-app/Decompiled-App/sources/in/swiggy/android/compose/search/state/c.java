package in.swiggy.android.compose.search.state;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.overlays.m f37504a;

    public c(in.swiggy.android.compose.search.result.overlays.m mVar) {
        mVar.getClass();
        this.f37504a = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f37504a, ((c) obj).f37504a);
    }

    public final int hashCode() {
        return this.f37504a.hashCode();
    }

    public final String toString() {
        return "CategoriesPopupHidden(popup=" + this.f37504a + ")";
    }
}
