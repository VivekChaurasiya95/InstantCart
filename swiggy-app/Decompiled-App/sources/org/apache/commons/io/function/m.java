package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88952a;
    public final /* synthetic */ IOFunction b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IOFunction f88953c;

    public /* synthetic */ m(IOFunction iOFunction, IOFunction iOFunction2, int i2) {
        this.f88952a = i2;
        this.b = iOFunction;
        this.f88953c = iOFunction2;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        int i2 = this.f88952a;
        IOFunction iOFunction = this.f88953c;
        IOFunction iOFunction2 = this.b;
        switch (i2) {
            case 0:
                return iOFunction2.lambda$andThen$3(iOFunction, obj);
            default:
                return iOFunction2.lambda$compose$6(iOFunction, obj);
        }
    }
}
