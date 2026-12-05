package in.swiggy.android.swiggylynx.plugin.payment.commonutil;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65463a;

    public b(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f65463a = bVar;
    }

    public final void a(Map map) {
        map.getClass();
        HashMap map2 = new HashMap(map.size() + 2);
        map2.put("payment_platform", "web");
        map2.put("wallet", "Amazon Pay");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            map2.put((String) entry2.getKey(), String.valueOf(entry2.getValue()));
        }
        this.f65463a.h("Amazon Pay_error_event", map2);
    }
}
