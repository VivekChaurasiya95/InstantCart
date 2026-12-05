package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.o1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends androidx.compose.foundation.lazy.layout.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f4425a;
    public final o1 b;

    public v(kotlin.jvm.functions.d dVar, Function1 function1, int i2) {
        this.f4425a = function1;
        o1 o1Var = new o1();
        o1Var.a(i2, new r(function1, dVar));
        this.b = o1Var;
    }

    @Override // androidx.compose.foundation.lazy.layout.r
    public final o1 h() {
        return this.b;
    }
}
