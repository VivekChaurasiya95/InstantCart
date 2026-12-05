package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.runtime.i0;
import in.swiggy.android.widget.rig.compose.c0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70558a;
    public final /* synthetic */ int b;

    public /* synthetic */ e(int i2) {
        this.f70558a = 0;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f70558a;
        int i3 = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q.c(i3, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                num.getClass();
                q.c(i3, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                num.getClass();
                c0.a(i3, mVar, androidx.compose.runtime.j.t(7));
                break;
            default:
                num.getClass();
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.e.f(i3, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(int i2, int i3, int i4) {
        this.f70558a = i4;
        this.b = i2;
    }
}
