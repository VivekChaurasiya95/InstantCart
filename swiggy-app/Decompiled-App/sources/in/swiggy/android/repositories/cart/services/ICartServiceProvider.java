package in.swiggy.android.repositories.cart.services;

import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import in.juspay.hyper.constants.LogCategory;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H&¢\u0006\u0004\b\u0019\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H&¢\u0006\u0004\b\u001c\u0010\u0018J\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00160\u001dH&¢\u0006\u0004\b!\u0010 J#\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00160\u001d2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00160\u001dH&¢\u0006\u0004\b$\u0010 J%\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010%2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020(2\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00162\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b+\u0010\u001bJ\u001b\u0010-\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u001e2\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010/\u001a\u00020(H&¢\u0006\u0004\b0\u00101J'\u00103\u001a\u00020\u001e2\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H&¢\u0006\u0004\b3\u00104J!\u00106\u001a\u00020\u001e2\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u00105\u001a\u00020,H&¢\u0006\u0004\b6\u00107J-\u00109\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010%H&¢\u0006\u0004\b9\u0010:J+\u0010;\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070%H&¢\u0006\u0004\b;\u0010:J%\u0010>\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00070<H&¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\u001e2\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u001eH&¢\u0006\u0004\bD\u0010E¨\u0006FÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/repositories/cart/services/ICartServiceProvider;", "", "Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;", LogCategory.CONTEXT, "Lin/swiggy/android/repositories/cart/services/ICartService;", "getCartService", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;)Lin/swiggy/android/repositories/cart/services/ICartService;", "", AuthorizationResponseParser.SCOPE, "Lin/swiggy/android/repositories/cart/services/MroCartScopeConfig;", "getScopeConfig", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroCartScopeConfig;", "", "isMultiCartEnabledForScope", "(Ljava/lang/String;)Z", "isMroCartSession", "Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "getCartLimitReplacementEntry", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;)Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "parentRestaurantId", "clearSiblingRestaurantCartsForMro", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;Ljava/lang/String;)Z", "", "getActiveCartServices", "()Ljava/util/List;", "getActiveCartEntries", "getActiveCartEntriesForScope", "(Ljava/lang/String;)Ljava/util/List;", "getAllActiveCartEntries", "Lio/reactivex/d;", "", "subscribeActiveCartServiceChanges", "()Lio/reactivex/d;", "subscribeActiveCartEntries", "subscribeActiveCartEntriesForScope", "(Ljava/lang/String;)Lio/reactivex/d;", "subscribeAllActiveCartEntries", "", "getAdditionalContext", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;)Ljava/util/Map;", "", "getSubscriptionPlanId", "(Ljava/lang/String;)I", "getSelectedRestaurantIds", "Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "getParentCartMetadata", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "subscriptionPlanId", "retainSubscriptionPlanId", "(Ljava/lang/String;I)V", "restaurantIds", "retainSelectedRestaurantIds", "(Ljava/lang/String;Ljava/util/List;)V", "metadata", "retainParentCartMetadata", "(Ljava/lang/String;Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;)V", "additionalContext", "setAdditionalContext", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;Ljava/util/Map;)V", "mergeAdditionalContext", "", UserMetadata.KEYDATA_FILENAME, "removeAdditionalContextKeys", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;Ljava/util/Set;)V", "clearFoodCart", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;)V", "clearAllFoodCarts", "(Ljava/lang/String;)V", "clearAllFoodCartsForAllScopes", "()V", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ICartServiceProvider {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void clearAllFoodCarts$default(ICartServiceProvider iCartServiceProvider, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: clearAllFoodCarts");
            return;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        iCartServiceProvider.clearAllFoodCarts(str);
    }

    static /* synthetic */ MroParentCartMetadata getParentCartMetadata$default(ICartServiceProvider iCartServiceProvider, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getParentCartMetadata");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iCartServiceProvider.getParentCartMetadata(str);
    }

    static /* synthetic */ MroCartScopeConfig getScopeConfig$default(ICartServiceProvider iCartServiceProvider, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getScopeConfig");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iCartServiceProvider.getScopeConfig(str);
    }

    static /* synthetic */ List getSelectedRestaurantIds$default(ICartServiceProvider iCartServiceProvider, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getSelectedRestaurantIds");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iCartServiceProvider.getSelectedRestaurantIds(str);
    }

    static /* synthetic */ int getSubscriptionPlanId$default(ICartServiceProvider iCartServiceProvider, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getSubscriptionPlanId");
            return 0;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iCartServiceProvider.getSubscriptionPlanId(str);
    }

    static /* synthetic */ boolean isMroCartSession$default(ICartServiceProvider iCartServiceProvider, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: isMroCartSession");
            return false;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iCartServiceProvider.isMroCartSession(str);
    }

    static /* synthetic */ boolean isMultiCartEnabledForScope$default(ICartServiceProvider iCartServiceProvider, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: isMultiCartEnabledForScope");
            return false;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iCartServiceProvider.isMultiCartEnabledForScope(str);
    }

    static /* synthetic */ void retainParentCartMetadata$default(ICartServiceProvider iCartServiceProvider, String str, MroParentCartMetadata mroParentCartMetadata, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: retainParentCartMetadata");
            return;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        iCartServiceProvider.retainParentCartMetadata(str, mroParentCartMetadata);
    }

    static /* synthetic */ void retainSelectedRestaurantIds$default(ICartServiceProvider iCartServiceProvider, String str, List list, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: retainSelectedRestaurantIds");
            return;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        iCartServiceProvider.retainSelectedRestaurantIds(str, list);
    }

    static /* synthetic */ void retainSubscriptionPlanId$default(ICartServiceProvider iCartServiceProvider, String str, int i2, int i3, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: retainSubscriptionPlanId");
            return;
        }
        if ((i3 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        iCartServiceProvider.retainSubscriptionPlanId(str, i2);
    }

    void clearAllFoodCarts(@NotNull String scope);

    void clearAllFoodCartsForAllScopes();

    void clearFoodCart(@NotNull CartServiceProviderContext context);

    boolean clearSiblingRestaurantCartsForMro(@NotNull CartServiceProviderContext context, String parentRestaurantId);

    @NotNull
    List<MroCartEntry> getActiveCartEntries();

    @NotNull
    List<MroCartEntry> getActiveCartEntriesForScope(@NotNull String scope);

    @NotNull
    List<ICartService> getActiveCartServices();

    Map<String, String> getAdditionalContext(@NotNull CartServiceProviderContext context);

    @NotNull
    List<MroCartEntry> getAllActiveCartEntries();

    MroCartEntry getCartLimitReplacementEntry(@NotNull CartServiceProviderContext context);

    @NotNull
    ICartService getCartService(@NotNull CartServiceProviderContext context);

    MroParentCartMetadata getParentCartMetadata(@NotNull String scope);

    @NotNull
    MroCartScopeConfig getScopeConfig(@NotNull String scope);

    List<String> getSelectedRestaurantIds(@NotNull String scope);

    int getSubscriptionPlanId(@NotNull String scope);

    boolean isMroCartSession(@NotNull String scope);

    boolean isMultiCartEnabledForScope(@NotNull String scope);

    void mergeAdditionalContext(@NotNull CartServiceProviderContext context, @NotNull Map<String, String> additionalContext);

    void removeAdditionalContextKeys(@NotNull CartServiceProviderContext context, @NotNull Set<String> keys);

    void retainParentCartMetadata(@NotNull String scope, @NotNull MroParentCartMetadata metadata);

    void retainSelectedRestaurantIds(@NotNull String scope, @NotNull List<String> restaurantIds);

    void retainSubscriptionPlanId(@NotNull String scope, int subscriptionPlanId);

    void setAdditionalContext(@NotNull CartServiceProviderContext context, Map<String, String> additionalContext);

    @NotNull
    io.reactivex.d<List<MroCartEntry>> subscribeActiveCartEntries();

    @NotNull
    io.reactivex.d<List<MroCartEntry>> subscribeActiveCartEntriesForScope(@NotNull String scope);

    @NotNull
    io.reactivex.d<Unit> subscribeActiveCartServiceChanges();

    @NotNull
    io.reactivex.d<List<MroCartEntry>> subscribeAllActiveCartEntries();
}
