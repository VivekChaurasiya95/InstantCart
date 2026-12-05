package in.swiggy.android.repositories.cart.services;

import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010H&¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001a\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u001d\u0010\nJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0018H&¢\u0006\u0004\b \u0010!¨\u0006\"À\u0006\u0003"}, d2 = {"Lin/swiggy/android/repositories/cart/services/ICartOperationsService;", "Lin/swiggy/android/repositories/cart/services/IInstamartCartOperationsService;", "Lin/swiggy/android/repositories/cart/services/MroCartContext;", LogCategory.CONTEXT, "", "clearFoodCart", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)V", "", AuthorizationResponseParser.SCOPE, "clearAllFoodCarts", "(Ljava/lang/String;)V", "clearAllFoodCartsForAllScopes", "()V", "clearDineoutCart", "saveAllFoodCartsForAllScopes", "runCartMigrationIfNeeded", "Lio/reactivex/d;", "subscribeFoodCartFlushes", "()Lio/reactivex/d;", "Lin/swiggy/android/repositories/cart/services/MroFirstItemAddedEvent;", "subscribeFirstFoodItemAdded", "Lin/swiggy/android/tejas/feature/address/model/Address;", "address", "", "Lin/swiggy/android/repositories/cart/services/ICartService;", "excludedCartServices", "syncDeliveryAddressToRemainingCarts", "(Lin/swiggy/android/tejas/feature/address/model/Address;Ljava/util/Set;)V", "currentAddressId", "clearStaleFoodCartDeliveryAddress", "cartServiceToLaunch", "", "copyToDefaultCartService", "(Lin/swiggy/android/repositories/cart/services/ICartService;)Z", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ICartOperationsService extends IInstamartCartOperationsService {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void clearAllFoodCarts$default(ICartOperationsService iCartOperationsService, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: clearAllFoodCarts");
            return;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        iCartOperationsService.clearAllFoodCarts(str);
    }

    void clearAllFoodCarts(@NotNull String scope);

    void clearAllFoodCartsForAllScopes();

    void clearDineoutCart();

    void clearFoodCart(@NotNull MroCartContext context);

    void clearStaleFoodCartDeliveryAddress(String currentAddressId);

    boolean copyToDefaultCartService(@NotNull ICartService cartServiceToLaunch);

    void runCartMigrationIfNeeded();

    void saveAllFoodCartsForAllScopes();

    @NotNull
    io.reactivex.d<MroFirstItemAddedEvent> subscribeFirstFoodItemAdded();

    @NotNull
    io.reactivex.d<Unit> subscribeFoodCartFlushes();

    void syncDeliveryAddressToRemainingCarts(Address address, @NotNull Set<? extends ICartService> excludedCartServices);
}
