package in.swiggy.android.menucommons.intefaces;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBundle;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes6.dex */
public interface f {
    void A0(Map map);

    void B3(Map map);

    k I();

    Map f0();

    RestaurantEntity g1();

    Map j2();

    default b m2() {
        return null;
    }

    default void onClick() {
        String link;
        String type;
        Collection collection;
        HashMap map;
        in.swiggy.android.listingkit.handlers.a aVarV3 = v3();
        if (aVarV3 != null) {
            aVarV3.Q0(g1());
        }
        CTA cta = g1().getCta();
        if (cta == null || (link = cta.getLink()) == null) {
            in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA cta2 = s().cta;
            link = cta2 != null ? cta2.getLink() : null;
        }
        String strA = link;
        CTA cta3 = g1().getCta();
        if (cta3 == null || (type = cta3.getType()) == null) {
            type = "deeplink";
        }
        Collection collection2 = s().requestContexts;
        if (collection2 == null) {
            collection2 = EmptyList.f87280a;
        }
        HashMap map2 = new HashMap();
        RestaurantEntity restaurantEntityG1 = g1();
        restaurantEntityG1.getClass();
        MenuScrollConfig menuScrollConfig = restaurantEntityG1.getData().menuScrollConfigItem;
        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
            String scrollIdentifier = restaurantEntityG1.getData().menuScrollConfigItem.getScrollIdentifier();
            if (scrollIdentifier == null) {
                scrollIdentifier = "";
            }
            map2.put("menu_scroll_identifier_id", scrollIdentifier);
        }
        b bVarM2 = m2();
        if (!type.equalsIgnoreCase("deeplink")) {
            collection = collection2;
            map = map2;
        } else if (bVarM2 != null) {
            String str = bVarM2.f56130a;
            MenuScrollConfig menuScrollConfig2 = bVarM2.b;
            collection = collection2;
            map = map2;
            CTA cta4 = new CTA(strA, null, "deeplink", null, null, null, null, null, null, null, null, null, 4090, null);
            RestaurantEntity restaurantEntityG2 = g1();
            Map mapJ2 = j2();
            strA = in.swiggy.android.menucommons.util.a.a(str, menuScrollConfig2, cta4, e.f56131a, restaurantEntityG2, mapJ2 != null ? new LinkedHashMap(mapJ2) : new LinkedHashMap());
        } else {
            collection = collection2;
            map = map2;
            strA = in.swiggy.android.menucommons.generator.b.a(new in.swiggy.android.menucommons.generator.a(g1(), j2()), strA);
        }
        RestaurantBundle.Companion aVar = RestaurantBundle.INSTANCE;
        Restaurant data = g1().getData();
        aVar.getClass();
        map.put("restaurant_meta_data", RestaurantBundle.Companion.a(data));
        map.put("restaurant_request_context", collection);
        Map mapF0 = f0();
        if (mapF0 != null) {
            for (Map.Entry entry : mapF0.entrySet()) {
                String str2 = (String) entry.getKey();
                map.put("nav_search_meta_" + str2, (String) entry.getValue());
            }
        }
        I().c(map, type, strA);
    }

    default Restaurant s() {
        return g1().getData();
    }

    in.swiggy.android.listingkit.handlers.a v3();
}
