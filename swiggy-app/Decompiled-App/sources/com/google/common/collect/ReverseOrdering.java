package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class ReverseOrdering<T> extends j1 implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f23008a;

    public ReverseOrdering(j1 j1Var) {
        this.f23008a = j1Var;
    }

    @Override // com.google.common.collect.j1
    public final j1 c() {
        return this.f23008a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f23008a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReverseOrdering) {
            return this.f23008a.equals(((ReverseOrdering) obj).f23008a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f23008a.hashCode();
    }

    public final String toString() {
        return this.f23008a + ".reverse()";
    }
}
