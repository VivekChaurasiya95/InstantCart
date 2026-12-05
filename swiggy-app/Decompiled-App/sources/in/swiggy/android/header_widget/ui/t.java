package in.swiggy.android.header_widget.ui;

import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51921a;
    public final /* synthetic */ y2 b;

    public /* synthetic */ t(y2 y2Var, int i2) {
        this.f51921a = i2;
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f51921a;
        y2 y2Var = this.b;
        b1 b1Var = (b1) obj;
        y0 y0Var = (y0) obj2;
        androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj3;
        switch (i2) {
            case 0:
                b1Var.getClass();
                y0Var.getClass();
                int iS = b1Var.S(((androidx.compose.ui.unit.g) y2Var.getValue()).f8729a);
                t1 t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(bVar.f8722a, iS, iS, 0, 0, 12));
                return b1Var.c0(iS, t1VarR.b, p0.c(), new u(t1VarR, 0));
            case 1:
                b1Var.getClass();
                y0Var.getClass();
                int iS2 = b1Var.S(in.swiggy.android.widget.list.expandable.cta.di.a.H(20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Number) y2Var.getValue()).floatValue()));
                if (iS2 < 0) {
                    iS2 = 0;
                }
                if (!((iS2 >= 0) & (iS2 >= 0))) {
                    androidx.compose.ui.unit.j.a("width and height must be >= 0");
                }
                return b1Var.c0(iS2, iS2, p0.c(), new u(y0Var.R(androidx.compose.ui.unit.c.h(iS2, iS2, iS2, iS2)), 3));
            default:
                b1Var.getClass();
                y0Var.getClass();
                int iS3 = b1Var.S(in.swiggy.android.widget.list.expandable.cta.di.a.H(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Number) y2Var.getValue()).floatValue()));
                if (iS3 < 0) {
                    iS3 = 0;
                }
                if (iS3 < 0) {
                    androidx.compose.ui.unit.j.a("width and height must be >= 0");
                }
                return b1Var.c0(iS3, 0, p0.c(), new u(y0Var.R(androidx.compose.ui.unit.c.h(iS3, iS3, 0, 0)), 1));
        }
    }
}
