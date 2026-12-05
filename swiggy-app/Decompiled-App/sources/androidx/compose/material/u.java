package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5993a;

    public /* synthetic */ u(int i2) {
        this.f5993a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f5993a) {
            case 0:
                androidx.compose.ui.semantics.y.l((androidx.compose.ui.semantics.b0) obj, 0);
                return Unit.f87273a;
            case 1:
                androidx.compose.animation.core.w1 w1Var = b1.f5454a;
                return Boolean.TRUE;
            case 2:
                return Boolean.TRUE;
            case 3:
                androidx.compose.animation.core.l0 l0Var = (androidx.compose.animation.core.l0) obj;
                l0Var.f2591a = 1332;
                l0Var.a(0, Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).b = t2.f5984a;
                l0Var.a(666, Float.valueOf(290.0f));
                return Unit.f87273a;
            case 4:
                androidx.compose.animation.core.l0 l0Var2 = (androidx.compose.animation.core.l0) obj;
                l0Var2.f2591a = 1332;
                l0Var2.a(666, Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).b = t2.f5984a;
                l0Var2.a(l0Var2.f2591a, Float.valueOf(290.0f));
                return Unit.f87273a;
            default:
                return Unit.f87273a;
        }
    }
}
