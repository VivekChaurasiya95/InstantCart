package in.swiggy.android.foodcart.fragments;

import in.swiggy.android.swiggylynx.plugin.cart.manageSwipeGesture.ManageSwipeGestureRequestPayload;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initCartPlugin$plugin$3 extends FunctionReferenceImpl implements Function1<ManageSwipeGestureRequestPayload, Unit> {
    public CartLynxFragment$initCartPlugin$plugin$3(CartLynxFragment cartLynxFragment) {
        super(1, cartLynxFragment, CartLynxFragment.class, "excludeGestureRects", "excludeGestureRects(Lin/swiggy/android/swiggylynx/plugin/cart/manageSwipeGesture/ManageSwipeGestureRequestPayload;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CartLynxFragment.t1((CartLynxFragment) this.receiver, (ManageSwipeGestureRequestPayload) obj);
        return Unit.f87273a;
    }
}
