package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class g extends z0 implements Map {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f2130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f2131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f2132f;

    public g(g gVar) {
        super(0);
        h(gVar);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        a aVar = this.f2130d;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this);
        this.f2130d = aVar2;
        return aVar2;
    }

    @Override // java.util.Map
    public final Set keySet() {
        c cVar = this.f2131e;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.f2131e = cVar2;
        return cVar2;
    }

    public final boolean l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean m(Collection collection) {
        int i2 = this.f2218c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i2 != this.f2218c;
    }

    public final boolean n(Collection collection) {
        int i2 = this.f2218c;
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            if (!collection.contains(f(i3))) {
                i(i3);
            }
        }
        return i2 != this.f2218c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f2218c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        e eVar = this.f2132f;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this);
        this.f2132f = eVar2;
        return eVar2;
    }
}
