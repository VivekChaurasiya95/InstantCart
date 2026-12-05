package in.swiggy.android.foodcart.fragments;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initCorePlugin$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public CartLynxFragment$initCorePlugin$2(CartLynxFragment cartLynxFragment) {
        super(1, cartLynxFragment, CartLynxFragment.class, "onSubmitFeedback", "onSubmitFeedback(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        CartLynxFragment cartLynxFragment = (CartLynxFragment) this.receiver;
        in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
        in.swiggy.android.foodcart.service.b bVarX1 = cartLynxFragment.x1();
        bVarX1.getClass();
        if (StringsKt.K(str, "explore", false)) {
            io.reactivex.processors.c cVar = bVarX1.f51253h;
            if (cVar == null) {
                Intrinsics.l("searchSubmitFeedback");
                throw null;
            }
            cVar.t(str);
            bVarX1.a();
        } else if (StringsKt.K(str, "food-page", false)) {
            io.reactivex.processors.c cVar2 = bVarX1.f51254i;
            if (cVar2 == null) {
                Intrinsics.l("hideRestoSubmitFeedback");
                throw null;
            }
            cVar2.t(str);
            bVarX1.a();
        }
        return Unit.f87273a;
    }
}
