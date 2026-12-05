package in.swiggy.android.foodcart.fragments;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.activities.HomeActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initCorePlugin$plugin$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public CartLynxFragment$initCorePlugin$plugin$2(CartLynxFragment cartLynxFragment) {
        super(0, cartLynxFragment, CartLynxFragment.class, "navigateToHome", "navigateToHome()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CartLynxFragment cartLynxFragment = (CartLynxFragment) this.receiver;
        in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
        in.swiggy.android.foodcart.service.b bVarX1 = cartLynxFragment.x1();
        bVarX1.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("fromWebCart", true);
        bundle.putString("launchReferrer", "web-cart");
        FragmentActivity activity = bVarX1.f51247a.getActivity();
        if (activity != null) {
            if (bVarX1.f51251f == null) {
                Intrinsics.l("kClassProvider");
                throw null;
            }
            Intent intent = new Intent(activity, (Class<?>) HomeActivity.class);
            intent.putExtras(bundle);
            intent.addFlags(603979776);
            activity.startActivity(intent);
        }
        return Unit.f87273a;
    }
}
