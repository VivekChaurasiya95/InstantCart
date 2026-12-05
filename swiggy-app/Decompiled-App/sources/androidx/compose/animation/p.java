package androidx.compose.animation;

/* JADX INFO: loaded from: classes3.dex */
public interface p {
    androidx.compose.animation.core.q1 a();

    default androidx.compose.ui.q b(androidx.compose.ui.q qVar, final f0 f0Var, final g0 g0Var) {
        return androidx.compose.ui.j.a(qVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(1840112047);
                androidx.compose.ui.q qVarThen = ((androidx.compose.ui.q) obj).then(c0.a(this.b.a(), f0Var, g0Var, null, "animateEnterExit", i0Var, 0, 12));
                i0Var.s(false);
                return qVarThen;
            }
        });
    }
}
