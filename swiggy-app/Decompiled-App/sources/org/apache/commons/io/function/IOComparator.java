package org.apache.commons.io.function;

import java.io.IOException;
import java.util.Comparator;

/* JADX INFO: loaded from: classes8.dex */
@FunctionalInterface
public interface IOComparator<T> {
    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default int lambda$asComparator$0(Object obj, Object obj2) {
        return Uncheck.compare(this, obj, obj2);
    }

    default Comparator<T> asComparator() {
        return new i(this, 0);
    }

    int compare(T t, T t2) throws IOException;
}
