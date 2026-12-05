package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class u implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77912a;
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.q b;

    public /* synthetic */ u(in.swiggy.android.widget.rig.compose.kit.q qVar, int i2, int i3) {
        this.f77912a = i3;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77912a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                c0.i(this.b, mVar, androidx.compose.runtime.j.t(49));
                break;
            case 1:
                c0.d(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                c0.o(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                c0.k(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
