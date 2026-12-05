package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34711a;
    public final /* synthetic */ androidx.compose.ui.graphics.m0 b;

    public /* synthetic */ c0(androidx.compose.ui.graphics.m0 m0Var, int i2, int i3) {
        this.f34711a = i3;
        this.b = m0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f34711a;
        androidx.compose.ui.graphics.m0 m0Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                s0.c(m0Var, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                s0.t(m0Var, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                s0.v(m0Var, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
