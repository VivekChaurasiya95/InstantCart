package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.f1;
import androidx.compose.ui.layout.v1;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements v1 {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f1 f3754c;

    public /* synthetic */ c0(f1 f1Var, int i2) {
        this.b = i2;
        this.f3754c = f1Var;
    }

    @Override // androidx.compose.ui.layout.v1
    public final void g(androidx.compose.ui.node.f0 f0Var) {
        int i2 = this.b;
        f1 f1Var = this.f3754c;
        switch (i2) {
            case 0:
                ((d0) f1Var).f3766l = f0Var;
                break;
            case 1:
                ((androidx.compose.foundation.lazy.grid.y) f1Var).f3888j = f0Var;
                break;
            default:
                ((androidx.compose.foundation.lazy.staggeredgrid.w) f1Var).f4250h = f0Var;
                break;
        }
    }
}
