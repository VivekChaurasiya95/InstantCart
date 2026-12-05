package in.swiggy.android.widget.tooltip.compose;

import androidx.compose.runtime.i0;
import in.swiggy.android.instamart.discovery.landing.compose.screen.d0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78864a;
    public final /* synthetic */ in.swiggy.android.widget.tooltip.compose.kit.e b;

    public /* synthetic */ c(in.swiggy.android.widget.tooltip.compose.kit.e eVar, int i2) {
        this.f78864a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f78864a;
        in.swiggy.android.widget.tooltip.compose.kit.e eVar = this.b;
        androidx.compose.runtime.internal.f fVar = d0.f53652a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    fVar.invoke(eVar.b, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    fVar.invoke(eVar.b, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
