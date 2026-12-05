package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76965a = 0;
    public final /* synthetic */ u0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f76966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76967d;

    public /* synthetic */ j0(u0 u0Var, int i2, androidx.compose.ui.q qVar, int i3) {
        this.b = u0Var;
        this.f76967d = i2;
        this.f76966c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76965a;
        int i3 = this.f76967d;
        androidx.compose.ui.q qVar = this.f76966c;
        u0 u0Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                u0Var.r(i3, androidx.compose.runtime.j.t(1), mVar, qVar);
                break;
            default:
                u0Var.j(qVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j0(u0 u0Var, androidx.compose.ui.q qVar, int i2) {
        this.b = u0Var;
        this.f76966c = qVar;
        this.f76967d = i2;
    }
}
