package in.swiggy.android.dovoucher.usecase;

import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.addbutton.v;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.ButtonTypeData;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mvvm.aarch.a {
    public static w R3(ButtonTypeData buttonTypeData) {
        int i2 = buttonTypeData == null ? -1 : e.f47482a[buttonTypeData.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? new v(u.f43985c) : u.f43985c;
        }
        return u.f43985c;
    }
}
