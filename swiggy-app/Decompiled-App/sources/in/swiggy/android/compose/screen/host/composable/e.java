package in.swiggy.android.compose.screen.host.composable;

import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.unit.g;
import androidx.compose.ui.unit.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34767a = 0;
    public final /* synthetic */ androidx.compose.ui.unit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f34768c;

    public /* synthetic */ e(y2 y2Var, androidx.compose.ui.unit.d dVar) {
        this.f34768c = y2Var;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f34767a;
        y2 y2Var = this.f34768c;
        androidx.compose.ui.unit.d dVar = this.b;
        switch (i2) {
            case 0:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.G(dVar.l0() * (-((g) y2Var.getValue()).f8729a));
                return Unit.f87273a;
            default:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new k(((long) ((int) dVar.v0(((g) y2Var.getValue()).f8729a))) << 32);
        }
    }

    public /* synthetic */ e(androidx.compose.ui.unit.d dVar, y2 y2Var) {
        this.b = dVar;
        this.f34768c = y2Var;
    }
}
