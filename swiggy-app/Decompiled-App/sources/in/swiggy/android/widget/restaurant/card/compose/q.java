package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class q implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77070a;
    public final /* synthetic */ in.swiggy.dls.componentkit.overlay.v2.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.overlay.v2.e f77071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f77072d;

    public /* synthetic */ q(in.swiggy.dls.componentkit.overlay.v2.d dVar, in.swiggy.dls.componentkit.overlay.v2.e eVar, androidx.compose.ui.q qVar) {
        this.f77070a = 1;
        this.b = dVar;
        this.f77071c = eVar;
        this.f77072d = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77070a;
        androidx.compose.ui.q qVar = this.f77072d;
        in.swiggy.dls.componentkit.overlay.v2.e eVar = this.f77071c;
        in.swiggy.dls.componentkit.overlay.v2.d dVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                y0.d(dVar, eVar, qVar, mVar, androidx.compose.runtime.j.t(9));
                break;
            case 1:
                int iIntValue = num.intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.camera.core.c.b(dVar, eVar, qVar, i0Var, 8);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                androidx.camera.core.c.b(dVar, eVar, qVar, mVar, androidx.compose.runtime.j.t(9));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ q(in.swiggy.dls.componentkit.overlay.v2.d dVar, in.swiggy.dls.componentkit.overlay.v2.e eVar, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f77070a = i3;
        this.b = dVar;
        this.f77071c = eVar;
        this.f77072d = qVar;
    }
}
