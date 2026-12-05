package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6060a;
    public final /* synthetic */ androidx.compose.ui.unit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6062d;

    public /* synthetic */ x0(androidx.compose.ui.unit.d dVar, Object obj, Object obj2, int i2) {
        this.f6060a = i2;
        this.b = dVar;
        this.f6061c = obj;
        this.f6062d = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f6060a;
        Object obj2 = this.f6062d;
        Object obj3 = this.f6061c;
        androidx.compose.ui.unit.d dVar = this.b;
        switch (i2) {
            case 0:
                y0 y0Var = (y0) obj3;
                androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) obj2;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                boolean zM = ((androidx.compose.ui.layout.b1) dVar).M();
                q qVar = y0Var.o;
                float fD = zM ? qVar.d().d(y0Var.o.f5862h.getValue()) : qVar.f();
                Orientation orientation = y0Var.q;
                float f2 = orientation == Orientation.Horizontal ? fD : 0.0f;
                if (orientation != Orientation.Vertical) {
                    fD = 0.0f;
                }
                s1Var.f(t1Var, kotlin.math.c.b(f2), kotlin.math.c.b(fD), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            default:
                return new g2((ModalBottomSheetValue) obj, dVar, (Function1) obj3, (androidx.compose.animation.core.i) obj2);
        }
    }
}
