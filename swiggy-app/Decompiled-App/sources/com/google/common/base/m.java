package com.google.common.base;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public interface m extends Predicate {
    boolean apply(Object obj);

    @Override // java.util.function.Predicate
    default boolean test(Object obj) {
        return apply(obj);
    }
}
