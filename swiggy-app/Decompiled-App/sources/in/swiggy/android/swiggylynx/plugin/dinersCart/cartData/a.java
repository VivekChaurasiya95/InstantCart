package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import com.facebook.appevents.j;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuLayout;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuTheme;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuVersion;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import in.swiggy.android.swiggylynx.plugin.dinersCart.getcart.response.CartItem$$serializer;
import in.swiggy.android.swiggylynx.plugin.dinersCart.getcart.response.EventGetCartResponsePayload;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.Slot;
import in.swiggy.android.swiggylynx.plugin.dynamicXPWP.request.DynamicKeysRequestPayload;
import in.swiggy.android.swiggylynx.plugin.dynamicXPWP.response.DynamicKeysResponsePayload;
import in.swiggy.android.swiggylynx.plugin.fileupload.payload.FileUploadPayload;
import in.swiggy.android.swiggylynx.plugin.frequencyCapping.FrequencyCapping;
import in.swiggy.android.swiggylynx.plugin.gifting.CouponCode$$serializer;
import in.swiggy.android.swiggylynx.plugin.gifting.UpdateGiftingCartItem;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.isjuspayavailable.IsJuspayAvailableResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.JuspayRequestParams;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.allUpiIntentAvailableMethods.AllUpiIntentAvailableMethodsResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.allUpiIntentAvailableMethods.UpiIntentInfo$$serializer;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.IsUpiAvailableRequestPayload;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItem$$serializer;
import in.swiggy.android.tejas.oldapi.models.cart.d1;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65255a;

    public /* synthetic */ a(int i2) {
        this.f65255a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f65255a) {
            case 0:
                return DinersCartStorageData._init_$_anonymous_();
            case 1:
                return EventsTicketCartData._childSerializers$_anonymous_();
            case 2:
                return StealDealCartData._childSerializers$_anonymous_();
            case 3:
                return StealDealLocalCartV2._childSerializers$_anonymous_();
            case 4:
                RestaurantMenuConfig.Companion companion = RestaurantMenuConfig.INSTANCE;
                DigitalMenuVersion[] digitalMenuVersionArrValues = DigitalMenuVersion.values();
                digitalMenuVersionArrValues.getClass();
                return new b0("in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuVersion", digitalMenuVersionArrValues);
            case 5:
                RestaurantMenuConfig.Companion companion2 = RestaurantMenuConfig.INSTANCE;
                DigitalMenuLayout[] digitalMenuLayoutArrValues = DigitalMenuLayout.values();
                digitalMenuLayoutArrValues.getClass();
                return new b0("in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuLayout", digitalMenuLayoutArrValues);
            case 6:
                RestaurantMenuConfig.Companion companion3 = RestaurantMenuConfig.INSTANCE;
                DigitalMenuTheme[] digitalMenuThemeArrValues = DigitalMenuTheme.values();
                digitalMenuThemeArrValues.getClass();
                return new b0("in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuTheme", digitalMenuThemeArrValues);
            case 7:
                EventGetCartResponsePayload.Companion companion4 = EventGetCartResponsePayload.Companion;
                return new e(CartItem$$serializer.INSTANCE, 0);
            case 8:
                return CartItem._childSerializers$_anonymous_();
            case 9:
                return CartItem._childSerializers$_anonymous_$0();
            case 10:
                return DinersCartPayLoad._childSerializers$_anonymous_();
            case 11:
                return DinersCartPayLoad._childSerializers$_anonymous_$0();
            case 12:
                return Slot._childSerializers$_anonymous_();
            case 13:
                DynamicKeysRequestPayload.Companion companion5 = DynamicKeysRequestPayload.INSTANCE;
                return new e(z1.f88597a, 0);
            case 14:
                DynamicKeysRequestPayload.Companion companion6 = DynamicKeysRequestPayload.INSTANCE;
                return new e(z1.f88597a, 0);
            case 15:
                DynamicKeysResponsePayload.Companion companion7 = DynamicKeysResponsePayload.INSTANCE;
                z1 z1Var = z1.f88597a;
                return new r0(z1Var, j.x(z1Var));
            case 16:
                DynamicKeysResponsePayload.Companion companion8 = DynamicKeysResponsePayload.INSTANCE;
                z1 z1Var2 = z1.f88597a;
                return new r0(z1Var2, j.x(z1Var2));
            case 17:
                FileUploadPayload.Companion companion9 = FileUploadPayload.INSTANCE;
                z1 z1Var3 = z1.f88597a;
                return new r0(z1Var3, z1Var3);
            case 18:
                FileUploadPayload.Companion companion10 = FileUploadPayload.INSTANCE;
                return new e(z1.f88597a, 0);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                FrequencyCapping.Companion companion11 = FrequencyCapping.INSTANCE;
                return CappingMode.INSTANCE.serializer();
            case 20:
                UpdateGiftingCartItem.Companion companion12 = UpdateGiftingCartItem.Companion;
                return new e(in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartItem$$serializer.INSTANCE, 0);
            case 21:
                UpdateGiftingCartItem.Companion companion13 = UpdateGiftingCartItem.Companion;
                return new e(InstamartItem$$serializer.INSTANCE, 0);
            case 22:
                UpdateGiftingCartItem.Companion companion14 = UpdateGiftingCartItem.Companion;
                return new e(d1.a.INSTANCE, 0);
            case 23:
                UpdateGiftingCartItem.Companion companion15 = UpdateGiftingCartItem.Companion;
                return new e(CouponCode$$serializer.INSTANCE, 0);
            case 24:
                UpdateGiftingCartItem.Companion companion16 = UpdateGiftingCartItem.Companion;
                z1 z1Var4 = z1.f88597a;
                return new r0(z1Var4, j.x(z1Var4));
            case 25:
                IsJuspayAvailableResponsePayload.Companion companion17 = IsJuspayAvailableResponsePayload.Companion;
                return new r0(z1.f88597a, h.f88527a);
            case 26:
                JuspayRequestParams.Companion companion18 = JuspayRequestParams.INSTANCE;
                return new e(o0.f88561a, 0);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                JuspayRequestParams.Companion companion19 = JuspayRequestParams.INSTANCE;
                return new e(z1.f88597a, 0);
            case 28:
                AllUpiIntentAvailableMethodsResponsePayload.Companion companion20 = AllUpiIntentAvailableMethodsResponsePayload.Companion;
                return new e(UpiIntentInfo$$serializer.INSTANCE, 0);
            default:
                IsUpiAvailableRequestPayload.Companion companion21 = IsUpiAvailableRequestPayload.INSTANCE;
                return new e(z1.f88597a, 0);
        }
    }
}
