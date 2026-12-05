package in.swiggy.android.reels.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.f f62475a;

    public j(in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar) {
        fVar.getClass();
        this.f62475a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.f62475a, ((j) obj).f62475a);
    }

    public final int hashCode() {
        return this.f62475a.hashCode();
    }

    public final String toString() {
        return "ShowPopUpWidget(widget=" + this.f62475a + ")";
    }
}
