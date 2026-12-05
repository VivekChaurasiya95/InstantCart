package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35602a = 0;
    public final /* synthetic */ androidx.compose.ui.graphics.m0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f35603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f35604d;

    public /* synthetic */ t4(androidx.compose.ui.graphics.m0 m0Var, int i2, androidx.compose.ui.q qVar, int i3) {
        this.b = m0Var;
        this.f35604d = i2;
        this.f35603c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35602a;
        int i3 = this.f35604d;
        androidx.compose.ui.q qVar = this.f35603c;
        androidx.compose.ui.graphics.m0 m0Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                kc.c(m0Var, i3, qVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                kc.j(m0Var, qVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ t4(androidx.compose.ui.graphics.m0 m0Var, androidx.compose.ui.q qVar, int i2) {
        this.b = m0Var;
        this.f35603c = qVar;
        this.f35604d = i2;
    }
}
