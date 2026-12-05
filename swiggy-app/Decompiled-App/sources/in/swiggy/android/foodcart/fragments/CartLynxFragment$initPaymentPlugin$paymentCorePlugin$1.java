package in.swiggy.android.foodcart.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.f;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import in.swiggy.android.tejas.oldapi.network.responses.e0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initPaymentPlugin$paymentCorePlugin$1 extends FunctionReferenceImpl implements Function1<Intent, Unit> {
    public CartLynxFragment$initPaymentPlugin$paymentCorePlugin$1(CartLynxFragment cartLynxFragment) {
        super(1, cartLynxFragment, CartLynxFragment.class, "postOrderHandler", "postOrderHandler(Landroid/content/Intent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        v0 v0Var;
        Intent intent = (Intent) obj;
        intent.getClass();
        CartLynxFragment cartLynxFragment = (CartLynxFragment) this.receiver;
        in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
        in.swiggy.android.foodcart.service.b bVarX1 = cartLynxFragment.x1();
        bVarX1.getClass();
        String stringExtra = intent.getStringExtra("trackOrderJson");
        String stringExtra2 = intent.getStringExtra("launchScreen");
        CartLynxFragment cartLynxFragment2 = bVarX1.f51247a;
        FragmentActivity activity = cartLynxFragment2.getActivity();
        if (activity != null) {
            in.swiggy.android.feature.payment.services.interfaces.a aVar2 = bVarX1.f51255j;
            if (aVar2 == null) {
                Intrinsics.l("paymentCartObjectService");
                throw null;
            }
            ((in.swiggy.android.feature.payment.services.a) aVar2).a(stringExtra, null, intent.getStringExtra("source"), stringExtra2, activity);
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = bVarX1.e().getCart();
        cart.getClass();
        e0 e0Var = ((in.swiggy.android.repositories.cart.impl.a) cart).f62754a.s;
        if (e0Var == null || (v0Var = e0Var.mReviewedCart) == null) {
            str = "";
        } else {
            str = v0Var.cartId;
            str.getClass();
        }
        if (stringExtra != null) {
            f.O(new in.swiggy.android.feature.home.b(stringExtra, bVarX1, str));
        }
        FragmentActivity activity2 = cartLynxFragment2.getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
        SharedPreferences sharedPreferences = bVarX1.f51248c;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("isPlanAdded", false);
        editorEdit.putInt("planID", 0);
        editorEdit.apply();
        ICartServiceProvider iCartServiceProvider = bVarX1.f51249d;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        iCartServiceProvider.retainSubscriptionPlanId(bVarX1.d(), 0);
        bVarX1.e().getCart().Z();
        return Unit.f87273a;
    }
}
