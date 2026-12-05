package in.swiggy.android.foodcart.fragments;

import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initialisePlugins$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public CartLynxFragment$initialisePlugins$1$4(CartLynxFragment cartLynxFragment) {
        super(0, cartLynxFragment, CartLynxFragment.class, "closeApp", "closeApp()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FragmentActivity activity = ((CartLynxFragment) this.receiver).x1().f51247a.getActivity();
        if (activity != null) {
            activity.finishAffinity();
        }
        return Unit.f87273a;
    }
}
