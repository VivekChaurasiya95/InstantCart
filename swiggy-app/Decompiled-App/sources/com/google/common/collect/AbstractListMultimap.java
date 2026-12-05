package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes4.dex */
abstract class AbstractListMultimap<K, V> extends AbstractMapBasedMultimap<K, V> implements b1 {
    private static final long serialVersionUID = 6588350623831699109L;

    @Override // com.google.common.collect.e1
    public final boolean a(Double d2, Integer num) {
        Collection collection = (Collection) this.f22927d.get(d2);
        if (collection != null) {
            if (!collection.add(num)) {
                return false;
            }
            this.f22928e++;
            return true;
        }
        List list = (List) ((Multimaps$CustomListMultimap) this).f22976f.get();
        if (!list.add(num)) {
            kotlinx.io.a.d("New Collection violated the Collection spec");
            return false;
        }
        this.f22928e++;
        this.f22927d.put(d2, list);
        return true;
    }

    @Override // com.google.common.collect.e1
    public final Map b() {
        Map nVar;
        Map map = this.f23084c;
        if (map != null) {
            return map;
        }
        Multimaps$CustomListMultimap multimaps$CustomListMultimap = (Multimaps$CustomListMultimap) this;
        Map map2 = multimaps$CustomListMultimap.f22927d;
        if (map2 instanceof NavigableMap) {
            nVar = new k(multimaps$CustomListMultimap, (NavigableMap) multimaps$CustomListMultimap.f22927d);
        } else {
            nVar = map2 instanceof SortedMap ? new n(multimaps$CustomListMultimap, (SortedMap) multimaps$CustomListMultimap.f22927d) : new i(multimaps$CustomListMultimap, multimaps$CustomListMultimap.f22927d);
        }
        this.f23084c = nVar;
        return nVar;
    }
}
