package in.swiggy.android.appscanner;

import android.content.pm.PackageManager;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public interface b extends com.swiggy.lynx.plugin.a {
    static {
        com.swiggy.lynx.plugin.d dVar = a.f30204a;
    }

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        if (Intrinsics.e(cVar.f26937a, a.f30204a)) {
            String str = cVar.b;
            com.swiggy.lynx.model.request.f fVar = cVar.f26938c;
            fVar.getClass();
            str.getClass();
            Set setI0 = CollectionsKt.I0(((g) fVar).f30207a);
            LinkedHashMap linkedHashMap = d.f30205a;
            PackageManager packageManager = ((c) this).b;
            packageManager.getClass();
            setI0.getClass();
            LinkedHashMap linkedHashMap2 = d.f30205a;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (setI0.contains((String) entry.getKey())) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                if (d.a(packageManager, (String) entry2.getValue())) {
                    linkedHashMap4.put(entry2.getKey(), entry2.getValue());
                }
            }
            swiggyLynxWebView.b(str, 0, null, new g(CollectionsKt.E0(linkedHashMap4.keySet())), g.Companion.serializer());
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    default List e() {
        return a0.e(a.f30204a);
    }
}
