package in.swiggy.android.feature.collection.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.collection.model.g f48094a;
    public final in.swiggy.android.feature.collection.q b;

    public f(in.swiggy.android.tejas.feature.listing.collection.model.g gVar, in.swiggy.android.feature.collection.q qVar) {
        gVar.getClass();
        this.f48094a = gVar;
        this.b = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return Intrinsics.e(this.f48094a, fVar.f48094a) && this.b == fVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f48094a.hashCode() * 31);
    }

    public final String toString() {
        return "HandleBottomGenericButtonView(stickyBottomButton=" + this.f48094a + ", handleCta=" + this.b + ")";
    }
}
