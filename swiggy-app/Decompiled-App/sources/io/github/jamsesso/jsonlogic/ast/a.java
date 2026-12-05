package io.github.jamsesso.jsonlogic.ast;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements c, List {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f85731a;

    public a(List list) {
        this.f85731a = list;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        throw new UnsupportedOperationException("json-logic arrays are immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("json-logic arrays are immutable");
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c get(int i2) {
        return (c) this.f85731a.get(i2);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("json-logic arrays are immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f85731a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f85731a.containsAll(collection);
    }

    @Override // io.github.jamsesso.jsonlogic.ast.c
    public final JsonLogicNodeType getType() {
        return JsonLogicNodeType.ARRAY;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f85731a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f85731a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f85731a.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return this.f85731a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.f85731a.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("json-logic arrays are immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("json-logic arrays are immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("json-logic arrays are immutable");
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        throw new UnsupportedOperationException("json-logic arrays are immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f85731a.size();
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        return this.f85731a.subList(i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return this.f85731a.toArray();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return this.f85731a.listIterator(i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f85731a.toArray(objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException("json-logic arrays are immutable");
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        throw new UnsupportedOperationException("json-logic arrays are immutable");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("json-logic arrays are immutable");
    }
}
