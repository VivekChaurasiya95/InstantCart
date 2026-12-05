package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.overlay.data.OverlayType;
import java.util.HashMap;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.a f49368a;
    public final HashMap b;

    public g(in.swiggy.android.deeplink.interfaces.a aVar) {
        aVar.getClass();
        this.f49368a = aVar;
        this.b = new HashMap();
    }

    public static boolean a(g gVar, boolean z, OverlayType overlayType, String str, boolean z2, boolean z3, int i2) {
        if ((i2 & 4) != 0) {
            str = "";
        }
        if ((i2 & 16) != 0) {
            z3 = false;
        }
        HashMap map = gVar.b;
        overlayType.getClass();
        str.getClass();
        if (!z2) {
            return z;
        }
        String str2 = ((in.swiggy.android.discovery.dynamicbottombar.b) gVar.f49368a).b;
        if (str2 == null || !(StringsKt.K(str2, "swiggy://home", false) || com.facebook.appevents.cloudbridge.c.C(str2))) {
            return false;
        }
        String str3 = overlayType + "--" + str;
        if (map.containsKey(str3)) {
            map.get(str3).getClass();
        } else {
            map.put(str3, Boolean.FALSE);
            z3 = true;
        }
        in.swiggy.android.commons.utils.w.e(g.class.getSimpleName(), overlayType + "--" + z3);
        return z3;
    }
}
