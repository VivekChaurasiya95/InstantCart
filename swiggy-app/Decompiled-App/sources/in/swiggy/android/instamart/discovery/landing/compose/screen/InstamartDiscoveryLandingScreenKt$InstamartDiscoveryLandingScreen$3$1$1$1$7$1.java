package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartDiscoveryLandingScreenKt$InstamartDiscoveryLandingScreen$3$1$1$1$7$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    /* JADX WARN: Code duplicated, block: B:34:0x004d  */
    public final void e(int i2, int i3) {
        a aVar;
        String str;
        kotlinx.coroutines.u1 u1Var;
        g2 g2Var = (g2) this.receiver;
        Object value = g2Var.U.getValue();
        w1 w1Var = value instanceof w1 ? (w1) value : null;
        if (w1Var == null) {
            return;
        }
        d dVar = w1Var.f53915f;
        g0 g0Var = g2Var.f53725m;
        boolean z = false;
        boolean z2 = w1Var.f53913d || (dVar != null && dVar.f53650f);
        boolean z3 = dVar != null && dVar.f53648d;
        if (g2Var.Y1 || ((u1Var = g2Var.X1) != null && u1Var.a())) {
            z = true;
        }
        if (!g0Var.f53705f || i3 <= 0 || i2 < i3 - 1 || z2 || z3 || z) {
            aVar = null;
        } else {
            int i4 = g0Var.f53707h;
            f0 f0Var = (f0) CollectionsKt.W(i4, g0Var.f53706g);
            if (f0Var == null || (str = f0Var.f53682h) == null) {
                aVar = null;
            } else {
                String str2 = !StringsKt.T(str) ? str : null;
                if (str2 == null) {
                    aVar = null;
                } else {
                    aVar = new a(i4, str2, g0.c(f0Var), f0Var.f53684j, g0Var.f53708i);
                }
            }
        }
        if (aVar == null) {
            return;
        }
        g2Var.Y1 = true;
        g2Var.X1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(g2Var), null, null, new InstamartDiscoveryLandingViewModel$onCategoryListingPaneNearEnd$1(g2Var, aVar, null), 3);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        e(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.f87273a;
    }
}
