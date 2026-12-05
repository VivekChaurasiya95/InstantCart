package com.google.android.play.integrity.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class au extends as {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object[] f22866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final au f22867f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f22868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f22869d;

    static {
        Object[] objArr = new Object[0];
        f22866e = objArr;
        f22867f = new au(objArr, objArr);
    }

    public au(Object[] objArr, Object[] objArr2) {
        this.f22868c = objArr;
        this.f22869d = objArr2;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int a(Object[] objArr) {
        System.arraycopy(this.f22868c, 0, objArr, 0, 0);
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int b() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int c() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f22869d.length;
        return false;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final Object[] d() {
        return this.f22868c;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ar arVar = this.b;
        if (arVar == null) {
            g gVar = ar.b;
            arVar = at.f22864d;
            this.b = arVar;
        }
        return arVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }
}
