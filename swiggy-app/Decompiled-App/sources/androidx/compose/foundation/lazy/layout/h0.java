package androidx.compose.foundation.lazy.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3994a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h0(Object obj, int i2) {
        this.f3994a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f3994a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                g0 g0Var = ((k0) obj).f4019j;
                if (g0Var != null) {
                    androidx.compose.ui.node.k.f(g0Var);
                }
                return Unit.f87273a;
            default:
                return (o0) ((Function0) ((androidx.compose.runtime.h1) obj).getValue()).invoke();
        }
    }
}
