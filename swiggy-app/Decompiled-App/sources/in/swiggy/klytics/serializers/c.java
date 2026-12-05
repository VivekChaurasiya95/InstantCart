package in.swiggy.klytics.serializers;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.json.f0;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends f0 {
    public static final c b = new c(in.swiggy.klytics.model.output.c.Companion.serializer());

    @Override // kotlinx.serialization.json.f0
    public final z a(l lVar) {
        lVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = m.j(lVar).f88705a.entrySet().iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : m.j((l) ((Map.Entry) it.next()).getValue()).f88705a.entrySet()) {
                String str = (String) entry.getKey();
                l lVar2 = (l) entry.getValue();
                str.getClass();
                lVar2.getClass();
            }
        }
        return new z(linkedHashMap);
    }
}
