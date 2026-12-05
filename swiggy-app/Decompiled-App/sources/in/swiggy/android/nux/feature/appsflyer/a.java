package in.swiggy.android.nux.feature.appsflyer;

import com.appsflyer.AppsFlyerConversionListener;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a implements AppsFlyerConversionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.processors.a f60583a;
    public final in.swiggy.android.analytics.interfaces.a b;

    public a(io.reactivex.processors.a aVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.f60583a = aVar;
        this.b = aVar2;
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onAppOpenAttribution(Map map) {
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onAttributionFailure(String str) {
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onConversionDataFail(String str) {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onConversionDataSuccess(Map map) {
        String string;
        Object obj;
        Object obj2;
        String str = null;
        boolean zE = Intrinsics.e((map == null || (obj2 = map.get("is_first_launch")) == null) ? null : obj2.toString(), "true");
        io.reactivex.processors.a aVar = this.f60583a;
        if (zE && (obj = map.get("af_dp")) != null) {
            aVar.t(new in.swiggy.android.apputils.deeplink.a((String) obj, DeeplinkSource.APP_FLYER));
        }
        if ((map != null ? map.get("af_dp") : null) == null) {
            if ((map != null ? map.get("campaign") : null) != null) {
                Object obj3 = map.get("campaign");
                if (obj3 == null || (string = obj3.toString()) == null) {
                    return;
                }
                String lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (StringsKt.K(lowerCase, "food", false)) {
                    str = "swiggy://restaurantList";
                } else if (StringsKt.K(lowerCase, "instamart", false)) {
                    str = "swiggy://stores/instamart";
                } else if (StringsKt.K(lowerCase, "dineout", false)) {
                    str = "swiggydiners://home";
                } else if (StringsKt.K(lowerCase, "genie", false)) {
                    str = "swiggy://stores/go";
                } else if (StringsKt.K(lowerCase, "im", false)) {
                    str = "swiggy://stores/instamart";
                }
                if (str != null) {
                    aVar.t(new in.swiggy.android.apputils.deeplink.a(str, DeeplinkSource.APP_FLYER));
                }
            }
        }
        if (map != null) {
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    map2.put(str2, (String) value);
                }
            }
            this.b.d(this.b.o("appsflyer", "appsflyer_metadata", "-", 0, "-", map2));
        }
    }
}
