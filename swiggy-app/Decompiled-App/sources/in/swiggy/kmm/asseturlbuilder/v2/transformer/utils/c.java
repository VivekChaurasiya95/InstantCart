package in.swiggy.kmm.asseturlbuilder.v2.transformer.utils;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.r;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements Map, kotlin.jvm.internal.markers.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f84767a = new LinkedHashMap();
    public final r b = new r();

    @Override // java.util.Map
    public final void clear() {
        this.f84767a.clear();
        this.b.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f84767a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f84767a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f84767a.entrySet();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2 = this.f84767a.get(obj);
        if (obj2 != null) {
            r rVar = this.b;
            rVar.remove(obj);
            rVar.addLast(obj);
        }
        return obj2;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f84767a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f84767a.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        LinkedHashMap linkedHashMap = this.f84767a;
        Object obj3 = linkedHashMap.get(obj);
        r rVar = this.b;
        if (obj3 != null) {
            rVar.remove(obj);
        } else if (linkedHashMap.size() >= 1000) {
            linkedHashMap.remove(rVar.removeFirst());
        }
        rVar.addLast(obj);
        linkedHashMap.put(obj, obj2);
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        Object objRemove = this.f84767a.remove(obj);
        if (objRemove != null) {
            this.b.remove(obj);
        }
        return objRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f84767a.size();
    }

    public final String toString() {
        return this.f84767a.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f84767a.values();
    }
}
