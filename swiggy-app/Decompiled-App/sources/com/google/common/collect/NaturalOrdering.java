package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class NaturalOrdering extends j1 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NaturalOrdering f22977a = new NaturalOrdering();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f22977a;
    }

    @Override // com.google.common.collect.j1
    public final j1 c() {
        return ReverseNaturalOrdering.f23007a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
