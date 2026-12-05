package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class oa implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35331a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35334e;

    public /* synthetic */ oa(pb pbVar, androidx.compose.runtime.y2 y2Var, androidx.compose.runtime.y2 y2Var2, androidx.compose.runtime.h1 h1Var) {
        this.f35331a = 0;
        this.b = pbVar;
        this.f35332c = y2Var;
        this.f35333d = y2Var2;
        this.f35334e = h1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        pb pbVar;
        int i2 = this.f35331a;
        Object obj3 = this.f35334e;
        Object obj4 = this.f35333d;
        Object obj5 = this.f35332c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                pb pbVar2 = (pb) obj6;
                androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) obj5;
                androidx.compose.runtime.y2 y2Var2 = (androidx.compose.runtime.y2) obj4;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bg bgVar = (bg) y2Var.getValue();
                    pc pcVar = (pc) y2Var2.getValue();
                    boolean z = ((xf) h1Var.getValue()).b;
                    boolean zI = i0Var.i(pbVar2);
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var) {
                        pbVar = pbVar2;
                        MenuComposeScreenKt$MenuComposeScreen$7$14$8$2$3$1$1$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$8$2$3$1$1$1$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$8$2$3$1$1$1$1(0, pbVar, pb.class, "onBackPressed", "onBackPressed()V", 0);
                        i0Var.t0(menuComposeScreenKt$MenuComposeScreen$7$14$8$2$3$1$1$1$1);
                        objU = menuComposeScreenKt$MenuComposeScreen$7$14$8$2$3$1$1$1$1;
                    } else {
                        pbVar = pbVar2;
                    }
                    Function0 function0 = (Function0) ((kotlin.reflect.f) objU);
                    boolean zI2 = i0Var.i(pbVar);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new la(pbVar, 3);
                        i0Var.t0(objU2);
                    }
                    Function0 function1 = (Function0) objU2;
                    boolean zI3 = i0Var.i(pbVar);
                    Object objU3 = i0Var.U();
                    if (zI3 || objU3 == w0Var) {
                        objU3 = new la(pbVar, 4);
                        i0Var.t0(objU3);
                    }
                    Function0 function2 = (Function0) objU3;
                    boolean zI4 = i0Var.i(pbVar);
                    Object objU4 = i0Var.U();
                    if (zI4 || objU4 == w0Var) {
                        objU4 = new la(pbVar, 5);
                        i0Var.t0(objU4);
                    }
                    Function0 function3 = (Function0) objU4;
                    boolean zI5 = i0Var.i(pbVar);
                    Object objU5 = i0Var.U();
                    if (zI5 || objU5 == w0Var) {
                        MenuComposeScreenKt$MenuComposeScreen$7$14$8$2$3$1$1$5$1 menuComposeScreenKt$MenuComposeScreen$7$14$8$2$3$1$1$5$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$8$2$3$1$1$5$1(0, pbVar, pb.class, "onToolbarGroupOrderClick", "onToolbarGroupOrderClick$compose_menu()V", 0);
                        i0Var.t0(menuComposeScreenKt$MenuComposeScreen$7$14$8$2$3$1$1$5$1);
                        objU5 = menuComposeScreenKt$MenuComposeScreen$7$14$8$2$3$1$1$5$1;
                    }
                    ag.e(bgVar, pcVar, z, function0, function1, function2, function3, (Function0) ((kotlin.reflect.f) objU5), i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                e.b((b1) obj6, (androidx.compose.ui.q) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                r5.f((s5) obj6, (Function0) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ oa(Object obj, Object obj2, Function0 function0, Object obj3, int i2, int i3) {
        this.f35331a = i3;
        this.b = obj;
        this.f35332c = obj2;
        this.f35333d = function0;
        this.f35334e = obj3;
    }
}
