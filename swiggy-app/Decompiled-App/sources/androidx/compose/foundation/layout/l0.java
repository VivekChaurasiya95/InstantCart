package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3599a;
    public final /* synthetic */ androidx.compose.ui.layout.t1 b;

    public /* synthetic */ l0(androidx.compose.ui.layout.t1 t1Var, int i2) {
        this.f3599a = i2;
        this.b = t1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f3599a;
        androidx.compose.ui.layout.t1 t1Var = this.b;
        androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
        switch (i2) {
            case 0:
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, 0);
                break;
            case 1:
                if (s1Var.d() == LayoutDirection.Ltr || s1Var.e() == 0) {
                    androidx.compose.ui.layout.s1.a(s1Var, t1Var);
                    t1Var.z0(androidx.compose.ui.unit.k.d(0L, t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null);
                } else {
                    long jE = ((long) (s1Var.e() - t1Var.f7711a)) << 32;
                    androidx.compose.ui.layout.s1.a(s1Var, t1Var);
                    t1Var.z0(androidx.compose.ui.unit.k.d(jE, t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null);
                }
                break;
            case 2:
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, 0);
                break;
            case 3:
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, 0);
                break;
            case 4:
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, 0);
                break;
            default:
                s1Var.f(t1Var, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
        }
        return Unit.f87273a;
    }
}
