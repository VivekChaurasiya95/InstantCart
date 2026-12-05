package in.swiggy.android.swiggylynx.utils;

import in.swiggy.android.repositories.cart.services.MroCartScope;
import kotlin.text.x;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public static final String a(String str) {
        MroCartScope mroCartScope = MroCartScope.MRO;
        if (x.q(str, mroCartScope.getScopeValue(), true)) {
            return mroCartScope.getScopeValue();
        }
        MroCartScope mroCartScope2 = MroCartScope.AIP;
        if (x.q(str, mroCartScope2.getScopeValue(), true)) {
            return mroCartScope2.getScopeValue();
        }
        return null;
    }
}
