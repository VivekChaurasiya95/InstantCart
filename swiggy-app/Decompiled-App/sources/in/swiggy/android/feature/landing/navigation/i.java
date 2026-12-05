package in.swiggy.android.feature.landing.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.collection.model.g f49276a;
    public final in.swiggy.android.feature.home.b b;

    public i(in.swiggy.android.tejas.feature.listing.collection.model.g gVar, in.swiggy.android.feature.home.b bVar) {
        gVar.getClass();
        this.f49276a = gVar;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return Intrinsics.e(this.f49276a, iVar.f49276a) && this.b == iVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f49276a.hashCode() * 31);
    }

    public final String toString() {
        return "HandleBottomGenericButtonView(stickyBottomButton=" + this.f49276a + ", handleCta=" + this.b + ")";
    }
}
