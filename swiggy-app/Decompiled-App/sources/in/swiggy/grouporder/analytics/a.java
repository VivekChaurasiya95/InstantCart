package in.swiggy.grouporder.analytics;

import in.swiggy.android.commons.utils.t;
import in.swiggy.grouporder.m;
import java.util.LinkedHashMap;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f84381a;
    public final m b;

    public a(in.swiggy.android.analytics.interfaces.a aVar, m mVar) {
        aVar.getClass();
        mVar.getClass();
        this.f84381a = aVar;
        this.b = mVar;
    }

    public static String b(a aVar, String str) {
        aVar.getClass();
        d dVar = new d(str);
        r rVar = t.f32023a;
        rVar.getClass();
        return rVar.d(d.Companion.serializer(), dVar);
    }

    public static LinkedHashMap d(String str) {
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("grp_cart_id", str);
        linkedHashMapT.put("is_initiator", String.valueOf(false));
        return linkedHashMapT;
    }

    public final void a(String str) {
        String strB = b(this, str);
        LinkedHashMap linkedHashMapC = c();
        in.swiggy.android.analytics.interfaces.a aVar = this.f84381a;
        aVar.d(aVar.i("menu", "click-end-grp-cart-half-card", "go-back", "-", strB, linkedHashMapC));
    }

    public final LinkedHashMap c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m mVar = this.b;
        String str = mVar.t;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("grp_cart_id", str);
        linkedHashMap.put("is_initiator", String.valueOf(mVar.f84535k.b));
        return linkedHashMap;
    }

    public final void e(String str, String str2) {
        String strB = b(this, str);
        in.swiggy.android.analytics.interfaces.a aVar = this.f84381a;
        aVar.d(aVar.q("menu", "click-grp-order-half-card-item", str2, "-", strB));
    }

    public final void f(String str, String str2) {
        str2.getClass();
        String strB = b(this, str);
        LinkedHashMap linkedHashMapC = c();
        in.swiggy.android.analytics.interfaces.a aVar = this.f84381a;
        aVar.a(aVar.i("menu", "impression-grp-toast-msg", "-", "-", strB, linkedHashMapC));
    }
}
