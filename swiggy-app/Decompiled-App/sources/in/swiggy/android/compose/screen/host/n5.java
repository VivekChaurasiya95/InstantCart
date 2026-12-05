package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n5 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35302a;
    public final /* synthetic */ in.swiggy.android.contextualtriggerkit.models.a b;

    public /* synthetic */ n5(in.swiggy.android.contextualtriggerkit.models.a aVar, int i2) {
        this.f35302a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35302a;
        in.swiggy.android.contextualtriggerkit.models.a aVar = this.b;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, aVar.q);
                break;
            case 1:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, aVar.q);
                break;
            default:
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, aVar.q);
                break;
        }
        return Unit.f87273a;
    }
}
