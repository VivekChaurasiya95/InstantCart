package in.swiggy.android.compose.screen.host;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f34713a = new LinkedHashMap();

    public final g2 a(String str, String str2, Function0 function0) {
        str.getClass();
        LinkedHashMap linkedHashMap = this.f34713a;
        b2 b2Var = (b2) linkedHashMap.get(str);
        if (b2Var == null) {
            g2 g2Var = (g2) function0.invoke();
            g2Var.getClass();
            linkedHashMap.put(str, new b2(str2, g2Var));
            return g2Var;
        }
        String str3 = b2Var.f34664a;
        if (Intrinsics.e(str3, str2)) {
            return b2Var.b;
        }
        androidx.work.impl.model.p.g(defpackage.w.n("ComposeHost content key ", str, " is already owned by ", str3));
        return null;
    }

    public final void b(String str, LinkedHashSet linkedHashSet) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.f34713a;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (Intrinsics.e(((b2) entry.getValue()).f34664a, str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = CollectionsKt.E0(linkedHashMap.keySet()).iterator();
        while (it.hasNext()) {
            b((String) it.next(), linkedHashSet);
        }
        if (linkedHashMap2.remove(str) != null) {
            linkedHashSet.add(str);
        }
    }
}
