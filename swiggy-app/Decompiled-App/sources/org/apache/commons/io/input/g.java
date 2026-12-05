package org.apache.commons.io.input;

import java.nio.CharBuffer;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements IOFunction, IOSupplier, IOTriFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88983a;
    public final /* synthetic */ UncheckedBufferedReader b;

    public /* synthetic */ g(UncheckedBufferedReader uncheckedBufferedReader, int i2) {
        this.f88983a = i2;
        this.b = uncheckedBufferedReader;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        int i2 = this.f88983a;
        UncheckedBufferedReader uncheckedBufferedReader = this.b;
        switch (i2) {
            case 0:
                return uncheckedBufferedReader.lambda$read$3((char[]) obj);
            case 1:
            default:
                return uncheckedBufferedReader.lambda$skip$9(((Long) obj).longValue());
            case 2:
                return uncheckedBufferedReader.lambda$read$5((CharBuffer) obj);
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        int i2 = this.f88983a;
        UncheckedBufferedReader uncheckedBufferedReader = this.b;
        switch (i2) {
            case 1:
                return uncheckedBufferedReader.lambda$readLine$6();
            case 5:
                return uncheckedBufferedReader.lambda$read$2();
            default:
                return uncheckedBufferedReader.lambda$ready$7();
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        return this.b.lambda$read$4((char[]) obj, iIntValue, iIntValue2);
    }
}
