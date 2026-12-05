package in.swiggy.android.tejas.generic;

import com.google.type.Money;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Money money = (Money) obj;
        money.getClass();
        if (money.equals(new Money(null, 0L, 0, null, 15, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.generic.datamodel.a((money.getUnits() * 100) + ((long) (money.getNanos() / 10000000)));
    }
}
