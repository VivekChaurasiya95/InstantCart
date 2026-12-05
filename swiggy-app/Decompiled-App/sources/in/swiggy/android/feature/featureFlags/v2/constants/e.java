package in.swiggy.android.feature.featureFlags.v2.constants;

import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public final class e extends in.swiggy.android.feature.featureFlags.v2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f48729a = new e();
    public static final Lazy b = LazyKt.lazy(new d(0));

    public static List c(ArrayList arrayList) {
        int iA = o0.a(b0.q(arrayList, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : arrayList) {
            linkedHashMap.put(((in.swiggy.android.feature.featureFlags.v2.model.a) obj).f48733a, obj);
        }
        return CollectionsKt.E0(linkedHashMap.values());
    }

    public static ArrayList d(com.moengage.core.internal.utils.f fVar, ConfigSource configSource) {
        LinkedHashMap linkedHashMapG = fVar.g();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapG.entrySet()) {
            String str = (String) entry.getKey();
            int i2 = 0;
            while (true) {
                if (i2 >= str.length()) {
                    if (str.length() <= 0) {
                        break;
                    }
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                    break;
                }
                if (Character.isUpperCase(str.charAt(i2))) {
                    break;
                }
                i2++;
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList.add(new in.swiggy.android.feature.featureFlags.v2.model.a((String) entry2.getKey(), (String) entry2.getValue(), ConfigType.WP, z.c(configSource)));
        }
        return arrayList;
    }

    public static ArrayList e(HashMap map, ConfigSource configSource) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            int i2 = 0;
            while (true) {
                if (i2 >= str.length()) {
                    if (str.length() <= 0) {
                        break;
                    }
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                    break;
                }
                if (Character.isUpperCase(str.charAt(i2))) {
                    break;
                }
                i2++;
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList.add(new in.swiggy.android.feature.featureFlags.v2.model.a((String) entry2.getKey(), (String) entry2.getValue(), ConfigType.WP, z.c(configSource)));
        }
        return arrayList;
    }

    @Override // in.swiggy.android.feature.featureFlags.v2.b
    public final List a() {
        return (List) b.getF87262a();
    }
}
