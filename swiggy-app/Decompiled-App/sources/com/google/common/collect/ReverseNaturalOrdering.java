package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class ReverseNaturalOrdering extends j1 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReverseNaturalOrdering f23007a = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f23007a;
    }

    @Override // com.google.common.collect.j1
    public final j1 c() {
        return NaturalOrdering.f22977a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
