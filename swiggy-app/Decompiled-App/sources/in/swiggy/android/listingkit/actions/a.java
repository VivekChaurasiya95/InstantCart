package in.swiggy.android.listingkit.actions;

import in.swiggy.android.feature.explicitSignals.viewmodels.h;
import in.swiggy.android.tejas.feature.menu.explicitsignals.d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f55412a;

    public a(d dVar) {
        dVar.getClass();
        this.f55412a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f55412a, ((a) obj).f55412a);
    }

    public final int hashCode() {
        return this.f55412a.hashCode();
    }

    public final String toString() {
        return "Hide(postableMarkDislike=" + this.f55412a + ")";
    }
}
