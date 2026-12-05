package in.swiggy.android.header_widget.tooltip_manager;

import in.swiggy.android.commons.utils.f;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f51822a = i.a(DiscoveryTooltipState.IDLE);
    public static final q0 b = i.a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static u1 f51823c;

    public static void a(DiscoveryTooltipType discoveryTooltipType) {
        if (b.getValue() == discoveryTooltipType) {
            q0 q0Var = f51822a;
            if (q0Var.getValue() != DiscoveryTooltipState.SHOWING) {
                return;
            }
            q0Var.k(DiscoveryTooltipState.DISMISSING);
            u1 u1Var = f51823c;
            if (u1Var != null) {
                u1Var.e(null);
            }
            f51823c = n.w((d0) f.f31969e.getF87262a(), null, null, new GlobalPmmTooltipStateManager$dismissTooltip$1(2, null), 3);
        }
    }

    public static boolean b(DiscoveryTooltipType discoveryTooltipType) {
        q0 q0Var = f51822a;
        if (q0Var.getValue() != DiscoveryTooltipState.IDLE) {
            return false;
        }
        u1 u1Var = f51823c;
        if (u1Var != null) {
            u1Var.e(null);
        }
        q0Var.k(DiscoveryTooltipState.SHOWING);
        b.k(discoveryTooltipType);
        return true;
    }
}
