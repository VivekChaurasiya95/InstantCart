package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class r implements IOPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88959a;
    public final /* synthetic */ IOPredicate b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IOPredicate f88960c;

    public /* synthetic */ r(IOPredicate iOPredicate, IOPredicate iOPredicate2, int i2) {
        this.f88959a = i2;
        this.b = iOPredicate;
        this.f88960c = iOPredicate2;
    }

    @Override // org.apache.commons.io.function.IOPredicate
    public final boolean test(Object obj) {
        int i2 = this.f88959a;
        IOPredicate iOPredicate = this.f88960c;
        IOPredicate iOPredicate2 = this.b;
        switch (i2) {
            case 0:
                return iOPredicate2.lambda$or$4(iOPredicate, obj);
            default:
                return iOPredicate2.lambda$and$1(iOPredicate, obj);
        }
    }
}
