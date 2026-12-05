package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.OfferTag;
import com.swiggy.sand.badges.v1.BadgeObject;
import com.swiggy.sand.badges.v1.BadgesEntityResponse;
import com.swiggy.sand.badges.v1.BadgesListObject;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemOfferTagTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemOldOfferTagTransformer;

    public o(p pVar, q qVar) {
        this.itemOfferTagTransformer = pVar;
        this.itemOldOfferTagTransformer = qVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Map<String, BadgesListObject> entity_badges;
        DishInfo dishInfo = (DishInfo) obj;
        dishInfo.getClass();
        ArrayList arrayList = new ArrayList();
        BadgesEntityResponse badges_v2 = dishInfo.getBadges_v2();
        if (badges_v2 != null && (entity_badges = badges_v2.getEntity_badges()) != null) {
            for (Map.Entry<String, BadgesListObject> entry : entity_badges.entrySet()) {
                if (Intrinsics.e(entry.getKey(), "ItemOfferBadge")) {
                    Iterator<T> it = entry.getValue().getBadge_object().iterator();
                    while (it.hasNext()) {
                        ItemLevelOfferTags itemLevelOfferTags = (ItemLevelOfferTags) this.itemOfferTagTransformer.transform((BadgeObject) it.next());
                        if (itemLevelOfferTags != null) {
                            arrayList.add(itemLevelOfferTags);
                        }
                    }
                }
            }
        }
        if (arrayList.size() == 0) {
            Iterator<T> it2 = dishInfo.getOffer_tags().iterator();
            while (it2.hasNext()) {
                ItemLevelOfferTags itemLevelOfferTags2 = (ItemLevelOfferTags) this.itemOldOfferTagTransformer.transform((OfferTag) it2.next());
                if (itemLevelOfferTags2 != null) {
                    arrayList.add(itemLevelOfferTags2);
                }
            }
        }
        return arrayList;
    }
}
