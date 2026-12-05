package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes4.dex */
public class i extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient g f23047a;
    public transient s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Map f23048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Multimaps$CustomListMultimap f23049d;

    public i(Multimaps$CustomListMultimap multimaps$CustomListMultimap, Map map) {
        this.f23049d = multimaps$CustomListMultimap;
        this.f23048c = map;
    }

    public final Map.Entry a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z = list instanceof RandomAccess;
        Multimaps$CustomListMultimap multimaps$CustomListMultimap = this.f23049d;
        return new ImmutableEntry(key, z ? new m(multimaps$CustomListMultimap, key, list, null) : new q(multimaps$CustomListMultimap, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Multimaps$CustomListMultimap multimaps$CustomListMultimap = this.f23049d;
        if (this.f23048c == multimaps$CustomListMultimap.f22927d) {
            multimaps$CustomListMultimap.d();
            return;
        }
        h hVar = new h(this);
        while (hVar.hasNext()) {
            hVar.next();
            hVar.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f23048c;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        g gVar = this.f23047a;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        this.f23047a = gVar2;
        return gVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f23048c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f23048c;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z = list instanceof RandomAccess;
        Multimaps$CustomListMultimap multimaps$CustomListMultimap = this.f23049d;
        return z ? new m(multimaps$CustomListMultimap, obj, list, null) : new q(multimaps$CustomListMultimap, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f23048c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Multimaps$CustomListMultimap multimaps$CustomListMultimap = this.f23049d;
        Set oVar = multimaps$CustomListMultimap.f23083a;
        if (oVar == null) {
            Map map = multimaps$CustomListMultimap.f22927d;
            if (map instanceof NavigableMap) {
                oVar = new l(multimaps$CustomListMultimap, (NavigableMap) multimaps$CustomListMultimap.f22927d);
            } else {
                oVar = map instanceof SortedMap ? new o(multimaps$CustomListMultimap, (SortedMap) multimaps$CustomListMultimap.f22927d) : new j(multimaps$CustomListMultimap, multimaps$CustomListMultimap.f22927d);
            }
            multimaps$CustomListMultimap.f23083a = oVar;
        }
        return oVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f23048c.remove(obj);
        if (collection == null) {
            return null;
        }
        Multimaps$CustomListMultimap multimaps$CustomListMultimap = this.f23049d;
        List list = (List) multimaps$CustomListMultimap.f22976f.get();
        list.addAll(collection);
        multimaps$CustomListMultimap.f22928e -= collection.size();
        collection.clear();
        return list;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f23048c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f23048c.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        s sVar = this.b;
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s(this);
        this.b = sVar2;
        return sVar2;
    }
}
