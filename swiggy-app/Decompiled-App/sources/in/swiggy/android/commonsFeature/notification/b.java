package in.swiggy.android.commonsFeature.notification;

import java.util.Map;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f32076a;

    public b(a aVar) {
        aVar.getClass();
        this.f32076a = aVar;
    }

    public final void a(Map map) {
        String string;
        String str;
        if (x.q((String) map.get("forceRefresh"), "true", true)) {
            String str2 = (String) map.get("orderId");
            if (str2 == null || (string = StringsKt.u0(str2).toString()) == null || string.length() <= 0) {
                string = null;
            }
            if (string == null && ((str = (String) map.get("orderJobId")) == null || (string = StringsKt.u0(str).toString()) == null || string.length() <= 0)) {
                string = null;
            }
            if (string == null) {
                string = "";
            }
            String string2 = StringsKt.u0(string).toString();
            a aVar = this.f32076a;
            aVar.getClass();
            string2.getClass();
            n.w(aVar.f32074a, null, null, new OrderStatusPnForceRefreshBus$emitOrderIdForForceRefresh$1(aVar, string2, null), 3);
        }
    }
}
