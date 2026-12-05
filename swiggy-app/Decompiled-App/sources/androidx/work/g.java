package androidx.work;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final g b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f12390a;

    static {
        g gVar = new g(new LinkedHashMap());
        com.bumptech.glide.e.V(gVar);
        b = gVar;
    }

    public g(g gVar) {
        gVar.getClass();
        this.f12390a = new HashMap(gVar.f12390a);
    }

    public final boolean a(String str) {
        Object obj = Boolean.FALSE;
        Object obj2 = this.f12390a.get(str);
        if (obj2 instanceof Boolean) {
            obj = obj2;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final String b(String str) {
        Object obj = this.f12390a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean c(String str) {
        Object obj = this.f12390a.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && g.class.equals(obj.getClass())) {
                HashMap map = ((g) obj).f12390a;
                HashMap map2 = this.f12390a;
                Set<String> setKeySet = map2.keySet();
                if (Intrinsics.e(setKeySet, map.keySet())) {
                    for (String str : setKeySet) {
                        Object obj2 = map2.get(str);
                        Object obj3 = map.get(str);
                        if (obj2 == null || obj3 == null) {
                            zEquals = obj2 == obj3;
                        } else if (obj2 instanceof Object[]) {
                            Object[] objArr = (Object[]) obj2;
                            if (obj3 instanceof Object[]) {
                                zEquals = kotlin.collections.t.b(objArr, (Object[]) obj3);
                            } else {
                                zEquals = obj2.equals(obj3);
                            }
                        } else {
                            zEquals = obj2.equals(obj3);
                        }
                        if (!zEquals) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.f12390a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(new StringBuilder("Data {"), CollectionsKt.b0(this.f12390a.entrySet(), null, null, null, Data$toString$1$content$1.b, 31), "}");
    }

    public g(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        this.f12390a = new HashMap(linkedHashMap);
    }
}
