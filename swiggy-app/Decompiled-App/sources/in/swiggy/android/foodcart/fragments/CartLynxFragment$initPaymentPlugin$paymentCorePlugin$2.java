package in.swiggy.android.foodcart.fragments;

import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.giftingCart.e;
import in.swiggy.android.repositories.cart.services.ICartService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initPaymentPlugin$paymentCorePlugin$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public CartLynxFragment$initPaymentPlugin$paymentCorePlugin$2(CartLynxFragment cartLynxFragment) {
        super(0, cartLynxFragment, CartLynxFragment.class, "clearGiftingCart", "clearGiftingCart()V", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m302invoke() {
        CartLynxFragment cartLynxFragment = (CartLynxFragment) this.receiver;
        in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
        dagger.a aVar2 = cartLynxFragment.u2;
        if (aVar2 == null) {
            Intrinsics.l("giftingCartService");
            throw null;
        }
        ((ICartService) aVar2.get()).wipe();
        n.w(LifecycleOwnerKt.getLifecycleScope(cartLynxFragment), null, null, new CartLynxFragment$clearGiftingCart$1(cartLynxFragment, null), 3);
        dagger.a aVar3 = cartLynxFragment.w2;
        if (aVar3 != null) {
            ((e) aVar3.get()).f();
        } else {
            Intrinsics.l("giftingCartState");
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m302invoke();
        return Unit.f87273a;
    }
}
