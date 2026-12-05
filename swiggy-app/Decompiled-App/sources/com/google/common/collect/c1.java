package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class c1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f23027a;

    public c1(Iterator it) {
        it.getClass();
        this.f23027a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f23027a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((Map.Entry) this.f23027a.next()).getValue();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f23027a.remove();
    }
}
