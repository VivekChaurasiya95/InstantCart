package kotlin.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class y0 extends x0 {
    public static HashSet c(Object... objArr) {
        HashSet hashSet = new HashSet(o0.a(objArr.length));
        x.P(objArr, hashSet);
        return hashSet;
    }

    public static Set d(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(o0.a(objArr.length));
        x.P(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static Set e(String str) {
        return str != null ? x0.b(str) : EmptySet.f87282a;
    }

    public static Set f(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : objArr) {
            if (obj != null) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }
}
