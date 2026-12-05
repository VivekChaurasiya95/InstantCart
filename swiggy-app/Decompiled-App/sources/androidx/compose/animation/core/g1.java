package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2539a;
    public final /* synthetic */ q1 b;

    public /* synthetic */ g1(q1 q1Var, int i2) {
        this.f2539a = i2;
        this.b = q1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f2539a;
        q1 q1Var = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf((Intrinsics.e(((w2) q1Var.f2632d).getValue(), q1Var.f2630a.h()) && q1Var.f2635g.i() == Long.MIN_VALUE && !((Boolean) ((w2) q1Var.f2636h).getValue()).booleanValue()) ? false : true);
            case 1:
                return Long.valueOf(q1Var.b());
            default:
                return Boolean.valueOf(q1Var.f2635g.i() != Long.MIN_VALUE);
        }
    }
}
