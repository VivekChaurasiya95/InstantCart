package androidx.compose.ui.input.key;

import androidx.compose.ui.q;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final q a(q qVar, Function1 function1) {
        return qVar.then(new c(function1, null));
    }

    public static final q b(q qVar, Function1 function1) {
        return qVar.then(new c(null, function1));
    }
}
