package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77443a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    public /* synthetic */ f0(int i2, androidx.compose.runtime.h1 h1Var) {
        this.f77443a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77443a;
        androidx.compose.runtime.h1 h1Var = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                h1Var.setValue(bool);
                break;
            case 1:
                h1Var.setValue(Integer.valueOf((int) (((androidx.compose.ui.unit.m) obj).f8737a >> 32)));
                break;
            default:
                Integer num = (Integer) obj;
                num.intValue();
                h1Var.setValue(num);
                break;
        }
        return Unit.f87273a;
    }
}
