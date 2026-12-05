package in.swiggy.klytics.serializers;

import in.swiggy.klytics.model.output.j;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.f0;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends f0 {
    public static final b b = new b(j.Companion.serializer());

    @Override // kotlinx.serialization.json.f0
    public final z a(l lVar) {
        lVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : m.j(lVar).f88705a.entrySet()) {
            String str = (String) entry.getKey();
            l lVar2 = (l) entry.getValue();
            if (Intrinsics.e(str, "gtmMap")) {
                Iterator it = m.j(lVar2).f88705a.entrySet().iterator();
                while (it.hasNext()) {
                    for (Map.Entry entry2 : m.j((l) ((Map.Entry) it.next()).getValue()).f88705a.entrySet()) {
                        String str2 = (String) entry2.getKey();
                        l lVar3 = (l) entry2.getValue();
                        str2.getClass();
                        lVar3.getClass();
                    }
                }
            } else {
                for (Map.Entry entry3 : m.j(lVar2).f88705a.entrySet()) {
                    String str3 = (String) entry3.getKey();
                    l lVar4 = (l) entry3.getValue();
                    str3.getClass();
                    lVar4.getClass();
                }
            }
        }
        return new z(linkedHashMap);
    }
}
