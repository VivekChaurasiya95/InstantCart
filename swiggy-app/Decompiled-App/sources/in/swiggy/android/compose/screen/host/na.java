package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class na implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35307a;
    public final /* synthetic */ androidx.compose.runtime.q2 b;

    public /* synthetic */ na(androidx.compose.runtime.q2 q2Var, int i2) {
        this.f35307a = i2;
        this.b = q2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f35307a) {
            case 0:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new androidx.compose.ui.unit.k(((long) kotlin.math.c.b(this.b.i())) & 4294967295L);
            case 1:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new androidx.compose.ui.unit.k(((long) kotlin.math.c.b(this.b.i())) & 4294967295L);
            default:
                this.b.j(((Number) ((androidx.compose.animation.core.b) obj).d()).floatValue());
                return Unit.f87273a;
        }
    }
}
