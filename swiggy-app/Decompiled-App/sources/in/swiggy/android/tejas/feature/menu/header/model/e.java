package in.swiggy.android.tejas.feature.menu.header.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final String backgroundColor;
    private final a chinInfo;
    private final a chinSecondary;
    private final in.swiggy.android.tejas.feature.menu.offer.model.a offers;

    @NotNull
    private final RestaurantEntity restaurantEntity;
    private final ViewType viewType;

    public e(RestaurantEntity restaurantEntity, in.swiggy.android.tejas.feature.menu.offer.model.a aVar, a aVar2, String str, a aVar3, ViewType viewType) {
        restaurantEntity.getClass();
        str.getClass();
        this.restaurantEntity = restaurantEntity;
        this.offers = aVar;
        this.chinInfo = aVar2;
        this.backgroundColor = str;
        this.chinSecondary = aVar3;
        this.viewType = viewType;
    }

    public final String a() {
        return this.backgroundColor;
    }

    public final a b() {
        return this.chinInfo;
    }

    public final a c() {
        return this.chinSecondary;
    }

    public final in.swiggy.android.tejas.feature.menu.offer.model.a d() {
        return this.offers;
    }

    public final RestaurantEntity e() {
        return this.restaurantEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.restaurantEntity, eVar.restaurantEntity) && Intrinsics.e(this.offers, eVar.offers) && Intrinsics.e(this.chinInfo, eVar.chinInfo) && Intrinsics.e(this.backgroundColor, eVar.backgroundColor) && Intrinsics.e(this.chinSecondary, eVar.chinSecondary) && this.viewType == eVar.viewType;
    }

    public final ViewType f() {
        return this.viewType;
    }

    public final int hashCode() {
        int iHashCode = this.restaurantEntity.hashCode() * 31;
        in.swiggy.android.tejas.feature.menu.offer.model.a aVar = this.offers;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        a aVar2 = this.chinInfo;
        int iB = w.b((iHashCode2 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31, 31, this.backgroundColor);
        a aVar3 = this.chinSecondary;
        int iHashCode3 = (iB + (aVar3 == null ? 0 : aVar3.hashCode())) * 31;
        ViewType viewType = this.viewType;
        return iHashCode3 + (viewType != null ? viewType.hashCode() : 0);
    }

    public final String toString() {
        return "MenuHeader(restaurantEntity=" + this.restaurantEntity + ", offers=" + this.offers + ", chinInfo=" + this.chinInfo + ", backgroundColor=" + this.backgroundColor + ", chinSecondary=" + this.chinSecondary + ", viewType=" + this.viewType + ")";
    }
}
