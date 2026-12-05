package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class zd implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36007a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f36010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f36011f;

    public /* synthetic */ zd(pb pbVar, fe feVar, nd ndVar, Function1 function1, ig igVar) {
        this.f36007a = 0;
        this.b = pbVar;
        this.f36008c = feVar;
        this.f36009d = ndVar;
        this.f36010e = function1;
        this.f36011f = igVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f36007a;
        Object obj3 = this.f36011f;
        kotlin.f fVar = this.f36010e;
        Object obj4 = this.f36009d;
        Object obj5 = this.f36008c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                pb pbVar = (pb) obj6;
                fe feVar = (fe) obj5;
                nd ndVar = (nd) obj4;
                Function1 function1 = (Function1) fVar;
                ig igVar = (ig) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.widget.compose.factory.a aVar = feVar.b;
                    boolean z = feVar.f34928a.X;
                    MapBuilder mapBuilder = ndVar.f35312a;
                    MapBuilder mapBuilder2 = ndVar.b;
                    boolean zI = i0Var.i(igVar);
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new MenuNavEntry$Content$14$1$1(2, igVar, ig.class, "onObstructionBoundsChanged", "onObstructionBoundsChanged(Lin/swiggy/android/compose/screen/host/MenuTooltipObstruction;Lin/swiggy/android/widget/compose/kit/ComposeAnchorBounds;)V", 0);
                        i0Var.t0(objU);
                    }
                    Function2 function2 = (Function2) ((kotlin.reflect.f) objU);
                    boolean zI2 = i0Var.i(igVar);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        MenuNavEntry$Content$14$2$1 menuNavEntry$Content$14$2$1 = new MenuNavEntry$Content$14$2$1(1, igVar, ig.class, "onCartFtueAnchorChanged", "onCartFtueAnchorChanged(Lin/swiggy/android/widget/compose/kit/ComposeAnchorBounds;)V", 0);
                        i0Var.t0(menuNavEntry$Content$14$2$1);
                        objU2 = menuNavEntry$Content$14$2$1;
                    }
                    Function1 function3 = (Function1) ((kotlin.reflect.f) objU2);
                    boolean zI3 = i0Var.i(igVar);
                    Object objU3 = i0Var.U();
                    if (zI3 || objU3 == w0Var) {
                        MenuNavEntry$Content$14$3$1 menuNavEntry$Content$14$3$1 = new MenuNavEntry$Content$14$3$1(1, igVar, ig.class, "onMultiCartFooterVisibilityChanged", "onMultiCartFooterVisibilityChanged(Z)V", 0);
                        i0Var.t0(menuNavEntry$Content$14$3$1);
                        objU3 = menuNavEntry$Content$14$3$1;
                    }
                    Function1 function4 = (Function1) ((kotlin.reflect.f) objU3);
                    boolean zI4 = i0Var.i(igVar);
                    Object objU4 = i0Var.U();
                    if (zI4 || objU4 == w0Var) {
                        MenuNavEntry$Content$14$4$1 menuNavEntry$Content$14$4$1 = new MenuNavEntry$Content$14$4$1(0, igVar, ig.class, "onUserInteraction", "onUserInteraction()V", 0);
                        i0Var.t0(menuNavEntry$Content$14$4$1);
                        objU4 = menuNavEntry$Content$14$4$1;
                    }
                    Function0 function0 = (Function0) ((kotlin.reflect.f) objU4);
                    boolean zI5 = i0Var.i(igVar);
                    Object objU5 = i0Var.U();
                    if (zI5 || objU5 == w0Var) {
                        MenuNavEntry$Content$14$5$1 menuNavEntry$Content$14$5$1 = new MenuNavEntry$Content$14$5$1(1, igVar, ig.class, "onGridScrollStateChanged", "onGridScrollStateChanged(Z)V", 0);
                        i0Var.t0(menuNavEntry$Content$14$5$1);
                        objU5 = menuNavEntry$Content$14$5$1;
                    }
                    mb.a(pbVar, aVar, null, z, mapBuilder, mapBuilder2, function1, function2, function3, function4, function0, (Function1) ((kotlin.reflect.f) objU5), i0Var, 64);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                w5.a((h0) obj6, (Function0) obj5, (Function0) obj4, (Function0) fVar, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                kc.f((fa) obj6, (ub) obj5, (Function0) obj4, (Function0) fVar, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(24577));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ zd(Object obj, Object obj2, Function0 function0, Function0 function1, Object obj3, int i2, int i3) {
        this.f36007a = i3;
        this.b = obj;
        this.f36008c = obj2;
        this.f36009d = function0;
        this.f36010e = function1;
        this.f36011f = obj3;
    }
}
