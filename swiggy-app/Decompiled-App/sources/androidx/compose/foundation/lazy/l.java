package androidx.compose.foundation.lazy;

import androidx.activity.m0;
import androidx.compose.foundation.lazy.layout.o1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends androidx.compose.foundation.lazy.layout.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o1 f3898a = new o1();

    public l(Function1 function1) {
        function1.invoke(this);
    }

    public static void m(l lVar, Object obj, androidx.compose.runtime.internal.f fVar, int i2) {
        if ((i2 & 1) != 0) {
            obj = null;
        }
        int i3 = 0;
        lVar.f3898a.a(1, new i(obj != null ? new j(obj, i3) : null, new m0(27), new androidx.compose.runtime.internal.f(new k(fVar, i3), true, -857469575)));
    }

    public static /* synthetic */ void o(l lVar, int i2, Function1 function1, androidx.compose.runtime.internal.f fVar, int i3) {
        if ((i3 & 2) != 0) {
            function1 = null;
        }
        lVar.n(i2, function1, y.f4286a, fVar);
    }

    @Override // androidx.compose.foundation.lazy.layout.r
    public final o1 h() {
        return this.f3898a;
    }

    public final void n(int i2, Function1 function1, Function1 function2, androidx.compose.runtime.internal.f fVar) {
        this.f3898a.a(i2, new i(function1, function2, fVar));
    }
}
