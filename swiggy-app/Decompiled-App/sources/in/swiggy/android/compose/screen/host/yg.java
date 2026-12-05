package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class yg implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35953a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.s1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f35954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f35955d;

    public /* synthetic */ yg(in.swiggy.android.widget.compose.kit.s1 s1Var, Function0 function0, Function1 function1, int i2) {
        this.f35953a = i2;
        this.b = s1Var;
        this.f35954c = function0;
        this.f35955d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35953a;
        Function1 function1 = this.f35955d;
        Function0 function0 = this.f35954c;
        in.swiggy.android.widget.compose.kit.s1 s1Var = this.b;
        int i3 = 1;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(799641117, new yg(s1Var, function0, function1, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zG = i0Var2.g(function1);
                    Object objU = i0Var2.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new i2(function1, 9);
                        i0Var2.t0(objU);
                    }
                    zg.b(s1Var, function0, (Function0) objU, i0Var2, 8);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
