package in.swiggy.android.feature.featureFlags.v2.conflict;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.featureFlags.v2.c;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f48724a;

    public b(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f48724a = bVar;
    }

    public final void a(Map map, LinkedHashMap linkedHashMap, ConfigSource configSource) {
        configSource.getClass();
        if (map == null || map.isEmpty() || linkedHashMap.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (String str : CollectionsKt.I0(z0.i(map.keySet(), linkedHashMap.keySet()))) {
            if (c.a(str)) {
                String str2 = (String) map.get(str);
                String str3 = (String) linkedHashMap.get(str);
                if (str2 != null && str3 != null && !str2.equals(str3)) {
                    linkedHashMap2.put(str, new a(str, str2, str3));
                }
            }
        }
        if (linkedHashMap2.isEmpty()) {
            return;
        }
        try {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("conflicted_keys", CollectionsKt.b0(linkedHashMap2.keySet(), ",", null, null, null, 62));
            linkedHashMap3.put("conflicted_keys_count", String.valueOf(linkedHashMap2.size()));
            this.f48724a.a("feature_flag_conflicts", linkedHashMap3);
        } catch (Exception e2) {
            w.l("FeatureFlagConflictDetector", e2);
        }
    }
}
