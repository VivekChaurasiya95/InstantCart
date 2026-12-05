package kotlinx.serialization.modules;

import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes8.dex */
public interface e {
    void b(kotlin.reflect.c cVar, kotlin.reflect.c cVar2, KSerializer kSerializer);

    void d(kotlin.reflect.c cVar, Function1 function1);

    default void e(kotlin.reflect.c cVar, KSerializer kSerializer) {
        g(cVar, new in.swiggy.dls.componentkit.orderitemcard.ui.c(kSerializer, 27));
    }

    void f(kotlin.reflect.c cVar, Function1 function1);

    void g(kotlin.reflect.c cVar, Function1 function1);
}
