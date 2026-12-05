package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j2 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35097a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    public /* synthetic */ j2(int i2, androidx.compose.runtime.h1 h1Var) {
        this.f35097a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f35097a;
        androidx.compose.runtime.h1 h1Var = this.b;
        switch (i2) {
            case 0:
                h1Var.setValue(Boolean.TRUE);
                return Unit.f87273a;
            case 1:
                return Integer.valueOf(((Number) h1Var.getValue()).intValue());
            case 2:
                return (kotlinx.collections.immutable.b) h1Var.getValue();
            default:
                return (kotlinx.collections.immutable.b) h1Var.getValue();
        }
    }
}
