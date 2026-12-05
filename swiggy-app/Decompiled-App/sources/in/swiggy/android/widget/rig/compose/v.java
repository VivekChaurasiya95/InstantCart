package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77914a;
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.q b;

    public /* synthetic */ v(in.swiggy.android.widget.rig.compose.kit.q qVar, int i2) {
        this.f77914a = i2;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77914a;
        in.swiggy.android.widget.rig.compose.kit.q qVar = this.b;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                kotlin.reflect.k[] kVarArr = androidx.compose.ui.semantics.y.f8268a;
                androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.f8261h;
                Unit unit = Unit.f87273a;
                b0Var.a(a0Var, unit);
                androidx.compose.ui.semantics.y.h(b0Var, qVar.b);
                return unit;
            case 1:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, qVar.u);
                return Unit.f87273a;
            default:
                b0Var.getClass();
                String str = qVar.v;
                if (str != null) {
                    androidx.compose.ui.semantics.y.h(b0Var, str);
                }
                return Unit.f87273a;
        }
    }
}
