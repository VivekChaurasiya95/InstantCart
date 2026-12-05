package arrow.core.extensions;

import androidx.work.impl.model.p;
import arrow.core.b;
import arrow.core.c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static c a(c cVar, final Function1 function1) {
        Function1<Object, c<Object, Object>> function2 = new Function1<Object, c<Object, Object>>() { // from class: arrow.core.extensions.EitherMonad$flatMap$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return (c) ((arrow.a) function1.invoke(obj));
            }
        };
        if (cVar instanceof b) {
            return (c) function2.invoke(((b) cVar).f12914a);
        }
        if (cVar instanceof arrow.core.a) {
            return cVar;
        }
        p.j();
        return null;
    }
}
