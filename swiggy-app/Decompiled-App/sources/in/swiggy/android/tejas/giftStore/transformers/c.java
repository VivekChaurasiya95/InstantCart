package in.swiggy.android.tejas.giftStore.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.im.v1.Item;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.ProductInfo;
import com.swiggy.presentation.food.v2.ProductItemCard;
import com.swiggy.presentation.food.v2.Style;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.gradient.d;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.feature.listing.dish.transformer.j;
import in.swiggy.android.tejas.giftStore.ProductCardViewType;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dishItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c giftingViewTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imProductTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c linearGradientTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c styleTransformer;

    public c(in.swiggy.android.tejas.im.product.a aVar, j jVar, b bVar, in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a aVar2, d dVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.imProductTransformer = aVar;
        this.dishItemTransformer = jVar;
        this.giftingViewTypeTransformer = bVar;
        this.styleTransformer = aVar2;
        this.linearGradientTransformer = dVar;
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.giftStore.models.a transform(ProductItemCard productItemCard) {
        Dish dish;
        IMProductWithAnalytics iMProductWithAnalytics;
        MenuItemV2Entity menuItemV2Entity;
        productItemCard.getClass();
        ArrayList arrayList = new ArrayList();
        for (ProductInfo productInfo : productItemCard.getProduct_info()) {
            in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
            Cta secondary_cta = productInfo.getSecondary_cta();
            if (secondary_cta == null) {
                secondary_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            CTA cta = (CTA) cVar.transform(secondary_cta);
            if (productInfo.getMart_item() != null) {
                Item mart_item = productInfo.getMart_item();
                dish = mart_item != null ? mart_item : null;
                if (dish != null && (iMProductWithAnalytics = (IMProductWithAnalytics) this.imProductTransformer.transform(dish)) != null) {
                    arrayList.add(new ProductCardWidgetDataModel.MartItem(iMProductWithAnalytics, cta, null, 4, null));
                }
            } else if (productInfo.getDish() != null) {
                Dish dish2 = productInfo.getDish();
                dish = dish2 != null ? dish2 : null;
                if (dish != null && (menuItemV2Entity = (MenuItemV2Entity) this.dishItemTransformer.transform(dish)) != null) {
                    arrayList.add(new ProductCardWidgetDataModel.FoodItem(menuItemV2Entity, cta, null, 4, null));
                }
            }
        }
        ProductCardViewType productCardViewType = (ProductCardViewType) this.giftingViewTypeTransformer.transform(productItemCard.getView_type());
        if (productCardViewType == null) {
            productCardViewType = ProductCardViewType.VIEW_TYPE_INVALID;
        }
        ProductCardViewType productCardViewType2 = productCardViewType;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.styleTransformer;
        Style style = productItemCard.getStyle();
        if (style == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) cVar2.transform(style);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.linearGradientTransformer;
        LinearGradient item_gradient = productItemCard.getItem_gradient();
        if (item_gradient == null) {
            item_gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        return new in.swiggy.android.tejas.giftStore.models.a(arrayList, productItemCard.getCollection_id(), favouriteItemStyle, productCardViewType2, productItemCard.getTheme_type(), (in.swiggy.android.tejas.commons.gradient.b) cVar3.transform(item_gradient));
    }
}
