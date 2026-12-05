package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class v0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77915a;
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.i1 b;

    public /* synthetic */ v0(in.swiggy.android.widget.rig.compose.kit.i1 i1Var, int i2) {
        this.f77915a = i2;
        this.b = i1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77915a;
        in.swiggy.android.widget.rig.compose.kit.i1 i1Var = this.b;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, i1Var.t);
                return Unit.f87273a;
            case 1:
                b0Var.getClass();
                String str = i1Var.u;
                if (str != null) {
                    androidx.compose.ui.semantics.y.h(b0Var, str);
                }
                return Unit.f87273a;
            case 2:
                b0Var.getClass();
                String str2 = i1Var.v;
                if (str2 != null) {
                    androidx.compose.ui.semantics.y.h(b0Var, str2);
                }
                return Unit.f87273a;
            default:
                b0Var.getClass();
                kotlin.reflect.k[] kVarArr = androidx.compose.ui.semantics.y.f8268a;
                androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.f8261h;
                Unit unit = Unit.f87273a;
                b0Var.a(a0Var, unit);
                androidx.compose.ui.semantics.y.h(b0Var, i1Var.f77718a);
                return unit;
        }
    }
}
