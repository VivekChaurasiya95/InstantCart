package in.swiggy.android.dls.compose.imagecard;

import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.unit.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44310a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f44311c;

    public /* synthetic */ e(float f2, float f3, int i2) {
        this.f44310a = i2;
        this.b = f2;
        this.f44311c = f3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f44310a;
        float f2 = this.f44311c;
        float f3 = this.b;
        switch (i2) {
            case 0:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.F(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w0Var.o(f3);
                w0Var.t(f2);
                return Unit.f87273a;
            default:
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj;
                dVar.getClass();
                return new k(((long) kotlin.math.c.b(dVar.v0(f3) * f2)) << 32);
        }
    }
}
