package com.google.common.collect;

import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l1 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23059a;
    public final /* synthetic */ Set b;

    public /* synthetic */ l1(Set set, int i2) {
        this.f23059a = i2;
        this.b = set;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f23059a;
        Set set = this.b;
        switch (i2) {
            case 0:
                return !set.contains(obj);
            default:
                return set.contains(obj);
        }
    }
}
