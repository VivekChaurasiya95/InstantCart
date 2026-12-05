package in.swiggy.android.analytics;

import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsInstrumentationEventSender;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class h implements ISwiggylyticsInstrumentationEventSender {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f30052a;

    public h(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f30052a = aVar;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsInstrumentationEventSender
    public final void a(String str, Map map) {
        String string;
        if (StringsKt.T(str)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null || (string = value.toString()) == null) {
                    string = "-";
                }
                linkedHashMap.put(str2, string);
            }
        }
        in.swiggy.android.analytics.gtm.c cVarV = this.f30052a.v(9999, "swiggylytics", "instrumentation", "-", linkedHashMap);
        cVarV.f30019e = str;
        this.f30052a.m(cVarV);
    }
}
