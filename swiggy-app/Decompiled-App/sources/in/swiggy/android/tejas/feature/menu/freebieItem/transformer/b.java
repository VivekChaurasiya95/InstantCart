package in.swiggy.android.tejas.feature.menu.freebieItem.transformer;

import com.google.type.Money;
import com.swiggy.presentation.food.v2.FreebieOffer;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c moneyTransformer;

    public b(in.swiggy.android.tejas.generic.a aVar) {
        this.moneyTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FreebieOffer freebieOffer = (FreebieOffer) obj;
        freebieOffer.getClass();
        if (freebieOffer.equals(new FreebieOffer(null, null, null, null, null, 31, null))) {
            return null;
        }
        String id = freebieOffer.getId();
        c cVar = this.moneyTransformer;
        Money amount = freebieOffer.getAmount();
        if (amount == null) {
            amount = new Money(null, 0L, 0, null, 15, null);
        }
        in.swiggy.android.tejas.generic.datamodel.a aVar = (in.swiggy.android.tejas.generic.datamodel.a) cVar.transform(amount);
        c cVar2 = this.moneyTransformer;
        Money min_cart_amount = freebieOffer.getMin_cart_amount();
        if (min_cart_amount == null) {
            min_cart_amount = new Money(null, 0L, 0, null, 15, null);
        }
        in.swiggy.android.tejas.generic.datamodel.a aVar2 = (in.swiggy.android.tejas.generic.datamodel.a) cVar2.transform(min_cart_amount);
        c cVar3 = this.moneyTransformer;
        Money discount_cap = freebieOffer.getDiscount_cap();
        if (discount_cap == null) {
            discount_cap = new Money(null, 0L, 0, null, 15, null);
        }
        return new in.swiggy.android.tejas.feature.menu.freebieItem.model.c(id, aVar, aVar2, (in.swiggy.android.tejas.generic.datamodel.a) cVar3.transform(discount_cap));
    }
}
