package androidx.work.impl;

import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f12611a;

    public l(int i2) {
        switch (i2) {
            case 1:
                this.f12611a = new LinkedHashMap(p0.c());
                break;
            default:
                this.f12611a = new LinkedHashMap();
                break;
        }
    }

    public void a(String str, kotlinx.serialization.json.l lVar) {
        if (StringsKt.T(str)) {
            return;
        }
        this.f12611a.put(str, lVar);
    }

    public kotlinx.serialization.json.z b() {
        return new kotlinx.serialization.json.z(this.f12611a);
    }

    public Map c(PreFetchMapKey preFetchMapKey) {
        preFetchMapKey.getClass();
        Map map = (Map) this.f12611a.get(preFetchMapKey);
        return map == null ? p0.c() : map;
    }

    public void d(String str, String str2) {
        str2.getClass();
        a(str, com.facebook.appevents.c.F0(str2));
    }

    public k e(androidx.work.impl.model.k kVar) {
        kVar.getClass();
        return (k) this.f12611a.remove(kVar);
    }

    public List f(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.f12611a;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (Intrinsics.e(((androidx.work.impl.model.k) entry.getKey()).f12632a, str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap2.remove((androidx.work.impl.model.k) it.next());
        }
        return CollectionsKt.E0(linkedHashMap.values());
    }

    public k g(androidx.work.impl.model.k kVar) {
        LinkedHashMap linkedHashMap = this.f12611a;
        Object kVar2 = linkedHashMap.get(kVar);
        if (kVar2 == null) {
            kVar2 = new k(kVar);
            linkedHashMap.put(kVar, kVar2);
        }
        return (k) kVar2;
    }

    public l(LinkedHashMap linkedHashMap) {
        this.f12611a = linkedHashMap;
    }
}
