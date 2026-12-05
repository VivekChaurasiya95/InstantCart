package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76980a;
    public final /* synthetic */ t1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x1 f76981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76982d;

    public /* synthetic */ k1(t1 t1Var, x1 x1Var, int i2, int i3) {
        this.f76980a = i3;
        this.b = t1Var;
        this.f76981c = x1Var;
        this.f76982d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76980a;
        int i3 = this.f76982d;
        x1 x1Var = this.f76981c;
        t1 t1Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                t1Var.e(x1Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                t1Var.e(x1Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 2:
                t1Var.b(x1Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 3:
                t1Var.b(x1Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                t1Var.n(x1Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                t1Var.g(x1Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
