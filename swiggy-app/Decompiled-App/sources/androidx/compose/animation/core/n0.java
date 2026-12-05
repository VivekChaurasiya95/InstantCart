package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2600d;

    public n0(Object obj) {
        super(0);
        this.f2599c = androidx.compose.runtime.t.p(obj);
        this.f2600d = androidx.compose.runtime.t.p(obj);
    }

    @Override // androidx.compose.animation.core.v1
    public final Object h() {
        return ((w2) this.f2599c).getValue();
    }

    @Override // androidx.compose.animation.core.v1
    public final Object j() {
        return ((w2) this.f2600d).getValue();
    }

    @Override // androidx.compose.animation.core.v1
    public final void n(Object obj) {
        ((w2) this.f2599c).setValue(obj);
    }

    @Override // androidx.compose.animation.core.v1
    public final void r(q1 q1Var) {
    }

    @Override // androidx.compose.animation.core.v1
    public final void s() {
    }

    public final boolean w() {
        return Intrinsics.e(((w2) this.f2599c).getValue(), ((w2) this.f2600d).getValue()) && !((Boolean) ((w2) ((androidx.compose.runtime.h1) this.b)).getValue()).booleanValue();
    }

    public final void x(Boolean bool) {
        ((w2) this.f2600d).setValue(bool);
    }
}
