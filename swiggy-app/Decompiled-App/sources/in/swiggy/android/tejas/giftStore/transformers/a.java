package in.swiggy.android.tejas.giftStore.transformers;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.ItemCollectionCard;
import com.swiggy.presentation.food.v2.ThemeType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.giftStore.ProductCardViewType;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imProductTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemStyleTransformer;

    public a(in.swiggy.android.tejas.im.product.a aVar, in.swiggy.android.tejas.feature.home.transformers.multicreative.a aVar2) {
        this.imProductTransformer = aVar;
        this.itemStyleTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.giftStore.models.a transform(ItemCollectionCard itemCollectionCard) {
        itemCollectionCard.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = itemCollectionCard.getItems().iterator();
        while (it.hasNext()) {
            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) this.imProductTransformer.transform((Item) it.next());
            if (iMProductWithAnalytics != null) {
                arrayList.add(new ProductCardWidgetDataModel.MartItem(iMProductWithAnalytics, null, null, 4, null));
            }
        }
        ProductCardViewType productCardViewType = ProductCardViewType.VIEW_TYPE_SMALL;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.itemStyleTransformer;
        ImageInfoLayoutCard.ItemStyle item_style = itemCollectionCard.getItem_style();
        if (item_style == null) {
            item_style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.giftStore.models.a(arrayList, null, ((ItemStyle) cVar.transform(item_style)) != null ? new FavouriteItemStyle(new Dimension(DimensionType.TYPE_ABSOLUTE, 140.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(DimensionType.TYPE_RELATIVE, 0.91f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), LayoutAlignment.LAYOUT_ALIGNMENT_LEFT, true) : null, productCardViewType, ThemeType.THEME_TYPE_LIGHT.INSTANCE, null);
    }
}
