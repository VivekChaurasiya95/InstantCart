package org.apache.commons.io.function;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
@FunctionalInterface
public interface IOQuadFunction<T, U, V, W, R> {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default Object lambda$andThen$0(IOFunction iOFunction, Object obj, Object obj2, Object obj3, Object obj4) throws IOException {
        return iOFunction.apply(apply(obj, obj2, obj3, obj4));
    }

    default <X> IOQuadFunction<T, U, V, W, X> andThen(IOFunction<? super R, ? extends X> iOFunction) {
        Objects.requireNonNull(iOFunction);
        return new com.phonepe.intent.sdk.api.c(25, this, iOFunction);
    }

    R apply(T t, U u, V v, W w) throws IOException;
}
