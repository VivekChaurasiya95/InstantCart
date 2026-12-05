package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 extends a1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Config$OptionPriority f1634d = Config$OptionPriority.OPTIONAL;

    public static v0 j() {
        return new v0(new TreeMap(a1.b));
    }

    public static v0 m(e0 e0Var) {
        TreeMap treeMap = new TreeMap(a1.b);
        for (c cVar : e0Var.a()) {
            Set<Config$OptionPriority> setG = e0Var.g(cVar);
            ArrayMap arrayMap = new ArrayMap();
            for (Config$OptionPriority config$OptionPriority : setG) {
                arrayMap.put(config$OptionPriority, e0Var.d(cVar, config$OptionPriority));
            }
            treeMap.put(cVar, arrayMap);
        }
        return new v0(treeMap);
    }

    public final void p(c cVar, Config$OptionPriority config$OptionPriority, Object obj) {
        Config$OptionPriority config$OptionPriority2;
        TreeMap treeMap = this.f1421a;
        Map map = (Map) treeMap.get(cVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(cVar, arrayMap);
            arrayMap.put(config$OptionPriority, obj);
            return;
        }
        Config$OptionPriority config$OptionPriority3 = (Config$OptionPriority) Collections.min(map.keySet());
        if (Objects.equals(map.get(config$OptionPriority3), obj) || config$OptionPriority3 != (config$OptionPriority2 = Config$OptionPriority.REQUIRED) || config$OptionPriority != config$OptionPriority2) {
            map.put(config$OptionPriority, obj);
            return;
        }
        StringBuilder sb = new StringBuilder("Option values conflicts: ");
        sb.append(cVar.f1425a);
        sb.append(", existing value (");
        sb.append(config$OptionPriority3);
        Object obj2 = map.get(config$OptionPriority3);
        sb.append(")=");
        sb.append(obj2);
        sb.append(", conflicting (");
        sb.append(config$OptionPriority);
        sb.append(")=");
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void r(c cVar, Object obj) {
        p(cVar, f1634d, obj);
    }
}
