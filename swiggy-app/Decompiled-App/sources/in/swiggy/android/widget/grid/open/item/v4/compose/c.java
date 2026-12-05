package in.swiggy.android.widget.grid.open.item.v4.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72448a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.x b;

    public /* synthetic */ c(in.swiggy.android.widget.compose.kit.x xVar, int i2) {
        this.f72448a = i2;
        this.b = xVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f72448a;
        in.swiggy.android.widget.compose.kit.x xVar = this.b;
        androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
        switch (i2) {
            case 0:
                c0Var.getClass();
                androidx.compose.ui.geometry.c cVarK = in.swiggy.android.widget.compose.kit.e.k(c0Var);
                if (!Intrinsics.e(xVar.f69987d, cVarK)) {
                    xVar.f69987d = cVarK;
                    xVar.a();
                }
                break;
            default:
                c0Var.getClass();
                androidx.compose.ui.geometry.c cVarK2 = in.swiggy.android.widget.compose.kit.e.k(c0Var);
                if (!Intrinsics.e(xVar.f69987d, cVarK2)) {
                    xVar.f69987d = cVarK2;
                    xVar.a();
                }
                break;
        }
        return Unit.f87273a;
    }
}
