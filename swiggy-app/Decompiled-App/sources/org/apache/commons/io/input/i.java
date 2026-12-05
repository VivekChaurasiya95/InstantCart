package org.apache.commons.io.input;

import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements IOSupplier, IOTriFunction, IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88985a;
    public final /* synthetic */ UncheckedFilterInputStream b;

    public /* synthetic */ i(UncheckedFilterInputStream uncheckedFilterInputStream, int i2) {
        this.f88985a = i2;
        this.b = uncheckedFilterInputStream;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        int i2 = this.f88985a;
        UncheckedFilterInputStream uncheckedFilterInputStream = this.b;
        switch (i2) {
            case 3:
                return uncheckedFilterInputStream.lambda$skip$6(((Long) obj).longValue());
            default:
                return uncheckedFilterInputStream.lambda$read$3((byte[]) obj);
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        int i2 = this.f88985a;
        UncheckedFilterInputStream uncheckedFilterInputStream = this.b;
        switch (i2) {
            case 0:
                return uncheckedFilterInputStream.lambda$read$2();
            default:
                return uncheckedFilterInputStream.lambda$available$0();
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        return this.b.lambda$read$4((byte[]) obj, iIntValue, iIntValue2);
    }
}
