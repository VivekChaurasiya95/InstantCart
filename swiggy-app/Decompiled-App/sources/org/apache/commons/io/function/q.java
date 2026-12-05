package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class q implements IOPredicate, IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88958a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i2) {
        this.f88958a = i2;
        this.b = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return ((IOBaseStream) this.b).onClose((IORunnable) obj);
    }

    @Override // org.apache.commons.io.function.IOPredicate
    public boolean test(Object obj) {
        int i2 = this.f88958a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return ((IOPredicate) obj2).lambda$negate$3(obj);
            default:
                return obj2.equals(obj);
        }
    }
}
