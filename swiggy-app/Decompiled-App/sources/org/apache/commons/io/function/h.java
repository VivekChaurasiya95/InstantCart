package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements IOBinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88947a;
    public final /* synthetic */ IOComparator b;

    public /* synthetic */ h(IOComparator iOComparator, int i2) {
        this.f88947a = i2;
        this.b = iOComparator;
    }

    @Override // org.apache.commons.io.function.IOBiFunction
    public final Object apply(Object obj, Object obj2) {
        int i2 = this.f88947a;
        IOComparator iOComparator = this.b;
        switch (i2) {
            case 0:
                return IOBinaryOperator.lambda$maxBy$0(iOComparator, obj, obj2);
            default:
                return IOBinaryOperator.lambda$minBy$1(iOComparator, obj, obj2);
        }
    }
}
