package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.k2;
import androidx.compose.foundation.lazy.layout.o1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends androidx.compose.foundation.lazy.layout.r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k2 f3811d = new k2(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f3812a = new x(this);
    public final o1 b = new o1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3813c;

    public h(Function1 function1) {
        function1.invoke(this);
    }

    public static void m(h hVar, String str, Object obj, androidx.compose.runtime.internal.f fVar) {
        int i2 = 1;
        hVar.b.a(1, new g(new androidx.compose.foundation.lazy.j(str, 0), f3811d, new androidx.compose.foundation.lazy.j(obj, i2), new androidx.compose.runtime.internal.f(new androidx.compose.foundation.lazy.k(fVar, i2), true, -291643851)));
    }

    @Override // androidx.compose.foundation.lazy.layout.r
    public final o1 h() {
        return this.b;
    }

    public final void n(int i2, Function1 function1, Function2 function2, Function1 function3, androidx.compose.runtime.internal.f fVar) {
        this.b.a(i2, new g(function1, function2 == null ? f3811d : function2, function3, fVar));
        if (function2 != null) {
            this.f3813c = true;
        }
    }
}
