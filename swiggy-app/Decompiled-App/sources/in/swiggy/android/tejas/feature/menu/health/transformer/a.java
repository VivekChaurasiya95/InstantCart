package in.swiggy.android.tejas.feature.menu.health.transformer;

import com.swiggy.sand.badges.v1.BadgeObject;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        BadgeObject badgeObject = (BadgeObject) obj;
        badgeObject.getClass();
        Map<String, String> attributes = badgeObject.getAttributes();
        String id = badgeObject.getId();
        String str = attributes.get("backGroundColor");
        if (str == null) {
            str = "";
        }
        String str2 = attributes.get(EntityTileTextContainer.TITLE);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = attributes.get("textColor");
        return new MenuSpecialItemCategoryTags(id, str, str2, str3 == null ? "" : str3, null, 16, null);
    }
}
