package in.swiggy.android.repositories.cart.services;

import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H&J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H&J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H&J\u0016\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H&J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0004\u001a\u00020\u0003H&J\u001c\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u000bH&J\"\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fH&J\u001a\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0011H&¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/repositories/cart/services/IFoodCartMetadataService;", "", "getReviewedFoodCartId", "", AuthorizationResponseParser.SCOPE, "getCartSource", "getCartAddressId", "shouldRefreshPage", "", "isMroCartSession", "getSubscriptionPlanId", "", "getLastInteractedCartContext", "Lin/swiggy/android/repositories/cart/services/MroCartContext;", "getSelectedRestaurantIds", "", "getParentCartMetadata", "Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "retainCartSource", "", "cartSource", "retainSubscriptionPlanId", "subscriptionPlanId", "retainSelectedRestaurantIds", "restaurantIds", "retainParentCartMetadata", "metadata", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IFoodCartMetadataService {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ String getCartAddressId$default(IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getCartAddressId");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iFoodCartMetadataService.getCartAddressId(str);
    }

    static /* synthetic */ String getCartSource$default(IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getCartSource");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iFoodCartMetadataService.getCartSource(str);
    }

    static /* synthetic */ MroCartContext getLastInteractedCartContext$default(IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getLastInteractedCartContext");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        return iFoodCartMetadataService.getLastInteractedCartContext(str);
    }

    static /* synthetic */ MroParentCartMetadata getParentCartMetadata$default(IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getParentCartMetadata");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iFoodCartMetadataService.getParentCartMetadata(str);
    }

    static /* synthetic */ String getReviewedFoodCartId$default(IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getReviewedFoodCartId");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iFoodCartMetadataService.getReviewedFoodCartId(str);
    }

    static /* synthetic */ List getSelectedRestaurantIds$default(IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getSelectedRestaurantIds");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iFoodCartMetadataService.getSelectedRestaurantIds(str);
    }

    static /* synthetic */ int getSubscriptionPlanId$default(IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getSubscriptionPlanId");
            return 0;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iFoodCartMetadataService.getSubscriptionPlanId(str);
    }

    static /* synthetic */ boolean isMroCartSession$default(IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: isMroCartSession");
            return false;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iFoodCartMetadataService.isMroCartSession(str);
    }

    static /* synthetic */ void retainCartSource$default(IFoodCartMetadataService iFoodCartMetadataService, String str, String str2, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: retainCartSource");
            return;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        iFoodCartMetadataService.retainCartSource(str, str2);
    }

    static /* synthetic */ void retainParentCartMetadata$default(IFoodCartMetadataService iFoodCartMetadataService, String str, MroParentCartMetadata mroParentCartMetadata, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: retainParentCartMetadata");
            return;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        iFoodCartMetadataService.retainParentCartMetadata(str, mroParentCartMetadata);
    }

    static /* synthetic */ void retainSelectedRestaurantIds$default(IFoodCartMetadataService iFoodCartMetadataService, String str, List list, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: retainSelectedRestaurantIds");
            return;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        iFoodCartMetadataService.retainSelectedRestaurantIds(str, list);
    }

    static /* synthetic */ void retainSubscriptionPlanId$default(IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, int i3, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: retainSubscriptionPlanId");
            return;
        }
        if ((i3 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        iFoodCartMetadataService.retainSubscriptionPlanId(str, i2);
    }

    static /* synthetic */ boolean shouldRefreshPage$default(IFoodCartMetadataService iFoodCartMetadataService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: shouldRefreshPage");
            return false;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iFoodCartMetadataService.shouldRefreshPage(str);
    }

    String getCartAddressId(@NotNull String scope);

    String getCartSource(@NotNull String scope);

    MroCartContext getLastInteractedCartContext(String scope);

    MroParentCartMetadata getParentCartMetadata(@NotNull String scope);

    String getReviewedFoodCartId(@NotNull String scope);

    List<String> getSelectedRestaurantIds(@NotNull String scope);

    int getSubscriptionPlanId(@NotNull String scope);

    boolean isMroCartSession(@NotNull String scope);

    void retainCartSource(@NotNull String scope, String cartSource);

    void retainParentCartMetadata(@NotNull String scope, @NotNull MroParentCartMetadata metadata);

    void retainSelectedRestaurantIds(@NotNull String scope, List<String> restaurantIds);

    void retainSubscriptionPlanId(@NotNull String scope, int subscriptionPlanId);

    boolean shouldRefreshPage(@NotNull String scope);
}
