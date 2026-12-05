package androidx.compose.ui.semantics;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f8245a = new AtomicInteger(0);

    public static final androidx.compose.ui.q a(androidx.compose.ui.q qVar, Function1 function1) {
        return qVar.then(new c(function1));
    }

    public static final androidx.compose.ui.q b(androidx.compose.ui.q qVar, boolean z, Function1 function1) {
        return qVar.then(new b(function1, z));
    }
}
