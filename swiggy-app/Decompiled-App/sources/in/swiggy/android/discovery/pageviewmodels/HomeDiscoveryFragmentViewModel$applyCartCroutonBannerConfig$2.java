package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeDiscoveryFragmentViewModel$applyCartCroutonBannerConfig$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ICartServiceProvider iCartServiceProvider = ((c0) this.receiver).A2;
        if (iCartServiceProvider != null) {
            return Boolean.valueOf(ICartServiceProvider.isMroCartSession$default(iCartServiceProvider, null, 1, null));
        }
        Intrinsics.l("cartServiceProvider");
        throw null;
    }
}
