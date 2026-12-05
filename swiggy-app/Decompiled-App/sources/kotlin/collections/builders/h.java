package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapBuilder f87332a;

    public h(MapBuilder mapBuilder) {
        this.f87332a = mapBuilder;
    }

    @Override // kotlin.collections.m
    public final int a() {
        return this.f87332a.f87310i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        ((Map.Entry) obj).getClass();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.collections.builders.a
    public final boolean b(Map.Entry entry) {
        entry.getClass();
        MapBuilder mapBuilder = this.f87332a;
        mapBuilder.getClass();
        int iH = mapBuilder.h(entry.getKey());
        if (iH < 0) {
            return false;
        }
        Object[] objArr = mapBuilder.b;
        objArr.getClass();
        return Intrinsics.e(objArr[iH], entry.getValue());
    }

    @Override // kotlin.collections.builders.a
    public final boolean c(Map.Entry entry) {
        entry.getClass();
        MapBuilder mapBuilder = this.f87332a;
        mapBuilder.getClass();
        entry.getClass();
        mapBuilder.c();
        int iH = mapBuilder.h(entry.getKey());
        if (iH < 0) {
            return false;
        }
        Object[] objArr = mapBuilder.b;
        objArr.getClass();
        if (!Intrinsics.e(objArr[iH], entry.getValue())) {
            return false;
        }
        mapBuilder.l(iH);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f87332a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        return this.f87332a.e(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f87332a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        MapBuilder mapBuilder = this.f87332a;
        mapBuilder.getClass();
        return new f(mapBuilder, 0);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        this.f87332a.c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        this.f87332a.c();
        return super.retainAll(collection);
    }
}
