package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class hf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f35018a;
    public final Relevance b;

    public hf(RestaurantEntity restaurantEntity, Relevance relevance) {
        restaurantEntity.getClass();
        this.f35018a = restaurantEntity;
        this.b = relevance;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf)) {
            return false;
        }
        hf hfVar = (hf) obj;
        return Intrinsics.e(this.f35018a, hfVar.f35018a) && Intrinsics.e(this.b, hfVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f35018a.hashCode() * 31;
        Relevance relevance = this.b;
        return iHashCode + (relevance == null ? 0 : relevance.hashCode());
    }

    public final String toString() {
        return "RestaurantContext(restaurantEntity=" + this.f35018a + ", relevance=" + this.b + ")";
    }
}
