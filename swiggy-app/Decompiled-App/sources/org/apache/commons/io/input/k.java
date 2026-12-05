package org.apache.commons.io.input;

import java.nio.CharBuffer;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements IOSupplier, IOTriFunction, IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88987a;
    public final /* synthetic */ UncheckedFilterReader b;

    public /* synthetic */ k(UncheckedFilterReader uncheckedFilterReader, int i2) {
        this.f88987a = i2;
        this.b = uncheckedFilterReader;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        int i2 = this.f88987a;
        UncheckedFilterReader uncheckedFilterReader = this.b;
        switch (i2) {
            case 2:
                return uncheckedFilterReader.lambda$read$5((CharBuffer) obj);
            case 3:
                return uncheckedFilterReader.lambda$read$3((char[]) obj);
            default:
                return uncheckedFilterReader.lambda$skip$8(((Long) obj).longValue());
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        int i2 = this.f88987a;
        UncheckedFilterReader uncheckedFilterReader = this.b;
        switch (i2) {
            case 0:
                return uncheckedFilterReader.lambda$read$2();
            default:
                return uncheckedFilterReader.lambda$ready$6();
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        return this.b.lambda$read$4((char[]) obj, iIntValue, iIntValue2);
    }
}
