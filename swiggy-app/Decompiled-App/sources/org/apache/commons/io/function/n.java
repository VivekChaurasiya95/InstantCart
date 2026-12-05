package org.apache.commons.io.function;

import java.util.function.Function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n implements IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88954a;
    public final /* synthetic */ IOFunction b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function f88955c;

    public /* synthetic */ n(IOFunction iOFunction, Function function, int i2) {
        this.f88954a = i2;
        this.b = iOFunction;
        this.f88955c = function;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        int i2 = this.f88954a;
        Function function = this.f88955c;
        IOFunction iOFunction = this.b;
        switch (i2) {
            case 0:
                return iOFunction.lambda$compose$5(function, obj);
            default:
                return iOFunction.lambda$andThen$1(function, obj);
        }
    }
}
