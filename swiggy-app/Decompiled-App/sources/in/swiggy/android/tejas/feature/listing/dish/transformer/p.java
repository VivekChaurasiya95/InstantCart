package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.sand.badges.v1.BadgeObject;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        BadgeObject badgeObject = (BadgeObject) obj;
        badgeObject.getClass();
        Map<String, String> attributes = badgeObject.getAttributes();
        Integer numValueOf = null;
        try {
            String str = attributes.get("filterIndex");
            if (str != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(str));
            }
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.k(th);
        }
        ItemLevelOfferTags itemLevelOfferTags = new ItemLevelOfferTags();
        itemLevelOfferTags.l(badgeObject.getId());
        String str2 = attributes.get(EntityTileTextContainer.TITLE);
        if (str2 == null) {
            str2 = "";
        }
        itemLevelOfferTags.p(str2);
        String str3 = attributes.get("subtitle");
        if (str3 == null) {
            str3 = "";
        }
        itemLevelOfferTags.n(str3);
        String str4 = attributes.get("textColor");
        if (str4 == null) {
            str4 = "";
        }
        itemLevelOfferTags.o(str4);
        String str5 = attributes.get("backGroundColor");
        if (str5 == null) {
            str5 = "";
        }
        itemLevelOfferTags.j(str5);
        String str6 = attributes.get("icon");
        itemLevelOfferTags.k(str6 != null ? str6 : "");
        String str7 = attributes.get("aspectRatio");
        if (str7 == null) {
            str7 = "1.0";
        }
        itemLevelOfferTags.i(Float.valueOf(Float.parseFloat(str7)));
        itemLevelOfferTags.m(numValueOf);
        return itemLevelOfferTags;
    }
}
