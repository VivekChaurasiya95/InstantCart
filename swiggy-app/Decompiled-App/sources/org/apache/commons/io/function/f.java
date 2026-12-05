package org.apache.commons.io.function;

import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88945a;
    public final /* synthetic */ IOBiFunction b;

    public /* synthetic */ f(IOBiFunction iOBiFunction, int i2) {
        this.f88945a = i2;
        this.b = iOBiFunction;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i2 = this.f88945a;
        IOBiFunction iOBiFunction = this.b;
        switch (i2) {
            case 0:
                return iOBiFunction.lambda$asBiFunction$1(obj, obj2);
            default:
                return IOStream.lambda$reduce$21(iOBiFunction, obj, obj2);
        }
    }
}
