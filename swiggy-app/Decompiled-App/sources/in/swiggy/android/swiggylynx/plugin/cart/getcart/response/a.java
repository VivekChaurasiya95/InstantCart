package in.swiggy.android.swiggylynx.plugin.cart.getcart.response;

import com.facebook.appevents.j;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.swiggylynx.plugin.cart.ipl.ExpiryTimerPayload;
import in.swiggy.android.swiggylynx.plugin.cart.ipl.PayloadType;
import in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.QuickCheckoutPayload;
import in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.QuickCheckoutType;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartDishStyle;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartSocialMarkerStyle;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartSocialMarkerStyle$$serializer;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartUpdateCouponRequestParams$$serializer;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartUpdateParams;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartUpdateParams$$serializer;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CustomizeCartResponsePayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.CartStoreConfig$$serializer;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartGetLocalCartPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartSessionInfoPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartUpdateCartItemsPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.StoreInfo$$serializer;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.WebCartItem$$serializer;
import in.swiggy.android.swiggylynx.plugin.decx_chat.OrderType;
import in.swiggy.android.swiggylynx.plugin.decx_chat.UpdateAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineCashCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineoutMenuCartData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemCartCategoryType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartItem$$serializer;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.n;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65076a;

    public /* synthetic */ a(int i2) {
        this.f65076a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f65076a) {
            case 0:
                CartItem.Companion companion = CartItem.Companion;
                return new e(n.f88699a, 0);
            case 1:
                CartItem.Companion companion2 = CartItem.Companion;
                return new e(z1.f88597a, 0);
            case 2:
                CartItem.Companion companion3 = CartItem.Companion;
                ItemCartCategoryType[] itemCartCategoryTypeArrValues = ItemCartCategoryType.values();
                itemCartCategoryTypeArrValues.getClass();
                return new b0("in.swiggy.android.tejas.commons.oldapi.models.menu.ItemCartCategoryType", itemCartCategoryTypeArrValues);
            case 3:
                ExpiryTimerPayload.Companion companion4 = ExpiryTimerPayload.Companion;
                PayloadType[] payloadTypeArrValues = PayloadType.values();
                payloadTypeArrValues.getClass();
                return new b0("in.swiggy.android.swiggylynx.plugin.cart.ipl.PayloadType", payloadTypeArrValues);
            case 4:
                QuickCheckoutPayload.Companion companion5 = QuickCheckoutPayload.INSTANCE;
                QuickCheckoutType[] quickCheckoutTypeArrValues = QuickCheckoutType.values();
                quickCheckoutTypeArrValues.getClass();
                return new b0("in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.QuickCheckoutType", quickCheckoutTypeArrValues);
            case 5:
                CartDishStyle.Companion companion6 = CartDishStyle.INSTANCE;
                return new e(CartSocialMarkerStyle$$serializer.INSTANCE, 0);
            case 6:
                CartSocialMarkerStyle.Companion companion7 = CartSocialMarkerStyle.INSTANCE;
                SocialMarkerType[] socialMarkerTypeArrValues = SocialMarkerType.values();
                socialMarkerTypeArrValues.getClass();
                return new b0("in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType", socialMarkerTypeArrValues);
            case 7:
                CartUpdateParams.Companion companion8 = CartUpdateParams.INSTANCE;
                return new e(z1.f88597a, 0);
            case 8:
                CartUpdateParams.Companion companion9 = CartUpdateParams.INSTANCE;
                return new e(CartUpdateParams$$serializer.INSTANCE, 0);
            case 9:
                CartUpdateParams.Companion companion10 = CartUpdateParams.INSTANCE;
                return new e(CartItem$$serializer.INSTANCE, 0);
            case 10:
                CartUpdateParams.Companion companion11 = CartUpdateParams.INSTANCE;
                return new e(CartUpdateCouponRequestParams$$serializer.INSTANCE, 0);
            case 11:
                CartUpdateParams.Companion companion12 = CartUpdateParams.INSTANCE;
                return new e(n.f88699a, 0);
            case 12:
                CartUpdateParams.Companion companion13 = CartUpdateParams.INSTANCE;
                return new e(z1.f88597a, 0);
            case 13:
                CartUpdateParams.Companion companion14 = CartUpdateParams.INSTANCE;
                z1 z1Var = z1.f88597a;
                return new r0(z1Var, j.x(z1Var));
            case 14:
                CartUpdateParams.Companion companion15 = CartUpdateParams.INSTANCE;
                z1 z1Var2 = z1.f88597a;
                return new r0(z1Var2, z1Var2);
            case 15:
                CustomizeCartResponsePayload.Companion companion16 = CustomizeCartResponsePayload.Companion;
                return new e(GroupVariation2$$serializer.INSTANCE, 0);
            case 16:
                CustomizeCartResponsePayload.Companion companion17 = CustomizeCartResponsePayload.Companion;
                return new e(CartAddon$$serializer.INSTANCE, 0);
            case 17:
                InstamartGetLocalCartPayload.Companion companion18 = InstamartGetLocalCartPayload.Companion;
                return new e(LocalInstamartItem$$serializer.INSTANCE, 0);
            case 18:
                InstamartGetLocalCartPayload.Companion companion19 = InstamartGetLocalCartPayload.Companion;
                return new e(CartStoreConfig$$serializer.INSTANCE, 0);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                InstamartSessionInfoPayload.Companion companion20 = InstamartSessionInfoPayload.Companion;
                z1 z1Var3 = z1.f88597a;
                return new r0(z1Var3, z1Var3);
            case 20:
                InstamartUpdateCartItemsPayload.Companion companion21 = InstamartUpdateCartItemsPayload.Companion;
                return new e(StoreInfo$$serializer.INSTANCE, 0);
            case 21:
                InstamartUpdateCartItemsPayload.Companion companion22 = InstamartUpdateCartItemsPayload.Companion;
                return new e(WebCartItem$$serializer.INSTANCE, 0);
            case 22:
                InstamartUpdateCartItemsPayload.Companion companion23 = InstamartUpdateCartItemsPayload.Companion;
                return new e(z1.f88597a, 0);
            case 23:
                UpdateAddressRequestPayload.Companion companion24 = UpdateAddressRequestPayload.Companion;
                OrderType[] orderTypeArrValues = OrderType.values();
                orderTypeArrValues.getClass();
                return new b0("in.swiggy.android.swiggylynx.plugin.decx_chat.OrderType", orderTypeArrValues);
            case 24:
                return DealCartData._childSerializers$_anonymous_();
            case 25:
                return DigitalMenuCartItem._childSerializers$_anonymous_();
            case 26:
                return DigitalMenuCartItem._childSerializers$_anonymous_$0();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return DineCashCartData._childSerializers$_anonymous_();
            case 28:
                return DineoutMenuCartData._childSerializers$_anonymous_();
            default:
                return DineoutMenuCartData._childSerializers$_anonymous_$0();
        }
    }
}
