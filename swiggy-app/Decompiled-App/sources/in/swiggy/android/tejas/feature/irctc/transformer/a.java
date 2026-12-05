package in.swiggy.android.tejas.feature.irctc.transformer;

import com.swiggy.gandalf.widgets.v2.Address;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Address address = (Address) obj;
        address.getClass();
        if (new Address(null, null, null, 7, null).equals(address)) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.irctc.model.a(address.getTitle(), address.getSubtitle());
    }
}
