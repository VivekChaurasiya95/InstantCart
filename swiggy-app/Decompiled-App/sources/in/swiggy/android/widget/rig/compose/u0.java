package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class u0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77913a;
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.i1 b;

    public /* synthetic */ u0(in.swiggy.android.widget.rig.compose.kit.i1 i1Var, int i2, int i3) {
        this.f77913a = i3;
        this.b = i1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77913a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                y0.l(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                y0.l(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                y0.m(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                y0.e(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                y0.n(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
