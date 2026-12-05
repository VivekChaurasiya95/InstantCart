package in.swiggy.android.widget.grid.dish.first.compose.factory;

import in.swiggy.android.widget.grid.dish.first.compose.kit.n0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71924a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f71924a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f71924a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj;
                d0Var.getClass();
                ((in.swiggy.android.widget.dynamic.widget.compose.factory.i) obj2).e(d0Var);
                break;
            case 1:
                w wVar = (w) obj2;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                q0 q0Var = wVar.q;
                if (((Boolean) q0Var.getValue()).booleanValue() != zBooleanValue) {
                    q0Var.getClass();
                    q0Var.l(null, bool);
                    q0 q0Var2 = wVar.r;
                    in.swiggy.android.widget.grid.dish.first.compose.kit.q qVarG = wVar.g();
                    q0Var2.getClass();
                    q0Var2.l(null, qVarG);
                }
                break;
            default:
                j0 j0Var = (j0) obj2;
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                q0 q0Var3 = j0Var.w;
                if (((Boolean) q0Var3.getValue()).booleanValue() != zBooleanValue2) {
                    q0Var3.getClass();
                    q0Var3.l(null, bool2);
                    q0 q0Var4 = j0Var.x;
                    n0 n0VarG = j0Var.g();
                    q0Var4.getClass();
                    q0Var4.l(null, n0VarG);
                }
                break;
        }
        return Unit.f87273a;
    }
}
