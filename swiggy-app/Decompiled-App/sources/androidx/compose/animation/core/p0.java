package androidx.compose.animation.core;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f2616a = new AtomicReference(null);
    public final kotlinx.coroutines.sync.c b = kotlinx.coroutines.sync.d.a();

    public static Object a(p0 p0Var, Function1 function1, kotlin.coroutines.d dVar) {
        MutatePriority mutatePriority = MutatePriority.Default;
        p0Var.getClass();
        return kotlinx.coroutines.n.k(new MutatorMutex$mutate$2(mutatePriority, p0Var, function1, null), dVar);
    }
}
