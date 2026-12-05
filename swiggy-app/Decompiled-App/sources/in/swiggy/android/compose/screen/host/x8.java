package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x8 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35878a = 1;
    public final /* synthetic */ g9 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f35879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f35880d;

    public /* synthetic */ x8(g9 g9Var, Function0 function0, androidx.compose.ui.q qVar) {
        this.b = g9Var;
        this.f35879c = function0;
        this.f35880d = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35878a;
        androidx.compose.ui.q qVar = this.f35880d;
        Function0 function0 = this.f35879c;
        g9 g9Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                e9.d(g9Var, function0, qVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                int iIntValue = num.intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e9.d(g9Var, function0, qVar, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ x8(g9 g9Var, Function0 function0, androidx.compose.ui.q qVar, int i2) {
        this.b = g9Var;
        this.f35879c = function0;
        this.f35880d = qVar;
    }
}
