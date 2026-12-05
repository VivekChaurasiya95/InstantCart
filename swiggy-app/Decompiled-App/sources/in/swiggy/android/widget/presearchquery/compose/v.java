package in.swiggy.android.widget.presearchquery.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class v implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76237a;
    public final /* synthetic */ d0 b;

    public /* synthetic */ v(d0 d0Var, int i2, int i3) {
        this.f76237a = i3;
        this.b = d0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76237a;
        d0 d0Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                b0.e(d0Var, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                b0.g(d0Var, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
