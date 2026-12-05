package in.swiggy.android.swiggylocation.base;

import in.swiggy.address.utils.c;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.tejas.feature.address.model.Address;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    static /* synthetic */ Icon a(a aVar, AddressIconSize addressIconSize, int i2) {
        if ((i2 & 1) != 0) {
            addressIconSize = AddressIconSize.size16;
        }
        return ((c) aVar).h(addressIconSize, (i2 & 2) != 0);
    }

    static /* synthetic */ Icon b(a aVar, Address address, AddressIconSize addressIconSize, int i2) {
        if ((i2 & 2) != 0) {
            addressIconSize = AddressIconSize.size16;
        }
        return ((c) aVar).e(address, addressIconSize, (i2 & 4) != 0);
    }
}
