package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.SpecialCategoryTag;
import com.swiggy.sand.badges.v1.BadgeObject;
import com.swiggy.sand.badges.v1.BadgesEntityResponse;
import com.swiggy.sand.badges.v1.BadgesListObject;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemTagsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c oldItemTagsTransformer;

    public i(in.swiggy.android.tejas.feature.menu.health.transformer.a aVar, in.swiggy.android.tejas.feature.menu.health.transformer.c cVar) {
        this.itemTagsTransformer = aVar;
        this.oldItemTagsTransformer = cVar;
    }

    public final ArrayList a(BadgesListObject badgesListObject) {
        badgesListObject.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = badgesListObject.getBadge_object().iterator();
        while (it.hasNext()) {
            MenuSpecialItemCategoryTags menuSpecialItemCategoryTags = (MenuSpecialItemCategoryTags) this.itemTagsTransformer.transform((BadgeObject) it.next());
            if (menuSpecialItemCategoryTags != null) {
                arrayList.add(menuSpecialItemCategoryTags);
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SpecialCategoryTag item_badge;
        MenuSpecialItemCategoryTags menuSpecialItemCategoryTags;
        Map<String, BadgesListObject> entity_badges;
        DishInfo dishInfo = (DishInfo) obj;
        dishInfo.getClass();
        ArrayList arrayList = new ArrayList();
        BadgesEntityResponse badges_v2 = dishInfo.getBadges_v2();
        if (badges_v2 != null && (entity_badges = badges_v2.getEntity_badges()) != null) {
            for (Map.Entry<String, BadgesListObject> entry : entity_badges.entrySet()) {
                String key = entry.getKey();
                if (Intrinsics.e(key, "ItemTextBadge")) {
                    arrayList.addAll(0, a(entry.getValue()));
                } else if (Intrinsics.e(key, "HealthItemTextBadge")) {
                    arrayList.addAll(a(entry.getValue()));
                }
            }
        }
        if (arrayList.size() == 0 && (item_badge = dishInfo.getItem_badge()) != null) {
            if (com.facebook.appevents.j.C(Boolean.valueOf(item_badge.getText().length() == 0)) && (menuSpecialItemCategoryTags = (MenuSpecialItemCategoryTags) this.oldItemTagsTransformer.transform(item_badge)) != null) {
                arrayList.add(menuSpecialItemCategoryTags);
            }
        }
        return arrayList;
    }
}
