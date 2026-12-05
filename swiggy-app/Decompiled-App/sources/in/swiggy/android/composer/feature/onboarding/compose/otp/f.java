package in.swiggy.android.composer.feature.onboarding.compose.otp;

import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.w1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38097a = 1;
    public final /* synthetic */ y2 b;

    public /* synthetic */ f(y2 y2Var) {
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38097a;
        y2 y2Var = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                h.b(y2Var, mVar, j.t(1));
                break;
            default:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    j.a(w1.f5319a.a(null), androidx.compose.runtime.internal.g.d(-419865469, new in.swiggy.android.floatingcta.ui.e(g0.a(0, 0, i0Var, 3), y2Var), i0Var), i0Var, 56);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
