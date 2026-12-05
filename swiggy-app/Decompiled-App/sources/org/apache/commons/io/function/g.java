package org.apache.commons.io.function;

import java.util.function.BinaryOperator;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements BinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88946a;
    public final /* synthetic */ IOBinaryOperator b;

    public /* synthetic */ g(IOBinaryOperator iOBinaryOperator, int i2) {
        this.f88946a = i2;
        this.b = iOBinaryOperator;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i2 = this.f88946a;
        IOBinaryOperator iOBinaryOperator = this.b;
        switch (i2) {
            case 0:
                return iOBinaryOperator.lambda$asBinaryOperator$2(obj, obj2);
            case 1:
                return Erase.apply(iOBinaryOperator, obj, obj2);
            case 2:
                return Erase.apply(iOBinaryOperator, obj, obj2);
            default:
                return Erase.apply(iOBinaryOperator, obj, obj2);
        }
    }
}
