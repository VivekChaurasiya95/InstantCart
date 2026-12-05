package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77870a;
    public final /* synthetic */ String b;

    public /* synthetic */ l0(String str, int i2) {
        this.f77870a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77870a;
        String str = this.b;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, str);
                break;
            default:
                b0Var.getClass();
                if (str != null) {
                    androidx.compose.ui.semantics.y.h(b0Var, str);
                }
                break;
        }
        return Unit.f87273a;
    }
}
