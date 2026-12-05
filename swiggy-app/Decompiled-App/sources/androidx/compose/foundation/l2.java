package androidx.compose.foundation;

import androidx.compose.runtime.s2;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class l2 implements androidx.compose.foundation.gestures.f1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.work.impl.model.e f3528j = new androidx.work.impl.model.e(1, new k2(0), new androidx.activity.m0(11));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.g1 f3529a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3533f;
    public final androidx.compose.runtime.g1 b = androidx.compose.runtime.j.p(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.g1 f3530c = androidx.compose.runtime.j.p(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.l f3531d = new androidx.compose.foundation.interaction.l();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.g1 f3532e = androidx.compose.runtime.j.p(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.l f3534g = new androidx.compose.foundation.gestures.l(new o1(this, 1));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.a0 f3535h = androidx.compose.runtime.t.h(new j2(this, 0));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.a0 f3536i = androidx.compose.runtime.t.h(new j2(this, 1));

    public l2(int i2) {
        this.f3529a = androidx.compose.runtime.j.p(i2);
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean a() {
        return this.f3534g.a();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean b() {
        return ((Boolean) this.f3536i.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final Object c(MutatePriority mutatePriority, Function2 function2, kotlin.coroutines.d dVar) throws Throwable {
        Object objC = this.f3534g.c(mutatePriority, function2, dVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean d() {
        return ((Boolean) this.f3535h.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final float e(float f2) {
        return this.f3534g.e(f2);
    }

    public final int f() {
        return ((s2) this.f3532e).i();
    }

    public final int g() {
        return ((s2) this.f3529a).i();
    }
}
