package in.swiggy.android.repositories.cart.services;

import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\n\u001a\u0012\u0010\u000b\u001a\u00020\u0001*\u00020\n2\u0006\u0010\f\u001a\u00020\r\u001a\u0014\u0010\u0003\u001a\u00020\u0001*\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¨\u0006\u000e"}, d2 = {"getDefaultCartService", "Lin/swiggy/android/repositories/cart/services/ICartService;", "Lin/swiggy/android/repositories/cart/services/ICartServiceProvider;", "getCartServiceForRestaurant", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "", "getLastInteractedCartService", "foodCartMetadataService", "Lin/swiggy/android/repositories/cart/services/IFoodCartMetadataService;", AuthorizationResponseParser.SCOPE, "Lin/swiggy/android/repositories/cart/services/IMroCartService;", "getCartService", LogCategory.CONTEXT, "Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;", "repositories"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartServiceProviderExtensionsKt {
    @NotNull
    public static final ICartService getCartService(@NotNull IMroCartService iMroCartService, @NotNull CartServiceProviderContext cartServiceProviderContext) {
        iMroCartService.getClass();
        cartServiceProviderContext.getClass();
        return iMroCartService.getCartService(new MroCartContext(cartServiceProviderContext.getRestaurantId(), cartServiceProviderContext.getScope()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final ICartService getCartServiceForRestaurant(@NotNull IMroCartService iMroCartService, String str) {
        iMroCartService.getClass();
        String str2 = null;
        Object[] objArr = 0;
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        return iMroCartService.getCartService(new MroCartContext(string, str2, 2, objArr == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final ICartService getDefaultCartService(@NotNull ICartServiceProvider iCartServiceProvider) {
        iCartServiceProvider.getClass();
        return iCartServiceProvider.getCartService(new CartServiceProviderContext("", null, 2, 0 == true ? 1 : 0));
    }

    @NotNull
    public static final ICartService getLastInteractedCartService(@NotNull ICartServiceProvider iCartServiceProvider, @NotNull IFoodCartMetadataService iFoodCartMetadataService, String str) {
        ICartService cartService;
        iCartServiceProvider.getClass();
        iFoodCartMetadataService.getClass();
        MroCartContext lastInteractedCartContext = iFoodCartMetadataService.getLastInteractedCartContext(str);
        return (lastInteractedCartContext == null || (cartService = iCartServiceProvider.getCartService(new CartServiceProviderContext(lastInteractedCartContext.getRestaurantId(), lastInteractedCartContext.getScope()))) == null) ? getDefaultCartService(iCartServiceProvider) : cartService;
    }

    public static /* synthetic */ ICartService getLastInteractedCartService$default(ICartServiceProvider iCartServiceProvider, IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return getLastInteractedCartService(iCartServiceProvider, iFoodCartMetadataService, str);
    }

    public static /* synthetic */ ICartService getLastInteractedCartService$default(IMroCartService iMroCartService, IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return getLastInteractedCartService(iMroCartService, iFoodCartMetadataService, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final ICartService getDefaultCartService(@NotNull IMroCartService iMroCartService) {
        iMroCartService.getClass();
        return iMroCartService.getCartService(new MroCartContext("", null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final ICartService getCartServiceForRestaurant(@NotNull ICartServiceProvider iCartServiceProvider, @NotNull String str) {
        iCartServiceProvider.getClass();
        str.getClass();
        String string = StringsKt.u0(str).toString();
        if (string == null) {
            string = "";
        }
        return iCartServiceProvider.getCartService(new CartServiceProviderContext(string, null, 2, 0 == true ? 1 : 0));
    }

    @NotNull
    public static final ICartService getLastInteractedCartService(@NotNull IMroCartService iMroCartService, @NotNull IFoodCartMetadataService iFoodCartMetadataService, String str) {
        ICartService cartService;
        iMroCartService.getClass();
        iFoodCartMetadataService.getClass();
        MroCartContext lastInteractedCartContext = iFoodCartMetadataService.getLastInteractedCartContext(str);
        return (lastInteractedCartContext == null || (cartService = iMroCartService.getCartService(lastInteractedCartContext)) == null) ? getDefaultCartService(iMroCartService) : cartService;
    }
}
