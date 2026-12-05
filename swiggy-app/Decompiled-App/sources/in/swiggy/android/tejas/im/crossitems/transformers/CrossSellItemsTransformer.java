package in.swiggy.android.tejas.im.crossitems.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.im.v1.CrossSellWidget;
import com.swiggy.im.v1.Item;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.android.tejas.im.crossitems.data.a;
import in.swiggy.android.tejas.im.crossitems.data.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BY\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/im/crossitems/transformers/CrossSellItemsTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/CrossSellWidget;", "Lin/swiggy/android/tejas/im/crossitems/data/CrossSellItemsEntity;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/im/v1/Item;", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "itemTransformer", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "gridLayoutTransformer", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "itemWidgetTypeTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/CrossSellWidget;)Lin/swiggy/android/tejas/im/crossitems/data/CrossSellItemsEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CrossSellItemsTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c gridLayoutTransformer;

    @NotNull
    private final c itemTransformer;

    @NotNull
    private final c itemWidgetTypeTransformer;

    public CrossSellItemsTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.analyticsTransformer = cVar;
        this.itemTransformer = cVar2;
        this.gridLayoutTransformer = cVar3;
        this.itemWidgetTypeTransformer = cVar4;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public CrossSellItemsEntity transform(@NotNull CrossSellWidget t) {
        t.getClass();
        if (t.equals(new CrossSellWidget(null, null, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        String title = t.getTitle();
        c cVar = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        List<Item> items = t.getItems();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) this.itemTransformer.transform((Item) it.next());
            if (iMProductWithAnalytics != null) {
                arrayList.add(iMProductWithAnalytics);
            }
        }
        List<CrossSellWidget.Category> categories = t.getCategories();
        ArrayList arrayList2 = new ArrayList(b0.q(categories, 10));
        for (CrossSellWidget.Category category : categories) {
            arrayList2.add(new a(category.getCategory(), category.getImage_id()));
        }
        ItemWidgetType itemWidgetType = (ItemWidgetType) this.itemWidgetTypeTransformer.transform(t.getView_type());
        if (itemWidgetType == null) {
            itemWidgetType = ItemWidgetType.VIEW_TYPE_INVALID;
        }
        ItemWidgetType itemWidgetType2 = itemWidgetType;
        Layout layout = t.getLayout();
        return new CrossSellItemsEntity(t.getWidget_id(), new b(title, analyticsData, arrayList, arrayList2, itemWidgetType2, layout != null ? (GridLayout) this.gridLayoutTransformer.transform(layout) : null, t.getCollection_id()));
    }
}
