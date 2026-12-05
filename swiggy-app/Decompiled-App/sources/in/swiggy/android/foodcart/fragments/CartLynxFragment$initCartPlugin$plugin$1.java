package in.swiggy.android.foodcart.fragments;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initCartPlugin$plugin$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public CartLynxFragment$initCartPlugin$plugin$1(CartLynxFragment cartLynxFragment) {
        super(0, cartLynxFragment, CartLynxFragment.class, "loadUrlWithoutParams", "loadUrlWithoutParams()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CartLynxFragment cartLynxFragment = (CartLynxFragment) this.receiver;
        in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
        cartLynxFragment.x1().l(cartLynxFragment.getArguments());
        com.swiggy.lynx.webinterface.b.a(cartLynxFragment, cartLynxFragment.S1(), cartLynxFragment.F1(), 252);
        return Unit.f87273a;
    }
}
