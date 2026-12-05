package in.swiggy.android.widget.cart.crouton.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69204a;
    public final /* synthetic */ in.swiggy.android.widget.cart.crouton.compose.kit.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f69205c;

    public /* synthetic */ l(in.swiggy.android.widget.cart.crouton.compose.kit.f fVar, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f69204a = i3;
        this.b = fVar;
        this.f69205c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f69204a;
        androidx.compose.ui.q qVar = this.f69205c;
        in.swiggy.android.widget.cart.crouton.compose.kit.f fVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                androidx.transition.h.f(fVar, qVar, mVar, androidx.compose.runtime.j.t(49));
                break;
            case 1:
                androidx.transition.h.t(fVar, qVar, mVar, androidx.compose.runtime.j.t(49));
                break;
            default:
                g.c(fVar, qVar, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
