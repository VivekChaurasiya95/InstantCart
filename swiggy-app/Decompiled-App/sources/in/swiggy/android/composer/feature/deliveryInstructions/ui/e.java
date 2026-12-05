package in.swiggy.android.composer.feature.deliveryInstructions.ui;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import in.swiggy.android.composer.common.g;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.i;
import in.swiggy.android.dls.compose.superbutton.k;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.r;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37883a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f37884c;

    public /* synthetic */ e(boolean z, Function0 function0, int i2) {
        this.f37883a = i2;
        this.b = z;
        this.f37884c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37883a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    g.c(this.b, this.f37884c, 0L, 0L, wVar.I(), 0L, null, null, i0Var, 0, 236);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.instamart_widgets.di.b.i(new y(new o(null), k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, this.b ? in.swiggy.android.dls.compose.superbutton.e.f44492a : in.swiggy.android.dls.compose.superbutton.d.f44487a, in.swiggy.android.dls.compose.superbutton.w.f44519a, r.b, ButtonElevationConfig.OFF, "Submit Rating", (String) null, (i) null, this.f37884c, 1792), null, null, null, null, null, i0Var2, 0, 62);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
