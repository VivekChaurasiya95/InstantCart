package arrow.typeclasses;

import arrow.core.e;
import arrow.core.f;
import arrow.core.g;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static arrow.core.d a(arrow.core.d dVar, final Function1 function1) {
        return dVar.a(new Function1<Object, f>() { // from class: arrow.typeclasses.FunctorFilter$filter$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((Boolean) function1.invoke(obj)).booleanValue() ? new g(obj) : e.f12916a;
            }
        });
    }
}
