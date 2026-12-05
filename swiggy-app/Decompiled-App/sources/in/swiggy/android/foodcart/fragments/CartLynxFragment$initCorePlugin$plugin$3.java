package in.swiggy.android.foodcart.fragments;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.constants.h;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initCorePlugin$plugin$3 extends FunctionReferenceImpl implements Function1<in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.c, Unit> {
    public CartLynxFragment$initCorePlugin$plugin$3(CartLynxFragment cartLynxFragment) {
        super(1, cartLynxFragment, CartLynxFragment.class, "launchMenuFromRestID", "launchMenuFromRestID(Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/LaunchMenuFromRestIdPayload;)V", 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0085  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:25:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:32:0x010c  */
    /* JADX WARN: Code duplicated, block: B:34:0x011e  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentActivity activity;
        PostableMenuRequest postableMenuRequest;
        Intent intent;
        String strD;
        Object failure;
        in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.c cVar = (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.c) obj;
        cVar.getClass();
        CartLynxFragment cartLynxFragment = (CartLynxFragment) this.receiver;
        in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
        in.swiggy.android.foodcart.service.b bVarX1 = cartLynxFragment.x1();
        bVarX1.getClass();
        String str = cVar.f65722a;
        CartLynxFragment cartLynxFragment2 = bVarX1.f51247a;
        FragmentActivity activity2 = cartLynxFragment2.getActivity();
        String str2 = null;
        if (activity2 != null) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = bVarX1.e().getCart();
            cart.getClass();
            s.Y(cart, cartLynxFragment2.I1(), null);
            try {
                k kVar = Result.b;
                in.swiggy.android.menupage.navigator.a aVar2 = bVarX1.f51252g;
                if (aVar2 == null) {
                    Intrinsics.l("cartMenuLaunchRouter");
                    throw null;
                }
                failure = Boolean.valueOf(aVar2.a(activity2, str, cVar.f65723c, cVar.f65724d, h.a("CartLynxFragment"), bVarX1.d(), bVarX1.d().equals(MroCartScope.IRCTC.getScopeValue())));
                Object obj2 = Boolean.FALSE;
                if (failure instanceof Result.Failure) {
                    failure = obj2;
                }
                if (!((Boolean) failure).booleanValue()) {
                    activity = cartLynxFragment2.getActivity();
                    if (activity != null) {
                        postableMenuRequest = new PostableMenuRequest(null, false, cVar.f65724d, null, null, cVar.f65723c, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554279);
                        if (bVarX1.f51251f != null) {
                            Intrinsics.l("kClassProvider");
                            throw null;
                        }
                        intent = new Intent(activity, (Class<?>) MenuV2Activity.class);
                        intent.putExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str);
                        intent.putExtra("postable_data", postableMenuRequest);
                        intent.putExtra("shouldRefreshMenu", cVar.b);
                        intent.putExtra("launchReferrer", h.a("CartLynxFragment"));
                        if (bVarX1.d().equals(MroCartScope.IRCTC.getScopeValue())) {
                            intent.putExtra("screen_source", "irctc_food_screen");
                            intent.putExtra("source", "irctc_food_screen");
                        }
                        strD = bVarX1.d();
                        if (!StringsKt.T(strD) && !strD.equals(CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE)) {
                            str2 = strD;
                        }
                        if (str2 != null) {
                            intent.putExtra("extra_mro_cart_scope", str2);
                        }
                        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, cartLynxFragment2.getActivity());
                        activity.startActivityForResult(intent, 341);
                    }
                }
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
        } else {
            activity = cartLynxFragment2.getActivity();
            if (activity != null) {
                postableMenuRequest = new PostableMenuRequest(null, false, cVar.f65724d, null, null, cVar.f65723c, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554279);
                if (bVarX1.f51251f != null) {
                    Intrinsics.l("kClassProvider");
                    throw null;
                }
                intent = new Intent(activity, (Class<?>) MenuV2Activity.class);
                intent.putExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str);
                intent.putExtra("postable_data", postableMenuRequest);
                intent.putExtra("shouldRefreshMenu", cVar.b);
                intent.putExtra("launchReferrer", h.a("CartLynxFragment"));
                if (bVarX1.d().equals(MroCartScope.IRCTC.getScopeValue())) {
                    intent.putExtra("screen_source", "irctc_food_screen");
                    intent.putExtra("source", "irctc_food_screen");
                }
                strD = bVarX1.d();
                if (!StringsKt.T(strD)) {
                    str2 = strD;
                }
                if (str2 != null) {
                    intent.putExtra("extra_mro_cart_scope", str2);
                }
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, cartLynxFragment2.getActivity());
                activity.startActivityForResult(intent, 341);
            }
        }
        return Unit.f87273a;
    }
}
