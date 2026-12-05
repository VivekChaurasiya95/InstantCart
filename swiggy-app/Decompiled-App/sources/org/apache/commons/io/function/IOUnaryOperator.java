package org.apache.commons.io.function;

import java.io.IOException;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes8.dex */
@FunctionalInterface
public interface IOUnaryOperator<T> extends IOFunction<T, T> {
    static <T> IOUnaryOperator<T> identity() {
        return new a(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default Object lambda$asUnaryOperator$1(Object obj) {
        return Uncheck.apply(this, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ Object lambda$identity$0(Object obj) throws IOException {
        return obj;
    }

    default UnaryOperator<T> asUnaryOperator() {
        return new UnaryOperator() { // from class: org.apache.commons.io.function.w
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f88965a.lambda$asUnaryOperator$1(obj);
            }
        };
    }
}
