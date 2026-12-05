package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j1 implements Comparator {
    public static j1 a(Comparator comparator) {
        return comparator instanceof j1 ? (j1) comparator : new ComparatorOrdering(comparator);
    }

    public static j1 b() {
        return NaturalOrdering.f22977a;
    }

    public j1 c() {
        return new ReverseOrdering(this);
    }
}
