package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
abstract class AbstractMapBasedMultimap<K, V> extends t implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Map f22927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f22928e;

    public final void d() {
        Iterator<V> it = this.f22927d.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f22927d.clear();
        this.f22928e = 0;
    }

    @Override // com.google.common.collect.e1
    public final Collection values() {
        Collection collection = this.b;
        if (collection != null) {
            return collection;
        }
        s sVar = new s(this);
        this.b = sVar;
        return sVar;
    }
}
