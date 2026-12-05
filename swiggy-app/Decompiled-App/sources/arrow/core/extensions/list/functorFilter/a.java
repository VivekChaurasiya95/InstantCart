package arrow.core.extensions.list.functorFilter;

import arrow.core.d;
import arrow.typeclasses.b;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final List a(List list, Function1 function1) {
        list.getClass();
        return b.a(new d(list), function1);
    }
}
