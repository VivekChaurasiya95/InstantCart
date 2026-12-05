package in.swiggy.android.tejas.giftStore.models;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0004"}, d2 = {"isFoodItem", "", "Lin/swiggy/android/tejas/giftStore/models/ProductCardWidgetDataModel;", "isMartItem", "tejas"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProductCardWidgetDataModelKt {
    public static final boolean isFoodItem(ProductCardWidgetDataModel productCardWidgetDataModel) {
        return productCardWidgetDataModel instanceof ProductCardWidgetDataModel.FoodItem;
    }

    public static final boolean isMartItem(ProductCardWidgetDataModel productCardWidgetDataModel) {
        return productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem;
    }
}
