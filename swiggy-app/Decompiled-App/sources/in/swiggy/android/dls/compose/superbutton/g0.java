package in.swiggy.android.dls.compose.superbutton;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44502a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44503c;

    public /* synthetic */ g0(y yVar, int i2, int i3) {
        this.f44502a = i3;
        this.b = yVar;
        this.f44503c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f44502a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                coil3.network.g.o(this.b, mVar, androidx.compose.runtime.j.t(this.f44503c | 1));
                break;
            case 1:
                coil3.network.g.o(this.b, mVar, androidx.compose.runtime.j.t(this.f44503c | 1));
                break;
            case 2:
                coil3.network.g.g(this.b, mVar, androidx.compose.runtime.j.t(this.f44503c | 1));
                break;
            default:
                coil3.network.g.g(this.b, mVar, androidx.compose.runtime.j.t(this.f44503c | 1));
                break;
        }
        return Unit.f87273a;
    }
}
