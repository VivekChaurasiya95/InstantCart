package in.swiggy.address.v5;

import in.swiggy.address.v5.ui.f;
import in.swiggy.android.dls.compose.tooltip.DismissType;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28940a;
    public final /* synthetic */ e b;

    public /* synthetic */ a(e eVar, int i2) {
        this.f28940a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f28940a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                ((DismissType) obj).getClass();
                eVar.x.k(null);
                break;
            case 1:
                ((DismissType) obj).getClass();
                String strD = eVar.N3().d(p0.c());
                in.swiggy.android.analytics.interfaces.a aVar = eVar.f28983c;
                aVar.d(aVar.v(9999, "pin-selection-screen", "click-ftue-tooltip", strD, eVar.P3()));
                eVar.x.k(null);
                break;
            case 2:
                ((DismissType) obj).getClass();
                eVar.x.k(null);
                break;
            default:
                f fVar = (f) obj;
                fVar.getClass();
                q0 q0Var = eVar.f28989i;
                q0Var.getClass();
                q0Var.l(null, fVar);
                break;
        }
        return Unit.f87273a;
    }
}
