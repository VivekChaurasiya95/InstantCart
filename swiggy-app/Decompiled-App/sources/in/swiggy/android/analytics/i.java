package in.swiggy.android.analytics;

import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsNewRelicUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i implements ISwiggylyticsNewRelicUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f30053a;

    public i(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f30053a = bVar;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsNewRelicUtil
    public final void a(String str, LinkedHashMap linkedHashMap) {
        this.f30053a.h(str, linkedHashMap);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsNewRelicUtil
    public final void b(String str, HashMap map) {
        this.f30053a.a(str, map);
    }
}
