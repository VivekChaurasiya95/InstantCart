package in.swiggy.android.suggesterpage.fragment;

import in.swiggy.android.menupage.utils.cart.k;
import in.swiggy.android.partialcart.b0;
import in.swiggy.android.partialcart.i;
import in.swiggy.android.repositories.cart.data.f;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SuggesterFragment$bindPartialWebCart$2 extends FunctionReferenceImpl implements Function0<b0> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) this.receiver;
        if (!dVar.A.isInitialized()) {
            return null;
        }
        i iVar = dVar.U3().f61694h;
        return iVar.g((f) ((k) iVar.f61674c).i(MroCartScope.AIP.getScopeValue()).getValue());
    }
}
