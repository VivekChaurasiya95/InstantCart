package in.swiggy.android.tejas.print.transformers;

import com.swiggy.im.v1.AddToCartCard;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AddToCartCard addToCartCard = (AddToCartCard) obj;
        addToCartCard.getClass();
        if (addToCartCard.equals(new AddToCartCard(null, null, null, 7, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.print.data.b(new in.swiggy.android.tejas.print.data.a(addToCartCard.getTitle(), addToCartCard.getSupertext()));
    }
}
