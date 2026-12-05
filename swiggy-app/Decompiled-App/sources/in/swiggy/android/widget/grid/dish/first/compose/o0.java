package in.swiggy.android.widget.grid.dish.first.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72311a;
    public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.c0 b;

    public /* synthetic */ o0(in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var, int i2, int i3) {
        this.f72311a = i3;
        this.b = c0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f72311a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                s0.g(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                s0.f(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                s0.f(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
