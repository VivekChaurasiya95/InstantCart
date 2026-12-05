package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h5 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34999a;
    public final /* synthetic */ androidx.compose.runtime.y2 b;

    public /* synthetic */ h5(androidx.compose.runtime.y2 y2Var, int i2) {
        this.f34999a = i2;
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f34999a;
        float fL0 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        androidx.compose.runtime.y2 y2Var = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                if (((j5) y2Var.getValue()).f35103d && !((j5) y2Var.getValue()).f35101a) {
                    fL0 = w0Var.s.l0() * 16.0f;
                }
                w0Var.x(fL0);
                return Unit.f87273a;
            case 1:
                androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                w0Var2.getClass();
                int iC = (int) ((1.0f - kotlin.ranges.r.c(((Number) y2Var.getValue()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f)) * 100.0f);
                if (iC >= 0 && iC < 21) {
                    fL0 = (20 - iC) / 20.0f;
                }
                w0Var2.b(fL0);
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.graphics.w0 w0Var3 = (androidx.compose.ui.graphics.w0) obj;
                w0Var3.getClass();
                w0Var3.D(com.facebook.appevents.cloudbridge.c.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f));
                w0Var3.o(kotlin.ranges.r.c(((Number) y2Var.getValue()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj;
                dVar.getClass();
                return new androidx.compose.ui.unit.k(((long) (-dVar.S(((androidx.compose.ui.unit.g) y2Var.getValue()).f8729a))) & 4294967295L);
            default:
                androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) obj;
                dVar2.getClass();
                return new androidx.compose.ui.unit.k(((long) (-dVar2.S(((androidx.compose.ui.unit.g) y2Var.getValue()).f8729a))) & 4294967295L);
        }
    }
}
