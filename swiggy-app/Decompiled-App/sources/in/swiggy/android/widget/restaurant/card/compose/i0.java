package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76959a;
    public final /* synthetic */ u0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f76960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f76961d;

    public /* synthetic */ i0(u0 u0Var, v0 v0Var, float f2, int i2, int i3) {
        this.f76959a = i3;
        this.b = u0Var;
        this.f76960c = v0Var;
        this.f76961d = f2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76959a;
        float f2 = this.f76961d;
        v0 v0Var = this.f76960c;
        u0 u0Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                u0Var.q(v0Var, f2, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                u0Var.n(v0Var, f2, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                u0Var.n(v0Var, f2, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
