package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ImmutableSortedSet<E> extends ImmutableSortedSetFauxverideShim<E> implements NavigableSet<E>, r1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Comparator f22962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient ImmutableSortedSet f22963e;

    public static class SerializedForm<E> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Comparator f22964a;
        public final Object[] b;

        public SerializedForm(Comparator comparator, Object[] objArr) {
            this.f22964a = comparator;
            this.b = objArr;
        }

        public Object readResolve() {
            w0 w0Var = new w0(this.f22964a);
            Object[] objArr = this.b;
            kotlin.jvm.internal.u.r(objArr.length, objArr);
            for (Object obj : objArr) {
                w0Var.L(obj);
            }
            return w0Var.J();
        }
    }

    public ImmutableSortedSet(Comparator comparator) {
        this.f22962d = comparator;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static RegularImmutableSortedSet w(Comparator comparator) {
        return NaturalOrdering.f22977a != comparator ? new RegularImmutableSortedSet(RegularImmutableList.f22991d, comparator) : RegularImmutableSortedSet.f23005g;
    }

    @Override // java.util.SortedSet, com.google.common.collect.r1
    public final Comparator comparator() {
        return this.f22962d;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        ImmutableSortedSet immutableSortedSetW = this.f22963e;
        if (immutableSortedSetW == null) {
            RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(regularImmutableSortedSet.f22962d);
            immutableSortedSetW = regularImmutableSortedSet.isEmpty() ? w(comparatorReverseOrder) : new RegularImmutableSortedSet(regularImmutableSortedSet.f23006f.q(), comparatorReverseOrder);
            this.f22963e = immutableSortedSetW;
            immutableSortedSetW.f22963e = this;
        }
        return immutableSortedSetW;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        return regularImmutableSortedSet.y(0, regularImmutableSortedSet.z(obj, z));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        return regularImmutableSortedSet.y(regularImmutableSortedSet.A(obj, true), regularImmutableSortedSet.f23006f.size());
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(this.f22962d, toArray(ImmutableCollection.f22933a));
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        com.google.android.gms.dynamite.f.K(this.f22962d.compare(obj, obj2) <= 0);
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        RegularImmutableSortedSet regularImmutableSortedSetY = regularImmutableSortedSet.y(regularImmutableSortedSet.A(obj, z), regularImmutableSortedSet.f23006f.size());
        return regularImmutableSortedSetY.y(0, regularImmutableSortedSetY.z(obj2, z2));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        return regularImmutableSortedSet.y(0, regularImmutableSortedSet.z(obj, false));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) this;
        return regularImmutableSortedSet.y(regularImmutableSortedSet.A(obj, z), regularImmutableSortedSet.f23006f.size());
    }
}
