package in.swiggy.android.tejas.utils;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.network.utils.l;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final String a(Interceptor.Chain chain, in.swiggy.android.commons.utils.a aVar, IFeatureFlags iFeatureFlags, String str) {
        chain.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        boolean z = false;
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_generic_accept_header_fix"), false)) {
            if (((in.swiggy.android.dependencyconfig.d) aVar).g() && (in.swiggy.android.tejas.network.utils.i.q(chain.request(), in.swiggy.android.tejas.network.utils.k.class) || in.swiggy.android.tejas.network.utils.i.q(chain.request(), in.swiggy.android.tejas.network.utils.a.class))) {
                z = true;
            }
            boolean zQ = in.swiggy.android.tejas.network.utils.i.q(chain.request(), l.class);
            if (z) {
                return "application/x-protobuf";
            }
            if (zQ) {
                return "application/json; charset=utf-8";
            }
        }
        return str;
    }
}
