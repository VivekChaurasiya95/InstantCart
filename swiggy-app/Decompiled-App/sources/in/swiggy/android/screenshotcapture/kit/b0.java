package in.swiggy.android.screenshotcapture.kit;

import android.graphics.Rect;
import androidx.compose.ui.node.g1;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends androidx.compose.ui.p implements androidx.compose.ui.node.p {
    public final Rect o = new Rect();

    @Override // androidx.compose.ui.node.p
    public final void M0(g1 g1Var) {
        androidx.compose.ui.geometry.c cVarQ = com.facebook.internal.x.q(g1Var, true);
        this.o.set((int) Math.floor(cVarQ.f6993a), (int) Math.floor(cVarQ.b), (int) Math.ceil(cVarQ.f6994c), (int) Math.ceil(cVarQ.f6995d));
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        Set set = z.f63384a;
        z.f63384a.add(this);
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        Set set = z.f63384a;
        z.f63384a.remove(this);
    }
}
