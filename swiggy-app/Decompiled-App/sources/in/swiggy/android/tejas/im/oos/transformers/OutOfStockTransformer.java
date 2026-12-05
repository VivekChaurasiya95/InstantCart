package in.swiggy.android.tejas.im.oos.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.ItemCollectionCard;
import com.swiggy.im.v1.OOSItemCollectionCard;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.instamart.grid.models.a;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.oos.data.OutOfStockEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BY\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/im/oos/transformers/OutOfStockTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/OOSItemCollectionCard;", "Lin/swiggy/android/tejas/im/oos/data/OutOfStockEntity;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/im/v1/Item;", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "imProductTransformer", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "itemWidgetTypeTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/OOSItemCollectionCard;)Lin/swiggy/android/tejas/im/oos/data/OutOfStockEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OutOfStockTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c imProductTransformer;

    @NotNull
    private final c itemStyleTransformer;

    @NotNull
    private final c itemWidgetTypeTransformer;

    public OutOfStockTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.analyticsTransformer = cVar;
        this.imProductTransformer = cVar2;
        this.itemWidgetTypeTransformer = cVar3;
        this.itemStyleTransformer = cVar4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public OutOfStockEntity transform(@NotNull OOSItemCollectionCard t) {
        ItemCollectionCard.ViewType view_type;
        ImageInfoLayoutCard.ItemStyle itemStyle;
        List<Item> items;
        t.getClass();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (t.equals(new OOSItemCollectionCard(null, null, null, null, 0, null, null, null, 255, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ItemCollectionCard items2 = t.getItems();
        if (items2 != null && (items = items2.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) this.imProductTransformer.transform((Item) it.next());
                if (iMProductWithAnalytics != null) {
                    arrayList.add(iMProductWithAnalytics);
                }
            }
        }
        c cVar = this.itemWidgetTypeTransformer;
        ItemCollectionCard items3 = t.getItems();
        if (items3 == null || (view_type = items3.getView_type()) == null) {
            view_type = ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        }
        ItemWidgetType itemWidgetType = (ItemWidgetType) cVar.transform(view_type);
        if (itemWidgetType == null) {
            itemWidgetType = ItemWidgetType.VIEW_TYPE_INVALID;
        }
        ItemWidgetType itemWidgetType2 = itemWidgetType;
        c cVar2 = this.itemStyleTransformer;
        ItemCollectionCard items4 = t.getItems();
        if (items4 == null || (itemStyle = items4.getItem_style()) == null) {
            itemStyle = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        a aVar = new a(itemWidgetType2, arrayList, (ItemStyle) cVar2.transform(itemStyle), null, null, null, null, 2024);
        String title = t.getTitle();
        String action_text = t.getAction_text();
        String background_image = t.getBackground_image();
        Integer numValueOf = Integer.valueOf(t.getScrollable_item_count());
        c cVar3 = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar3.transform(analytics);
        ItemWidgetType itemWidgetType3 = (ItemWidgetType) this.itemWidgetTypeTransformer.transform(t.getView_type());
        if (itemWidgetType3 == null) {
            itemWidgetType3 = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
        }
        return new OutOfStockEntity(objArr2 == true ? 1 : 0, new in.swiggy.android.tejas.im.oos.data.a(title, action_text, background_image, aVar, numValueOf, analyticsData, itemWidgetType3), 1, objArr == true ? 1 : 0);
    }
}
