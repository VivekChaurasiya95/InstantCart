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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u00020\u001d2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\"\u0010#J%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010$2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b%\u0010&J-\u0010(\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010$H&¢\u0006\u0004\b(\u0010)J+\u0010*\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0$H&¢\u0006\u0004\b*\u0010)J%\u0010-\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0+H&¢\u0006\u0004\b-\u0010.¨\u0006/À\u0006\u0003"}, d2 = {"Lin/swiggy/android/repositories/cart/services/IMroCartService;", "Lin/swiggy/android/repositories/cart/services/ICartOperationsService;", "Lin/swiggy/android/repositories/cart/services/IFoodCartMetadataService;", "Lin/swiggy/android/repositories/cart/services/ICartScopeChangeObserver;", "Lin/swiggy/android/repositories/cart/services/ICartPageLifecycleObserver;", "Lin/swiggy/android/repositories/cart/services/MroCartContext;", LogCategory.CONTEXT, "Lin/swiggy/android/repositories/cart/services/ICartService;", "getCartService", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)Lin/swiggy/android/repositories/cart/services/ICartService;", "", AuthorizationResponseParser.SCOPE, "Lin/swiggy/android/repositories/cart/services/MroCartScopeConfig;", "getScopeConfig", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroCartScopeConfig;", "", "isMultiCartEnabledForScope", "(Ljava/lang/String;)Z", "Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "getCartLimitReplacementEntry", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "parentRestaurantId", "clearSiblingRestaurantCartsForMro", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Ljava/lang/String;)Z", "", "getActiveCartServices", "(Ljava/lang/String;)Ljava/util/List;", "getActiveCartEntries", "Lio/reactivex/d;", "", "subscribeActiveCartChanges", "()Lio/reactivex/d;", "clearCart", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)V", "clearAll", "(Ljava/lang/String;)V", "", "getAdditionalContext", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)Ljava/util/Map;", "additionalContext", "setAdditionalContext", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Ljava/util/Map;)V", "mergeAdditionalContext", "", UserMetadata.KEYDATA_FILENAME, "removeAdditionalContextKeys", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Ljava/util/Set;)V", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IMroCartService extends ICartOperationsService, IFoodCartMetadataService, ICartScopeChangeObserver, ICartPageLifecycleObserver {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void clearAll$default(IMroCartService iMroCartService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: clearAll");
            return;
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        iMroCartService.clearAll(str);
    }

    static /* synthetic */ List getActiveCartEntries$default(IMroCartService iMroCartService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getActiveCartEntries");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        return iMroCartService.getActiveCartEntries(str);
    }

    static /* synthetic */ List getActiveCartServices$default(IMroCartService iMroCartService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getActiveCartServices");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        return iMroCartService.getActiveCartServices(str);
    }

    static /* synthetic */ MroCartScopeConfig getScopeConfig$default(IMroCartService iMroCartService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getScopeConfig");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iMroCartService.getScopeConfig(str);
    }

    static /* synthetic */ boolean isMultiCartEnabledForScope$default(IMroCartService iMroCartService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: isMultiCartEnabledForScope");
            return false;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        return iMroCartService.isMultiCartEnabledForScope(str);
    }

    void clearAll(String scope);

    void clearCart(@NotNull MroCartContext context);

    boolean clearSiblingRestaurantCartsForMro(@NotNull MroCartContext context, String parentRestaurantId);

    @NotNull
    List<MroCartEntry> getActiveCartEntries(String scope);

    @NotNull
    List<ICartService> getActiveCartServices(String scope);

    Map<String, String> getAdditionalContext(@NotNull MroCartContext context);

    MroCartEntry getCartLimitReplacementEntry(@NotNull MroCartContext context);

    @NotNull
    ICartService getCartService(@NotNull MroCartContext context);

    @NotNull
    MroCartScopeConfig getScopeConfig(@NotNull String scope);

    boolean isMultiCartEnabledForScope(String scope);

    void mergeAdditionalContext(@NotNull MroCartContext context, @NotNull Map<String, String> additionalContext);

    void removeAdditionalContextKeys(@NotNull MroCartContext context, @NotNull Set<String> keys);

    void setAdditionalContext(@NotNull MroCartContext context, Map<String, String> additionalContext);

    @NotNull
    io.reactivex.d<Unit> subscribeActiveCartChanges();
}
