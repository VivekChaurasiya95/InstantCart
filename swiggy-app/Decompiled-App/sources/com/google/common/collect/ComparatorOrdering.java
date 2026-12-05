package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class ComparatorOrdering<T> extends j1 implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator f22929a;

    public ComparatorOrdering(Comparator comparator) {
        this.f22929a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f22929a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ComparatorOrdering) {
            return this.f22929a.equals(((ComparatorOrdering) obj).f22929a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22929a.hashCode();
    }

    public final String toString() {
        return this.f22929a.toString();
    }
}
