package com.google.android.exoplayer2.upstream;

import com.google.common.collect.c1;
import com.google.common.collect.o1;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends in.swiggy.android.foodcartcommons.services.c implements Map {
    public final Map b;

    public u(Map map) {
        super(7);
        this.b = map;
    }

    @Override // java.util.Map
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.b.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return kotlin.jvm.internal.m.f(new c1(((o1) entrySet()).iterator()), obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return in.swiggy.android.instamart_widgets.di.b.y(this.b.entrySet(), new t(1));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && in.swiggy.android.instamart_widgets.di.a.l(this, obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.b.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return in.swiggy.android.instamart_widgets.di.b.L(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.b;
        return map.isEmpty() || (map.size() == 1 && map.containsKey(null));
    }

    @Override // java.util.Map
    public final Set keySet() {
        return in.swiggy.android.instamart_widgets.di.b.y(this.b.keySet(), new t(0));
    }

    @Override // in.swiggy.android.foodcartcommons.services.c
    public final Object p() {
        return this.b;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.b.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.b.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.b.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.b;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.b.values();
    }
}
