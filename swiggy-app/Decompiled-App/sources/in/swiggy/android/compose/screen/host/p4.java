package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35359a;
    public final /* synthetic */ androidx.compose.ui.q b;

    public /* synthetic */ p4(androidx.compose.ui.q qVar, int i2, int i3) {
        this.f35359a = i3;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35359a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                s0.d(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                kc.d(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                uf.d(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
