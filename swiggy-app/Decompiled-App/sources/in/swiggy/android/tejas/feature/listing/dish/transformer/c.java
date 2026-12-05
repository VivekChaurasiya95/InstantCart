package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.AddonChoice;
import com.swiggy.presentation.food.v2.DishAttribute;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuAttributes;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.f1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemAttributeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c socialMarkerTypeTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar, f1 f1Var) {
        cVar.getClass();
        this.itemAttributeTransformer = cVar;
        this.socialMarkerTypeTransformer = f1Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AddonChoice addonChoice = (AddonChoice) obj;
        addonChoice.getClass();
        Addon addon = new Addon();
        addon.mId = addonChoice.getId();
        addon.mName = addonChoice.getName();
        addon.mPrice = addonChoice.getPrice();
        addon.mSelected = addonChoice.getIs_selected() == 1;
        addon.mIsEnabled = addonChoice.getIs_enabled() == 1;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.itemAttributeTransformer;
        DishAttribute item_attribute = addonChoice.getItem_attribute();
        if (item_attribute == null) {
            item_attribute = new DishAttribute(null, null, null, null, null, null, null, null, false, 0, null, null, 4095, null);
        }
        addon.itemAttributes = (MenuAttributes) cVar.transform(item_attribute);
        addon.mIsVeg = addonChoice.getIs_veg() == 1;
        addon.mIsInStock = addonChoice.getIn_stock() == 1;
        addon.isPreSelected = addonChoice.getIs_pre_selected() == 1;
        addon.socialMarkerText = addonChoice.getSocial_marker_text();
        SocialMarkerType socialMarkerType = (SocialMarkerType) this.socialMarkerTypeTransformer.transform(addonChoice.getSocial_marker_type());
        if (socialMarkerType == null) {
            socialMarkerType = SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID;
        }
        addon.socialMarkerType = socialMarkerType;
        return addon;
    }
}
