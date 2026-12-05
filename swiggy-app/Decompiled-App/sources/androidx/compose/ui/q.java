package androidx.compose.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public interface q {
    boolean all(Function1 function1);

    Object foldIn(Object obj, Function2 function2);

    default q then(q qVar) {
        return qVar == n.b ? this : new h(this, qVar);
    }
}
