package in.swiggy.android.header_widget.ui;

import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.w0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51901a;
    public final /* synthetic */ y2 b;

    public /* synthetic */ m(y2 y2Var, int i2) {
        this.f51901a = i2;
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f51901a;
        y2 y2Var = this.b;
        w0 w0Var = (w0) obj;
        w0Var.getClass();
        switch (i2) {
            case 0:
                float fJ = 1.0f - (q.j(y2Var) * 0.3f);
                w0Var.o(fJ);
                w0Var.t(fJ);
                w0Var.b(kotlin.ranges.r.c(1.0f - ((Number) y2Var.getValue()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
                break;
            case 1:
                float fJ2 = 1.0f - ((1.0f - q.j(y2Var)) * 0.3f);
                w0Var.o(fJ2);
                w0Var.t(fJ2);
                w0Var.b(kotlin.ranges.r.c(((Number) y2Var.getValue()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
                break;
            case 2:
                float fJ3 = (q.j(y2Var) * 14.0f) + 1.0f;
                w0Var.o(fJ3);
                w0Var.t(fJ3);
                w0Var.b(kotlin.ranges.r.c(1.0f - (((Number) y2Var.getValue()).floatValue() * 0.9f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
                break;
            case 3:
                w0Var.b(((Number) y2Var.getValue()).floatValue());
                break;
            case 4:
                w0Var.b(kotlin.ranges.r.c(1.0f - ((Number) y2Var.getValue()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
                break;
            default:
                w0Var.o(((Number) y2Var.getValue()).floatValue());
                w0Var.t(((Number) y2Var.getValue()).floatValue());
                w0Var.b(((Number) y2Var.getValue()).floatValue());
                break;
        }
        return Unit.f87273a;
    }
}
