package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class q extends p {
    public static a b(Iterator it) {
        it.getClass();
        return new a(new kotlin.io.o(it, 2));
    }

    public static Sequence c(Function1 function1, Object obj) {
        return obj == null ? h.f87518a : new l(new in.swiggy.android.swiggylytics.eventHandlers.a(obj, 7), function1);
    }
}
