package io.ktor.util;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public interface h {
    static {
        int i2 = g.f86272a;
    }

    Set a();

    default void b(Function2 function2) {
        for (Map.Entry entry : a()) {
            function2.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    boolean c();

    List d(String str);

    default String get(String str) {
        List listD = d(str);
        if (listD != null) {
            return (String) CollectionsKt.firstOrNull(listD);
        }
        return null;
    }

    boolean isEmpty();
}
