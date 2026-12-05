package in.swiggy.android.listingkit.rvactions;

import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.feature.relevance.model.MenuToggleIdentifier;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.listingkit.actions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuToggleIdentifier f55455a;
    public final Relevance b;

    public a(MenuToggleIdentifier menuToggleIdentifier, Relevance relevance) {
        menuToggleIdentifier.getClass();
        this.f55455a = menuToggleIdentifier;
        this.b = relevance;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f55455a == aVar.f55455a && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f55455a.hashCode() * 31;
        Relevance relevance = this.b;
        return iHashCode + (relevance == null ? 0 : relevance.hashCode());
    }

    public final String toString() {
        return "MenuFilterToggleAction(identifier=" + this.f55455a + ", relevance=" + this.b + ")";
    }
}
