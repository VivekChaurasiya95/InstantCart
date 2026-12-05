package in.swiggy.android.tejas.feature.menu.crossSell.model;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final Map<String, ArrayList<String>> crossSellIdsMap;

    @NotNull
    private final Map<String, ListingMenuItem> crossSellItemsMap;

    public /* synthetic */ b(int i2) {
        this(p0.c(), p0.c());
    }

    public static b a(b bVar, Map map) {
        Map<String, ArrayList<String>> map2 = bVar.crossSellIdsMap;
        bVar.getClass();
        map2.getClass();
        map.getClass();
        return new b(map2, map);
    }

    public final Map b() {
        return this.crossSellIdsMap;
    }

    public final Map c() {
        return this.crossSellItemsMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.crossSellIdsMap, bVar.crossSellIdsMap) && Intrinsics.e(this.crossSellItemsMap, bVar.crossSellItemsMap);
    }

    public final int hashCode() {
        return this.crossSellItemsMap.hashCode() + (this.crossSellIdsMap.hashCode() * 31);
    }

    public final String toString() {
        return "MenuCrossSellPerItem(crossSellIdsMap=" + this.crossSellIdsMap + ", crossSellItemsMap=" + this.crossSellItemsMap + ")";
    }

    public b() {
        this(0);
    }

    public b(Map map, Map map2) {
        this.crossSellIdsMap = map;
        this.crossSellItemsMap = map2;
    }
}
