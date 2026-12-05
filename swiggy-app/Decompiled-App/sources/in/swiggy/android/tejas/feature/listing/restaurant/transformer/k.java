package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.AggregatedDiscountInfo;
import com.swiggy.presentation.food.v2.DiscountMeta;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoShortDesc;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerDescriptionTransformer;

    public k(j jVar) {
        this.offerDescriptionTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AggregatedDiscountInfo aggregatedDiscountInfo = (AggregatedDiscountInfo) obj;
        aggregatedDiscountInfo.getClass();
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfo aggregatedDiscountInfo2 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfo();
        aggregatedDiscountInfo2.e(aggregatedDiscountInfo.getHeader_());
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = aggregatedDiscountInfo.getShort_description_list().iterator();
        while (it.hasNext()) {
            AggregatedDiscountInfoShortDesc aggregatedDiscountInfoShortDesc = (AggregatedDiscountInfoShortDesc) this.offerDescriptionTransformer.transform((DiscountMeta) it.next());
            if (aggregatedDiscountInfoShortDesc != null) {
                arrayList.add(aggregatedDiscountInfoShortDesc);
            }
        }
        aggregatedDiscountInfo2.h(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = aggregatedDiscountInfo.getDescription_list().iterator();
        while (it2.hasNext()) {
            AggregatedDiscountInfoShortDesc aggregatedDiscountInfoShortDesc2 = (AggregatedDiscountInfoShortDesc) this.offerDescriptionTransformer.transform((DiscountMeta) it2.next());
            if (aggregatedDiscountInfoShortDesc2 != null) {
                arrayList2.add(aggregatedDiscountInfoShortDesc2);
            }
        }
        aggregatedDiscountInfo2.g(arrayList2);
        aggregatedDiscountInfo2.d(aggregatedDiscountInfo.getCoupon_details_cta());
        aggregatedDiscountInfo2.k(aggregatedDiscountInfo.getVisible());
        aggregatedDiscountInfo2.f(aggregatedDiscountInfo.getHeader_type().getF27167a());
        aggregatedDiscountInfo2.i(aggregatedDiscountInfo.getSub_header());
        aggregatedDiscountInfo2.j(aggregatedDiscountInfo.getSuper_free_del());
        return aggregatedDiscountInfo2;
    }
}
