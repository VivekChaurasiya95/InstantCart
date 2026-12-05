package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t6 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35606a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    public /* synthetic */ t6(int i2, androidx.compose.runtime.h1 h1Var) {
        this.f35606a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35606a;
        androidx.compose.runtime.h1 h1Var = this.b;
        switch (i2) {
            case 0:
                ((androidx.compose.runtime.d0) obj).getClass();
                h1Var.setValue(Boolean.TRUE);
                return new i6(h1Var, 2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                h1Var.setValue(bool);
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                w0Var.b(((Boolean) h1Var.getValue()).booleanValue() ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            case 3:
                xf xfVar = (xf) obj;
                xfVar.getClass();
                h1Var.setValue(xfVar);
                return Unit.f87273a;
            case 4:
                h1Var.setValue(Integer.valueOf((int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L)));
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                c0Var.getClass();
                h1Var.setValue(Float.valueOf(Float.intBitsToFloat((int) (c0Var.e0(0L) & 4294967295L))));
                return Unit.f87273a;
            case 6:
                androidx.compose.ui.layout.c0 c0Var2 = (androidx.compose.ui.layout.c0) obj;
                c0Var2.getClass();
                h1Var.setValue(Float.valueOf(Float.intBitsToFloat((int) (c0Var2.e0(0L) & 4294967295L))));
                return Unit.f87273a;
            case 7:
                androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                c0Var3.getClass();
                h1Var.setValue(Float.valueOf(Float.intBitsToFloat((int) (c0Var3.e0(0L) & 4294967295L)) + ((int) (c0Var3.g() & 4294967295L))));
                return Unit.f87273a;
            case 8:
                in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
                bVar.getClass();
                ((Function1) h1Var.getValue()).invoke(bVar);
                return Unit.f87273a;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                Function1 function1 = (Function1) h1Var.getValue();
                h1Var.setValue(null);
                if (function1 != null) {
                    function1.invoke(bool2);
                }
                return Unit.f87273a;
        }
    }
}
