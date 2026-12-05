package in.swiggy.android.feature.collection;

import in.swiggy.android.repositories.cart.services.MroCartScope;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionFragment$bindPartialWebCart$2 extends FunctionReferenceImpl implements Function0<in.swiggy.android.partialcart.b0> {
    public CollectionFragment$bindPartialWebCart$2(in.swiggy.android.mvvm.aarch.a aVar) {
        super(0, aVar, k0.class, "currentAipQuickCheckoutBridgeUpdate", "currentAipQuickCheckoutBridgeUpdate()Lin/swiggy/android/partialcart/QuickCheckoutBridgeUpdate;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        k0 k0Var = (k0) this.receiver;
        if (k0Var.x5 == null || !k0Var.D6.isInitialized()) {
            return null;
        }
        in.swiggy.android.partialcart.i iVar = k0Var.r6().f61694h;
        return iVar.g((in.swiggy.android.repositories.cart.data.f) ((in.swiggy.android.menupage.utils.cart.k) iVar.f61674c).i(MroCartScope.AIP.getScopeValue()).getValue());
    }
}
