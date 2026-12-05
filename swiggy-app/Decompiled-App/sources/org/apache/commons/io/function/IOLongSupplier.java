package org.apache.commons.io.function;

import java.io.IOException;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: classes8.dex */
@FunctionalInterface
public interface IOLongSupplier {
    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default long lambda$asSupplier$0() {
        return Uncheck.getAsLong(this);
    }

    default LongSupplier asSupplier() {
        return new LongSupplier() { // from class: org.apache.commons.io.function.p
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return this.f88957a.lambda$asSupplier$0();
            }
        };
    }

    long getAsLong() throws IOException;
}
