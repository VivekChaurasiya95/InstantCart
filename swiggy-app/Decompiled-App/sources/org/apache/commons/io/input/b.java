package org.apache.commons.io.input;

import java.io.IOException;
import java.util.function.Supplier;
import org.apache.commons.io.output.BrokenOutputStream;
import org.apache.commons.io.output.BrokenWriter;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88976a;
    public final /* synthetic */ IOException b;

    public /* synthetic */ b(IOException iOException, int i2) {
        this.f88976a = i2;
        this.b = iOException;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i2 = this.f88976a;
        IOException iOException = this.b;
        switch (i2) {
            case 0:
                return BrokenInputStream.lambda$new$1(iOException);
            case 1:
                return BrokenReader.lambda$new$1(iOException);
            case 2:
                return BrokenOutputStream.lambda$new$1(iOException);
            default:
                return BrokenWriter.lambda$new$1(iOException);
        }
    }
}
