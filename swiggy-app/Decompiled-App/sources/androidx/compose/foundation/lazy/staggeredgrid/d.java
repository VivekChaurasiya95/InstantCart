package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.o1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends androidx.compose.foundation.lazy.layout.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o1 f4156a;
    public final i.c b;

    public d(Function1 function1) {
        o1 o1Var = new o1();
        this.f4156a = o1Var;
        this.b = new i.c(o1Var, 11);
        function1.invoke(this);
    }

    @Override // androidx.compose.foundation.lazy.layout.r
    public final o1 h() {
        return this.f4156a;
    }
}
