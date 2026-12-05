package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class r implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77891a;
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f77892c;

    public /* synthetic */ r(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.ui.q qVar2, int i2, int i3) {
        this.f77891a = i3;
        this.b = qVar;
        this.f77892c = qVar2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77891a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                c0.c(this.b, this.f77892c, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                c0.q(this.b, this.f77892c, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                c0.p(this.b, this.f77892c, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                c0.m(this.b, this.f77892c, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                c0.r(this.b, this.f77892c, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                c0.j(this.b, this.f77892c, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
