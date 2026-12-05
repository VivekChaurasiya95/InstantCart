package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.rig.compose.kit.t1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77441a;
    public final /* synthetic */ t1 b;

    public /* synthetic */ e1(t1 t1Var, int i2, int i3) {
        this.f77441a = i3;
        this.b = t1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77441a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                i1.g(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                i1.d(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
