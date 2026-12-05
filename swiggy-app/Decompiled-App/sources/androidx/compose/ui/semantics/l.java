package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f8228a;
    public final Function0 b;

    public l(Function0 function0, Function0 function1) {
        this.f8228a = function0;
        this.b = function1;
    }

    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f8228a.invoke()).floatValue() + ", maxValue=" + ((Number) this.b.invoke()).floatValue() + ", reverseScrolling=false)";
    }
}
