package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.rig.compose.kit.l1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class t implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77909a;
    public final /* synthetic */ l1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.k0 f77910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f77911d;

    public /* synthetic */ t(l1 l1Var, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, int i2, int i3) {
        this.f77909a = i3;
        this.b = l1Var;
        this.f77910c = k0Var;
        this.f77911d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77909a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                c0.f(this.b, this.f77910c, this.f77911d, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                y0.h(this.b, this.f77910c, this.f77911d, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
