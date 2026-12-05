package in.swiggy.android.compose.mrocart;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33774a;
    public final /* synthetic */ x b;

    public /* synthetic */ b(x xVar, int i2, int i3) {
        this.f33774a = i3;
        this.b = xVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33774a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        x xVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                c.a(xVar, nVar, mVar, androidx.compose.runtime.j.t(9));
                break;
            case 1:
                c.a(xVar, nVar, mVar, androidx.compose.runtime.j.t(9));
                break;
            default:
                h.a(xVar, mVar, androidx.compose.runtime.j.t(9));
                break;
        }
        return Unit.f87273a;
    }
}
