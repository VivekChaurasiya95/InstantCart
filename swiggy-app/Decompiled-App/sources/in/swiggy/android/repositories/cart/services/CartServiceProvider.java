package in.swiggy.android.repositories.cart.services;

import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import in.juspay.hyper.constants.LogCategory;
import io.reactivex.internal.operators.flowable.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001aH\u0016¢\u0006\u0004\b \u0010\u001cJ\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0004\b#\u0010$J\u001b\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001a0!H\u0016¢\u0006\u0004\b%\u0010$J#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001a0!2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001a0!H\u0016¢\u0006\u0004\b(\u0010$J%\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010)2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\u001fJ\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00103\u001a\u00020,H\u0016¢\u0006\u0004\b4\u00105J%\u00107\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u000b2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u000200H\u0016¢\u0006\u0004\b:\u0010;J-\u0010=\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010)H\u0016¢\u0006\u0004\b=\u0010>J+\u0010?\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0)H\u0016¢\u0006\u0004\b?\u0010>J%\u0010B\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\"H\u0016¢\u0006\u0004\bH\u0010IJ\u0013\u0010K\u001a\u00020J*\u00020\u0006H\u0002¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010M¨\u0006N"}, d2 = {"Lin/swiggy/android/repositories/cart/services/CartServiceProvider;", "Lin/swiggy/android/repositories/cart/services/ICartServiceProvider;", "Lin/swiggy/android/repositories/cart/services/IMroCartService;", "mroCartService", "<init>", "(Lin/swiggy/android/repositories/cart/services/IMroCartService;)V", "Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;", LogCategory.CONTEXT, "Lin/swiggy/android/repositories/cart/services/ICartService;", "getCartService", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;)Lin/swiggy/android/repositories/cart/services/ICartService;", "", AuthorizationResponseParser.SCOPE, "Lin/swiggy/android/repositories/cart/services/MroCartScopeConfig;", "getScopeConfig", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroCartScopeConfig;", "", "isMultiCartEnabledForScope", "(Ljava/lang/String;)Z", "isMroCartSession", "Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "getCartLimitReplacementEntry", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;)Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "parentRestaurantId", "clearSiblingRestaurantCartsForMro", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;Ljava/lang/String;)Z", "", "getActiveCartServices", "()Ljava/util/List;", "getActiveCartEntries", "getActiveCartEntriesForScope", "(Ljava/lang/String;)Ljava/util/List;", "getAllActiveCartEntries", "Lio/reactivex/d;", "", "subscribeActiveCartServiceChanges", "()Lio/reactivex/d;", "subscribeActiveCartEntries", "subscribeActiveCartEntriesForScope", "(Ljava/lang/String;)Lio/reactivex/d;", "subscribeAllActiveCartEntries", "", "getAdditionalContext", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;)Ljava/util/Map;", "", "getSubscriptionPlanId", "(Ljava/lang/String;)I", "getSelectedRestaurantIds", "Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "getParentCartMetadata", "(Ljava/lang/String;)Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "subscriptionPlanId", "retainSubscriptionPlanId", "(Ljava/lang/String;I)V", "restaurantIds", "retainSelectedRestaurantIds", "(Ljava/lang/String;Ljava/util/List;)V", "metadata", "retainParentCartMetadata", "(Ljava/lang/String;Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;)V", "additionalContext", "setAdditionalContext", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;Ljava/util/Map;)V", "mergeAdditionalContext", "", UserMetadata.KEYDATA_FILENAME, "removeAdditionalContextKeys", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;Ljava/util/Set;)V", "clearFoodCart", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;)V", "clearAllFoodCarts", "(Ljava/lang/String;)V", "clearAllFoodCartsForAllScopes", "()V", "Lin/swiggy/android/repositories/cart/services/MroCartContext;", "toMroCartContext", "(Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;)Lin/swiggy/android/repositories/cart/services/MroCartContext;", "Lin/swiggy/android/repositories/cart/services/IMroCartService;", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartServiceProvider implements ICartServiceProvider {

    @NotNull
    private final IMroCartService mroCartService;

    public CartServiceProvider(@NotNull IMroCartService iMroCartService) {
        iMroCartService.getClass();
        this.mroCartService = iMroCartService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List subscribeActiveCartEntries$lambda$0(CartServiceProvider cartServiceProvider, Unit unit) {
        unit.getClass();
        return cartServiceProvider.getActiveCartEntries();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List subscribeActiveCartEntries$lambda$1(Function1 function1, Object obj) {
        obj.getClass();
        return (List) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List subscribeActiveCartEntriesForScope$lambda$0(CartServiceProvider cartServiceProvider, String str, Unit unit) {
        unit.getClass();
        return cartServiceProvider.getActiveCartEntriesForScope(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List subscribeActiveCartEntriesForScope$lambda$1(Function1 function1, Object obj) {
        obj.getClass();
        return (List) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List subscribeAllActiveCartEntries$lambda$0(CartServiceProvider cartServiceProvider, Unit unit) {
        unit.getClass();
        return cartServiceProvider.getAllActiveCartEntries();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List subscribeAllActiveCartEntries$lambda$1(Function1 function1, Object obj) {
        obj.getClass();
        return (List) function1.invoke(obj);
    }

    private final MroCartContext toMroCartContext(CartServiceProviderContext cartServiceProviderContext) {
        return new MroCartContext(cartServiceProviderContext.getRestaurantId(), cartServiceProviderContext.getScope());
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public void clearAllFoodCarts(@NotNull String scope) {
        scope.getClass();
        this.mroCartService.clearAllFoodCarts(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public void clearAllFoodCartsForAllScopes() {
        this.mroCartService.clearAllFoodCartsForAllScopes();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public void clearFoodCart(@NotNull CartServiceProviderContext context) {
        context.getClass();
        this.mroCartService.clearFoodCart(toMroCartContext(context));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public boolean clearSiblingRestaurantCartsForMro(@NotNull CartServiceProviderContext context, String parentRestaurantId) {
        context.getClass();
        return this.mroCartService.clearSiblingRestaurantCartsForMro(toMroCartContext(context), parentRestaurantId);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    @NotNull
    public List<MroCartEntry> getActiveCartEntries() {
        return IMroCartService.getActiveCartEntries$default(this.mroCartService, null, 1, null);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    @NotNull
    public List<MroCartEntry> getActiveCartEntriesForScope(@NotNull String scope) {
        scope.getClass();
        return this.mroCartService.getActiveCartEntries(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    @NotNull
    public List<ICartService> getActiveCartServices() {
        List<MroCartEntry> activeCartEntries = getActiveCartEntries();
        ArrayList arrayList = new ArrayList(b0.q(activeCartEntries, 10));
        Iterator<T> it = activeCartEntries.iterator();
        while (it.hasNext()) {
            arrayList.add(((MroCartEntry) it.next()).getCartService());
        }
        return arrayList;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public Map<String, String> getAdditionalContext(@NotNull CartServiceProviderContext context) {
        context.getClass();
        return this.mroCartService.getAdditionalContext(toMroCartContext(context));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    @NotNull
    public List<MroCartEntry> getAllActiveCartEntries() {
        return this.mroCartService.getActiveCartEntries(null);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public MroCartEntry getCartLimitReplacementEntry(@NotNull CartServiceProviderContext context) {
        context.getClass();
        return this.mroCartService.getCartLimitReplacementEntry(toMroCartContext(context));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    @NotNull
    public ICartService getCartService(@NotNull CartServiceProviderContext context) {
        context.getClass();
        return this.mroCartService.getCartService(toMroCartContext(context));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public MroParentCartMetadata getParentCartMetadata(@NotNull String scope) {
        scope.getClass();
        return this.mroCartService.getParentCartMetadata(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    @NotNull
    public MroCartScopeConfig getScopeConfig(@NotNull String scope) {
        scope.getClass();
        return this.mroCartService.getScopeConfig(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public List<String> getSelectedRestaurantIds(@NotNull String scope) {
        scope.getClass();
        return this.mroCartService.getSelectedRestaurantIds(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public int getSubscriptionPlanId(@NotNull String scope) {
        scope.getClass();
        return this.mroCartService.getSubscriptionPlanId(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public boolean isMroCartSession(@NotNull String scope) {
        scope.getClass();
        return this.mroCartService.isMroCartSession(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public boolean isMultiCartEnabledForScope(@NotNull String scope) {
        scope.getClass();
        return this.mroCartService.isMultiCartEnabledForScope(scope);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public void mergeAdditionalContext(@NotNull CartServiceProviderContext context, @NotNull Map<String, String> additionalContext) {
        context.getClass();
        additionalContext.getClass();
        this.mroCartService.mergeAdditionalContext(toMroCartContext(context), additionalContext);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public void removeAdditionalContextKeys(@NotNull CartServiceProviderContext context, @NotNull Set<String> keys) {
        context.getClass();
        keys.getClass();
        this.mroCartService.removeAdditionalContextKeys(toMroCartContext(context), keys);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public void retainParentCartMetadata(@NotNull String scope, @NotNull MroParentCartMetadata metadata) {
        scope.getClass();
        metadata.getClass();
        this.mroCartService.retainParentCartMetadata(scope, metadata);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public void retainSelectedRestaurantIds(@NotNull String scope, @NotNull List<String> restaurantIds) {
        scope.getClass();
        restaurantIds.getClass();
        this.mroCartService.retainSelectedRestaurantIds(scope, restaurantIds);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public void retainSubscriptionPlanId(@NotNull String scope, int subscriptionPlanId) {
        scope.getClass();
        this.mroCartService.retainSubscriptionPlanId(scope, subscriptionPlanId);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public void setAdditionalContext(@NotNull CartServiceProviderContext context, Map<String, String> additionalContext) {
        context.getClass();
        this.mroCartService.setAdditionalContext(toMroCartContext(context), additionalContext);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    @NotNull
    public io.reactivex.d<List<MroCartEntry>> subscribeActiveCartEntries() {
        io.reactivex.d<Unit> dVarSubscribeActiveCartChanges = this.mroCartService.subscribeActiveCartChanges();
        in.swiggy.android.payment.services.eligibility.a aVar = new in.swiggy.android.payment.services.eligibility.a(new d(this, 0), 15);
        dVarSubscribeActiveCartChanges.getClass();
        return new z(dVarSubscribeActiveCartChanges, aVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    @NotNull
    public io.reactivex.d<List<MroCartEntry>> subscribeActiveCartEntriesForScope(@NotNull String scope) {
        scope.getClass();
        io.reactivex.d<Unit> dVarSubscribeActiveCartChanges = this.mroCartService.subscribeActiveCartChanges();
        in.swiggy.android.payment.services.eligibility.a aVar = new in.swiggy.android.payment.services.eligibility.a(new in.swiggy.android.orderdetails.viewmodel.account.c(4, this, scope), 16);
        dVarSubscribeActiveCartChanges.getClass();
        return new z(dVarSubscribeActiveCartChanges, aVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    @NotNull
    public io.reactivex.d<Unit> subscribeActiveCartServiceChanges() {
        return this.mroCartService.subscribeActiveCartChanges();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    @NotNull
    public io.reactivex.d<List<MroCartEntry>> subscribeAllActiveCartEntries() {
        io.reactivex.d<Unit> dVarSubscribeActiveCartChanges = this.mroCartService.subscribeActiveCartChanges();
        in.swiggy.android.payment.services.eligibility.a aVar = new in.swiggy.android.payment.services.eligibility.a(new d(this, 1), 17);
        dVarSubscribeActiveCartChanges.getClass();
        return new z(dVarSubscribeActiveCartChanges, aVar);
    }
}
