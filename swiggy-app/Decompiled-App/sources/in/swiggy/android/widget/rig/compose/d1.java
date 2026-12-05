package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.rig.compose.kit.t1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77438a;
    public final /* synthetic */ t1 b;

    public /* synthetic */ d1(t1 t1Var, int i2) {
        this.f77438a = i2;
        this.b = t1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77438a;
        t1 t1Var = this.b;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, t1Var.p);
                break;
            case 1:
                b0Var.getClass();
                String str = t1Var.q;
                if (str != null) {
                    androidx.compose.ui.semantics.y.h(b0Var, str);
                }
                break;
            case 2:
                b0Var.getClass();
                String str2 = t1Var.r;
                if (str2 != null) {
                    androidx.compose.ui.semantics.y.h(b0Var, str2);
                }
                break;
            default:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, t1Var.f77809a);
                break;
        }
        return Unit.f87273a;
    }
}
