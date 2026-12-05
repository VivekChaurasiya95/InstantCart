package in.swiggy.android.tejas.im.shoppingList.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.ItemWidget;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetEntity;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/im/shoppingList/transformer/ItemWidgetTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/ItemWidget;", "Lin/swiggy/android/tejas/im/shoppingList/ItemWidgetEntity;", "Lcom/swiggy/im/v1/Item;", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "productTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/ItemWidget;)Lin/swiggy/android/tejas/im/shoppingList/ItemWidgetEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemWidgetTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c productTransformer;

    public ItemWidgetTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.productTransformer = cVar;
        this.analyticsTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ItemWidgetEntity transform(@NotNull ItemWidget t) {
        ItemWidgetViewType itemWidgetViewType;
        t.getClass();
        if (Intrinsics.e(t, new ItemWidget(null, null, null, false, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 63, null))) {
            return null;
        }
        c cVar = this.productTransformer;
        Item item = t.getItem();
        if (item == null) {
            item = new Item(null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        }
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) cVar.transform(item);
        IMProductWithAnalytics iMProductWithAnalyticsCopy$default = iMProductWithAnalytics != null ? IMProductWithAnalytics.copy$default(iMProductWithAnalytics, null, null, null, null, Integer.valueOf((int) t.getCart_quantity()), t.getIs_available(), 15, null) : null;
        if (iMProductWithAnalyticsCopy$default == null) {
            return null;
        }
        ItemWidget.ViewType view_type = t.getView_type();
        if (Intrinsics.e(view_type, ItemWidget.ViewType.VIEW_TYPE_SHOPPING_LISTS_SEARCH_PAGE.INSTANCE)) {
            itemWidgetViewType = ItemWidgetViewType.SEARCH;
        } else if (Intrinsics.e(view_type, ItemWidget.ViewType.VIEW_TYPE_SHOPPING_LISTS_HALF_CARD.INSTANCE)) {
            itemWidgetViewType = ItemWidgetViewType.LISTING;
        } else if (Intrinsics.e(view_type, ItemWidget.ViewType.VIEW_TYPE_OIC.INSTANCE)) {
            itemWidgetViewType = ItemWidgetViewType.OIC;
        } else {
            itemWidgetViewType = Intrinsics.e(view_type, ItemWidget.ViewType.VIEW_TYPE_PRE_SELECT_ITEM.INSTANCE) ? ItemWidgetViewType.PRE_SELECT : ItemWidgetViewType.INVALID;
        }
        ItemWidgetEntity itemWidgetEntity = new ItemWidgetEntity(iMProductWithAnalyticsCopy$default, itemWidgetViewType);
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        itemWidgetEntity.setAnalyticsData((AnalyticsData) cVar2.transform(analytics));
        return itemWidgetEntity;
    }
}
