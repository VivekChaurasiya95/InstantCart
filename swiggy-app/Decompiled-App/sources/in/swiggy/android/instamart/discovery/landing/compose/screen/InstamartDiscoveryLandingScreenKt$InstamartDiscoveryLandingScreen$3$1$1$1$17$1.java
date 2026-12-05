package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartDiscoveryLandingScreenKt$InstamartDiscoveryLandingScreen$3$1$1$1$17$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        g2 g2Var = (g2) this.receiver;
        g2Var.getClass();
        kotlinx.coroutines.flow.j0 j0Var = g2Var.f53720h.f52101e;
        Unit unit = Unit.f87273a;
        j0Var.a(unit);
        in.swiggy.android.listingkit.interfaces.k.v(g2Var.z, "deeplink", str, null, 4);
        return unit;
    }
}
