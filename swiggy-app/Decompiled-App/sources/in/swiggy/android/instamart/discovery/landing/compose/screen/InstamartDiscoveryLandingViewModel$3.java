package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartDiscoveryLandingViewModel$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        g0 g0Var = (g0) this.receiver;
        f0 f0Var = (f0) CollectionsKt.W(g0Var.f53707h, g0Var.f53706g);
        boolean z = false;
        if (f0Var != null && f0Var.f53680f) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
