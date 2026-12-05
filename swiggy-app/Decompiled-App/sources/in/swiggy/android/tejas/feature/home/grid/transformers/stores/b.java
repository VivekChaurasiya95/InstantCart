package in.swiggy.android.tejas.feature.home.grid.transformers.stores;

import com.swiggy.presentation.stores.v1.Discount;
import com.swiggy.presentation.stores.v1.DiscountInfo;
import java.util.ArrayList;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        discountInfo.getClass();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj2 : discountInfo.getDiscounts()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            Discount discount = (Discount) obj2;
            arrayList.add(new in.swiggy.android.tejas.feature.home.grid.model.stores.a(discount.getDescription(), discount.getShort_description(), discount.getDiscount_type()));
            i2 = i3;
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.stores.b(discountInfo.getHeader_(), arrayList);
    }
}
