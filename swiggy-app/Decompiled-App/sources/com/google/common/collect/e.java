package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f23031a;
    public Object b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f23032c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f23033d = Iterators$EmptyModifiableIterator.INSTANCE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f23034e;

    public e(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        this.f23034e = abstractMapBasedMultimap;
        this.f23031a = abstractMapBasedMultimap.f22927d.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f23031a.hasNext() || this.f23033d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f23033d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f23031a.next();
            this.b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f23032c = collection;
            this.f23033d = collection.iterator();
        }
        return this.f23033d.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f23033d.remove();
        Collection collection = this.f23032c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f23031a.remove();
        }
        this.f23034e.f22928e--;
    }
}
