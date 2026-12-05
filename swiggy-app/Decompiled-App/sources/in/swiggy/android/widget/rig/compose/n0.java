package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77876a;
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.s0 b;

    public /* synthetic */ n0(in.swiggy.android.widget.rig.compose.kit.s0 s0Var) {
        this.f77876a = 0;
        this.b = s0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77876a;
        in.swiggy.android.widget.rig.compose.kit.s0 s0Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    t0.f(s0Var.b, TextStyleV2.BODY2_NEUTRAL_MEDIUM, i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                num.getClass();
                t0.l(s0Var, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                num.getClass();
                t0.k(s0Var, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ n0(in.swiggy.android.widget.rig.compose.kit.s0 s0Var, int i2, int i3) {
        this.f77876a = i3;
        this.b = s0Var;
    }
}
