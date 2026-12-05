package in.swiggy.android.tejas.im.valuePerception;

import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.MultiCollectionOfferCard;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.analytics.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c imProductTransformer;

    public b(in.swiggy.android.tejas.im.product.a aVar) {
        this.imProductTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MultiCollectionOfferCard multiCollectionOfferCard = (MultiCollectionOfferCard) obj;
        multiCollectionOfferCard.getClass();
        List<Item> items = multiCollectionOfferCard.getItems();
        ArrayList arrayList = new ArrayList(b0.q(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) this.imProductTransformer.transform((Item) it.next());
            arrayList.add(iMProductWithAnalytics != null ? new d(new in.swiggy.android.instamart_base.widgets.a(multiCollectionOfferCard.getBackground_image_id(), multiCollectionOfferCard.getSurge_icon_id(), iMProductWithAnalytics.getItem()), iMProductWithAnalytics.getAnalyticsData()) : null);
        }
        return new a(CollectionsKt.S(arrayList));
    }
}
