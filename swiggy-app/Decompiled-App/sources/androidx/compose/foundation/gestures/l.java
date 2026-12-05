package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.t1;
import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class l implements f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f3390a;
    public final k b = new k(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t1 f3391c = new t1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3394f;

    public l(Function1 function1) {
        this.f3390a = function1;
        Boolean bool = Boolean.FALSE;
        this.f3392d = androidx.compose.runtime.t.p(bool);
        this.f3393e = androidx.compose.runtime.t.p(bool);
        this.f3394f = androidx.compose.runtime.t.p(bool);
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean a() {
        return ((Boolean) ((w2) this.f3392d).getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final Object c(MutatePriority mutatePriority, Function2 function2, kotlin.coroutines.d dVar) throws Throwable {
        Object objK = kotlinx.coroutines.n.k(new DefaultScrollableState$scroll$2(this, mutatePriority, function2, null), dVar);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final float e(float f2) {
        return ((Number) this.f3390a.invoke(Float.valueOf(f2))).floatValue();
    }
}
