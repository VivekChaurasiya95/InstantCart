package org.apache.commons.io.function;

import java.util.function.Function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88951a;
    public final /* synthetic */ IOFunction b;

    public /* synthetic */ l(IOFunction iOFunction, int i2) {
        this.f88951a = i2;
        this.b = iOFunction;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i2 = this.f88951a;
        IOFunction iOFunction = this.b;
        switch (i2) {
            case 0:
                return iOFunction.lambda$asFunction$4(obj);
            case 1:
                return Erase.apply(iOFunction, obj);
            case 2:
                return IOStream.lambda$flatMap$6(iOFunction, obj);
            case 3:
                return IOStream.lambda$flatMapToInt$8(iOFunction, obj);
            case 4:
                return IOStream.lambda$flatMapToLong$9(iOFunction, obj);
            default:
                return IOStream.lambda$flatMapToDouble$7(iOFunction, obj);
        }
    }
}
