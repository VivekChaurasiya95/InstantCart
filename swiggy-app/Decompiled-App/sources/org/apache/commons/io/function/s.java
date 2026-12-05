package org.apache.commons.io.function;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class s implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88961a;
    public final /* synthetic */ IOPredicate b;

    public /* synthetic */ s(IOPredicate iOPredicate, int i2) {
        this.f88961a = i2;
        this.b = iOPredicate;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f88961a;
        IOPredicate iOPredicate = this.b;
        switch (i2) {
            case 0:
                return iOPredicate.lambda$asPredicate$2(obj);
            case 1:
                return Erase.test(iOPredicate, obj);
            case 2:
                return Erase.test(iOPredicate, obj);
            case 3:
                return Erase.test(iOPredicate, obj);
            default:
                return Erase.test(iOPredicate, obj);
        }
    }
}
