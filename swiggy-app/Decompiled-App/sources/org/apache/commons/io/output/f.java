package org.apache.commons.io.output;

import java.io.IOException;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOTriConsumer;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements IOFunction, IOTriConsumer, IOTriFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89001a;
    public final /* synthetic */ UncheckedFilterWriter b;

    public /* synthetic */ f(UncheckedFilterWriter uncheckedFilterWriter, int i2) {
        this.f89001a = i2;
        this.b = uncheckedFilterWriter;
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public void accept(Object obj, Object obj2, Object obj3) throws IOException {
        int i2 = this.f89001a;
        UncheckedFilterWriter uncheckedFilterWriter = this.b;
        switch (i2) {
            case 2:
                uncheckedFilterWriter.lambda$write$9((String) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                break;
            default:
                uncheckedFilterWriter.lambda$write$6((char[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                break;
        }
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        int i2 = this.f89001a;
        UncheckedFilterWriter uncheckedFilterWriter = this.b;
        switch (i2) {
            case 0:
                return uncheckedFilterWriter.lambda$append$1((CharSequence) obj);
            default:
                return uncheckedFilterWriter.lambda$append$0(((Character) obj).charValue());
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        return this.b.lambda$append$2((CharSequence) obj, iIntValue, iIntValue2);
    }
}
