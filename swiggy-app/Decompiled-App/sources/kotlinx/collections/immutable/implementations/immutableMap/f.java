package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends kotlin.collections.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87646a;
    public final kotlin.collections.l b;

    public /* synthetic */ f(kotlin.collections.l lVar, int i2) {
        this.f87646a = i2;
        this.b = lVar;
    }

    @Override // kotlin.collections.m
    public final int a() {
        switch (this.f87646a) {
            case 0:
                return ((d) this.b).c();
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) this.b).f87664d.c();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f87646a) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f87646a) {
            case 0:
                ((d) this.b).clear();
                break;
            default:
                ((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) this.b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        int i2 = this.f87646a;
        kotlin.collections.l lVar = this.b;
        entry.getClass();
        switch (i2) {
            case 0:
                d dVar = (d) lVar;
                dVar.getClass();
                entry.getClass();
                V v = dVar.get(entry.getKey());
                if (v != 0) {
                    return v.equals(entry.getValue());
                }
                if (entry.getValue() != null || !dVar.containsKey(entry.getKey())) {
                    return false;
                }
                break;
            default:
                kotlinx.collections.immutable.implementations.persistentOrderedMap.c cVar = (kotlinx.collections.immutable.implementations.persistentOrderedMap.c) lVar;
                cVar.getClass();
                entry.getClass();
                V v2 = cVar.get(entry.getKey());
                if (v2 != 0) {
                    return v2.equals(entry.getValue());
                }
                if (entry.getValue() != null || !cVar.containsKey(entry.getKey())) {
                    return false;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f87646a) {
            case 0:
                return new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.h((d) this.b);
            default:
                return new kotlinx.collections.immutable.implementations.persistentOrderedMap.d((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) this.b, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        int i2 = this.f87646a;
        kotlin.collections.l lVar = this.b;
        entry.getClass();
        switch (i2) {
            case 0:
                return ((d) lVar).remove(entry.getKey(), entry.getValue());
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) lVar).remove(entry.getKey(), entry.getValue());
        }
    }
}
