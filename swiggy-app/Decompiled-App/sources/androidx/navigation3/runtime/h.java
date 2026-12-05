package androidx.navigation3.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class h {
    public static final int $stable = 0;

    @NotNull
    private final kotlin.jvm.functions.c decorate;

    @NotNull
    private final Function1<Object, Unit> onPop;

    public h(Function1 function1, androidx.compose.runtime.internal.f fVar) {
        this.onPop = function1;
        this.decorate = fVar;
    }

    @NotNull
    public final kotlin.jvm.functions.c getDecorate$navigation3_runtime() {
        return this.decorate;
    }

    @NotNull
    public final Function1<Object, Unit> getOnPop$navigation3_runtime() {
        return this.onPop;
    }
}
