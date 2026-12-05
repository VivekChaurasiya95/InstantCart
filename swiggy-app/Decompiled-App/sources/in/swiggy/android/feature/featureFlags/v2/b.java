package in.swiggy.android.feature.featureFlags.v2;

import com.moengage.core.internal.utils.f;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigType;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public abstract List a();

    public final f b(ConfigSource configSource) {
        configSource.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (in.swiggy.android.feature.featureFlags.v2.model.a aVar : a()) {
            if (aVar.f48735d.contains(configSource)) {
                linkedHashMap.put(aVar.f48733a, new Pair(aVar.b, Boolean.valueOf(aVar.f48734c == ConfigType.XP)));
            }
        }
        return new f(linkedHashMap);
    }
}
