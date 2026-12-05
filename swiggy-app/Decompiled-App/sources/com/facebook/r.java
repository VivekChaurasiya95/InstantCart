package com.facebook;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractList {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f16390e = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f16391a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f16392c;
    public final String b = String.valueOf(Integer.valueOf(f16390e.incrementAndGet()));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f16393d = new ArrayList();

    public r(p... pVarArr) {
        List listAsList = Arrays.asList(pVarArr);
        listAsList.getClass();
        this.f16392c = new ArrayList(listAsList);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        p pVar = (p) obj;
        pVar.getClass();
        return this.f16392c.add(pVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f16392c.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof p) {
            return super.contains((p) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return (p) this.f16392c.get(i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof p) {
            return super.indexOf((p) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof p) {
            return super.lastIndexOf((p) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof p) {
            return super.remove((p) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        p pVar = (p) obj;
        pVar.getClass();
        return (p) this.f16392c.set(i2, pVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16392c.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        p pVar = (p) obj;
        pVar.getClass();
        this.f16392c.add(i2, pVar);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        return (p) this.f16392c.remove(i2);
    }

    public r(Collection collection) {
        this.f16392c = new ArrayList(collection);
    }
}
