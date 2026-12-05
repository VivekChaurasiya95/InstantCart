package in.swiggy.address.utils;

import androidx.work.impl.model.p;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.feature.address.model.Address;

/* JADX INFO: loaded from: classes.dex */
public final class c implements in.swiggy.android.swiggylocation.base.a {
    public final Icon e(Address address, AddressIconSize addressIconSize, boolean z) {
        address.getClass();
        addressIconSize.getClass();
        int iA = address.A();
        if (iA != 1) {
            return iA != 2 ? h(addressIconSize, z) : j(addressIconSize, z);
        }
        return g(addressIconSize, z);
    }

    public final in.swiggy.android.dls.icon.compose.b f(Address address, AddressIconSize addressIconSize, boolean z) {
        address.getClass();
        addressIconSize.getClass();
        return new in.swiggy.android.dls.icon.compose.b(e(address, addressIconSize, z).getResId());
    }

    public final Icon g(AddressIconSize addressIconSize, boolean z) {
        addressIconSize.getClass();
        if (z) {
            int i2 = b.f28927a[addressIconSize.ordinal()];
            if (i2 == 1) {
                return Icon.HOME_OUTLINED_12DP;
            }
            if (i2 == 2) {
                return Icon.HOME_OUTLINED_16DP;
            }
            if (i2 == 3) {
                return Icon.HOME_OUTLINED_20DP;
            }
            if (i2 == 4) {
                return Icon.HOME_OUTLINED_24DP;
            }
            p.j();
            return null;
        }
        int i3 = b.f28927a[addressIconSize.ordinal()];
        if (i3 == 1) {
            return Icon.HOME_FILLED_12DP;
        }
        if (i3 == 2) {
            return Icon.HOME_FILLED_16DP;
        }
        if (i3 == 3) {
            return Icon.HOME_FILLED_20DP;
        }
        if (i3 == 4) {
            return Icon.HOME_FILLED_24DP;
        }
        p.j();
        return null;
    }

    public final Icon h(AddressIconSize addressIconSize, boolean z) {
        addressIconSize.getClass();
        if (z) {
            int i2 = b.f28927a[addressIconSize.ordinal()];
            if (i2 == 1) {
                return Icon.LOCATION_OUTLINED_12DP;
            }
            if (i2 == 2) {
                return Icon.LOCATION_OUTLINED_16DP;
            }
            if (i2 == 3) {
                return Icon.LOCATION_OUTLINED_20DP;
            }
            if (i2 == 4) {
                return Icon.LOCATION_OUTLINED_24DP;
            }
            p.j();
            return null;
        }
        int i3 = b.f28927a[addressIconSize.ordinal()];
        if (i3 == 1) {
            return Icon.LOCATION_FILLED_12DP;
        }
        if (i3 == 2) {
            return Icon.LOCATION_FILLED_16DP;
        }
        if (i3 == 3) {
            return Icon.LOCATION_FILLED_20DP;
        }
        if (i3 == 4) {
            return Icon.LOCATION_FILLED_24DP;
        }
        p.j();
        return null;
    }

    public final Icon i(AddressIconSize addressIconSize, boolean z) {
        addressIconSize.getClass();
        if (z) {
            int i2 = b.f28927a[addressIconSize.ordinal()];
            if (i2 == 1) {
                return Icon.RECENT_LOCATION_OUTLINED_12DP;
            }
            if (i2 == 2) {
                return Icon.RECENT_LOCATION_OUTLINED_16DP;
            }
            if (i2 == 3) {
                return Icon.RECENT_LOCATION_OUTLINED_20DP;
            }
            if (i2 == 4) {
                return Icon.RECENT_LOCATION_OUTLINED_24DP;
            }
            p.j();
            return null;
        }
        int i3 = b.f28927a[addressIconSize.ordinal()];
        if (i3 == 1) {
            return Icon.RECENT_LOCATION_FILLED_12DP;
        }
        if (i3 == 2) {
            return Icon.RECENT_LOCATION_FILLED_16DP;
        }
        if (i3 == 3) {
            return Icon.RECENT_LOCATION_FILLED_20DP;
        }
        if (i3 == 4) {
            return Icon.RECENT_LOCATION_FILLED_24DP;
        }
        p.j();
        return null;
    }

    public final Icon j(AddressIconSize addressIconSize, boolean z) {
        addressIconSize.getClass();
        if (z) {
            int i2 = b.f28927a[addressIconSize.ordinal()];
            if (i2 == 1) {
                return Icon.WORK_OUTLINED_12DP;
            }
            if (i2 == 2) {
                return Icon.WORK_OUTLINED_16DP;
            }
            if (i2 == 3) {
                return Icon.WORK_OUTLINED_20DP;
            }
            if (i2 == 4) {
                return Icon.WORK_OUTLINED_24DP;
            }
            p.j();
            return null;
        }
        int i3 = b.f28927a[addressIconSize.ordinal()];
        if (i3 == 1) {
            return Icon.WORK_FILLED_12DP;
        }
        if (i3 == 2) {
            return Icon.WORK_FILLED_16DP;
        }
        if (i3 == 3) {
            return Icon.WORK_FILLED_20DP;
        }
        if (i3 == 4) {
            return Icon.WORK_FILLED_24DP;
        }
        p.j();
        return null;
    }
}
