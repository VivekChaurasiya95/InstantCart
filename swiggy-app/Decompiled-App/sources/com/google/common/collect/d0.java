package com.google.common.collect;

import java.util.Collection;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23029a;
    public final /* synthetic */ Collection b;

    public /* synthetic */ d0(int i2, Collection collection) {
        this.f23029a = i2;
        this.b = collection;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f23029a;
        Collection collection = this.b;
        switch (i2) {
            case 0:
                return collection.contains(obj);
            default:
                return !collection.contains(obj);
        }
    }
}
