package in.swiggy.android.launchApi;

import com.newrelic.agent.android.NewRelic;
import in.swiggy.android.analytics.newrelic.f;
import in.swiggy.android.analytics.newrelic.m;
import in.swiggy.android.launchApi.aggregated.d;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f55385a;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.f55385a = aVar;
    }

    @Override // in.swiggy.android.launchApi.a
    public final void a(d dVar) {
        Object obj = this.f55385a.get();
        obj.getClass();
        f fVar = (f) obj;
        if (m.a()) {
            Map mapA = fVar.a();
            if (mapA.isEmpty()) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(mapA.size()));
            for (Map.Entry entry : ((LinkedHashMap) mapA).entrySet()) {
                linkedHashMap.put(entry.getKey(), (String) entry.getValue());
            }
            NewRelic.recordCustomEvent("feature_flags", null, linkedHashMap);
        }
    }

    @Override // in.swiggy.android.launchApi.a
    public final void b() {
    }
}
