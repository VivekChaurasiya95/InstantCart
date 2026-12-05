package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends kotlin.collections.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87333a;
    public final Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f87333a = i2;
        this.b = obj;
    }

    @Override // kotlin.collections.m
    public final int a() {
        switch (this.f87333a) {
            case 0:
                return ((MapBuilder) this.b).f87310i;
            case 1:
                return ((kotlinx.collections.immutable.implementations.immutableMap.d) this.b).c();
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) this.b).f87664d.c();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f87333a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        switch (this.f87333a) {
            case 0:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f87333a) {
            case 0:
                ((MapBuilder) this.b).clear();
                break;
            case 1:
                ((kotlinx.collections.immutable.implementations.immutableMap.d) this.b).clear();
                break;
            default:
                ((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) this.b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f87333a) {
            case 0:
                return ((MapBuilder) this.b).containsKey(obj);
            case 1:
                return ((kotlinx.collections.immutable.implementations.immutableMap.d) this.b).containsKey(obj);
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) this.b).f87664d.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.f87333a) {
            case 0:
                return ((MapBuilder) this.b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.f87333a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                MapBuilder mapBuilder = (MapBuilder) obj;
                mapBuilder.getClass();
                return new f(mapBuilder, 1);
            case 1:
                kotlinx.collections.immutable.implementations.immutableMap.d dVar = (kotlinx.collections.immutable.implementations.immutableMap.d) obj;
                dVar.getClass();
                kotlinx.collections.immutable.implementations.immutableMap.k[] kVarArr = new kotlinx.collections.immutable.implementations.immutableMap.k[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    kVarArr[i3] = new kotlinx.collections.immutable.implementations.immutableMap.l(1);
                }
                return new kotlinx.collections.immutable.implementations.immutableMap.g(dVar, kVarArr);
            default:
                return new kotlinx.collections.immutable.implementations.persistentOrderedMap.d((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) obj, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i2 = this.f87333a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                MapBuilder mapBuilder = (MapBuilder) obj2;
                mapBuilder.c();
                int iH = mapBuilder.h(obj);
                if (iH < 0) {
                    return false;
                }
                mapBuilder.l(iH);
                return true;
            case 1:
                kotlinx.collections.immutable.implementations.immutableMap.d dVar = (kotlinx.collections.immutable.implementations.immutableMap.d) obj2;
                if (!dVar.containsKey(obj)) {
                    return false;
                }
                dVar.remove(obj);
                return true;
            default:
                kotlinx.collections.immutable.implementations.persistentOrderedMap.c cVar = (kotlinx.collections.immutable.implementations.persistentOrderedMap.c) obj2;
                if (!cVar.f87664d.containsKey(obj)) {
                    return false;
                }
                cVar.remove(obj);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.f87333a) {
            case 0:
                collection.getClass();
                ((MapBuilder) this.b).c();
                return super.removeAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.f87333a) {
            case 0:
                collection.getClass();
                ((MapBuilder) this.b).c();
                break;
        }
        return super.retainAll(collection);
    }
}
