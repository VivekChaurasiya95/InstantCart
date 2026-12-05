package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23081a = 1;
    public final Object b;

    public s(t tVar) {
        this.b = tVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int i2 = this.f23081a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((AbstractMapBasedMultimap) ((t) obj)).d();
                break;
            default:
                ((i) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        int i2 = this.f23081a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return ((t) obj2).c(obj);
            default:
                return ((i) obj2).containsValue(obj);
        }
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer consumer) {
        switch (this.f23081a) {
            case 1:
                consumer.getClass();
                ((i) this.b).forEach(new o0(consumer, 3));
                break;
            default:
                super.forEach(consumer);
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f23081a) {
            case 1:
                return ((i) this.b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.f23081a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new e((AbstractMapBasedMultimap) ((t) obj));
            default:
                return new c1(((i) obj).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f23081a) {
            case 1:
                i iVar = (i) this.b;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : iVar.entrySet()) {
                        if (com.google.common.base.n.b(obj, entry.getValue())) {
                            iVar.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f23081a) {
            case 1:
                i iVar = (i) this.b;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : iVar.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return iVar.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f23081a) {
            case 1:
                i iVar = (i) this.b;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : iVar.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return iVar.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i2 = this.f23081a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((AbstractMapBasedMultimap) ((t) obj)).f22928e;
            default:
                return ((i) obj).f23048c.size();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator spliterator() {
        switch (this.f23081a) {
            case 0:
                AbstractMapBasedMultimap abstractMapBasedMultimap = (AbstractMapBasedMultimap) ((t) this.b);
                Spliterator spliterator = abstractMapBasedMultimap.f22927d.values().spliterator();
                d dVar = new d(0 == true ? 1 : 0);
                long j2 = abstractMapBasedMultimap.f22928e;
                com.google.android.gms.dynamite.f.L((64 & 16384) == 0, "flatMap does not support SUBSIZED characteristic");
                com.google.android.gms.dynamite.f.L((64 & 4) == 0, "flatMap does not support SORTED characteristic");
                spliterator.getClass();
                return new c0(null, spliterator, dVar, 64, j2);
            default:
                return super.spliterator();
        }
    }

    public s(i iVar) {
        this.b = iVar;
    }
}
