package in.swiggy.android.dagger;

import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroCartScopeConfig;
import in.swiggy.android.repositories.cart.services.MroParentCartMetadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class s9 implements ICartServiceProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMroCartService f40298a;
    public final c b;

    public s9(IMroCartService iMroCartService, c cVar) {
        iMroCartService.getClass();
        cVar.getClass();
        this.f40298a = iMroCartService;
        this.b = cVar;
    }

    public static MroCartContext a(c cVar, CartServiceProviderContext cartServiceProviderContext) {
        CartServiceProviderContext cartServiceProviderContextA = ((a) cVar).a(cartServiceProviderContext);
        return new MroCartContext(cartServiceProviderContextA.getRestaurantId(), cartServiceProviderContextA.getScope());
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final void clearAllFoodCarts(String str) {
        str.getClass();
        this.f40298a.clearAllFoodCarts(((a) this.b).b(str));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final void clearAllFoodCartsForAllScopes() {
        this.f40298a.clearAllFoodCartsForAllScopes();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final void clearFoodCart(CartServiceProviderContext cartServiceProviderContext) {
        cartServiceProviderContext.getClass();
        this.f40298a.clearFoodCart(a(this.b, cartServiceProviderContext));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final boolean clearSiblingRestaurantCartsForMro(CartServiceProviderContext cartServiceProviderContext, String str) {
        cartServiceProviderContext.getClass();
        return this.f40298a.clearSiblingRestaurantCartsForMro(a(this.b, cartServiceProviderContext), str);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final List getActiveCartEntries() {
        return this.f40298a.getActiveCartEntries(((a) this.b).b(CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final List getActiveCartEntriesForScope(String str) {
        str.getClass();
        return this.f40298a.getActiveCartEntries(((a) this.b).b(str));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final List getActiveCartServices() {
        List activeCartEntries = getActiveCartEntries();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(activeCartEntries, 10));
        Iterator it = activeCartEntries.iterator();
        while (it.hasNext()) {
            arrayList.add(((MroCartEntry) it.next()).getCartService());
        }
        return arrayList;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final Map getAdditionalContext(CartServiceProviderContext cartServiceProviderContext) {
        cartServiceProviderContext.getClass();
        return this.f40298a.getAdditionalContext(a(this.b, cartServiceProviderContext));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final List getAllActiveCartEntries() {
        return this.f40298a.getActiveCartEntries(null);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final MroCartEntry getCartLimitReplacementEntry(CartServiceProviderContext cartServiceProviderContext) {
        cartServiceProviderContext.getClass();
        return this.f40298a.getCartLimitReplacementEntry(a(this.b, cartServiceProviderContext));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final ICartService getCartService(CartServiceProviderContext cartServiceProviderContext) {
        cartServiceProviderContext.getClass();
        return CartServiceProviderExtensionsKt.getCartService(this.f40298a, ((a) this.b).a(cartServiceProviderContext));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final MroParentCartMetadata getParentCartMetadata(String str) {
        str.getClass();
        return this.f40298a.getParentCartMetadata(((a) this.b).b(str));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final MroCartScopeConfig getScopeConfig(String str) {
        str.getClass();
        return this.f40298a.getScopeConfig(((a) this.b).b(str));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final List getSelectedRestaurantIds(String str) {
        str.getClass();
        return this.f40298a.getSelectedRestaurantIds(((a) this.b).b(str));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final int getSubscriptionPlanId(String str) {
        str.getClass();
        return this.f40298a.getSubscriptionPlanId(((a) this.b).b(str));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final boolean isMroCartSession(String str) {
        str.getClass();
        return this.f40298a.isMroCartSession(((a) this.b).b(str));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final boolean isMultiCartEnabledForScope(String str) {
        str.getClass();
        return this.f40298a.isMultiCartEnabledForScope(((a) this.b).b(str));
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final void mergeAdditionalContext(CartServiceProviderContext cartServiceProviderContext, Map map) {
        cartServiceProviderContext.getClass();
        map.getClass();
        this.f40298a.mergeAdditionalContext(a(this.b, cartServiceProviderContext), map);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final void removeAdditionalContextKeys(CartServiceProviderContext cartServiceProviderContext, Set set) {
        cartServiceProviderContext.getClass();
        set.getClass();
        this.f40298a.removeAdditionalContextKeys(a(this.b, cartServiceProviderContext), set);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final void retainParentCartMetadata(String str, MroParentCartMetadata mroParentCartMetadata) {
        str.getClass();
        mroParentCartMetadata.getClass();
        this.f40298a.retainParentCartMetadata(((a) this.b).b(str), mroParentCartMetadata);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final void retainSelectedRestaurantIds(String str, List list) {
        str.getClass();
        list.getClass();
        this.f40298a.retainSelectedRestaurantIds(((a) this.b).b(str), list);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final void retainSubscriptionPlanId(String str, int i2) {
        str.getClass();
        this.f40298a.retainSubscriptionPlanId(((a) this.b).b(str), i2);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final void setAdditionalContext(CartServiceProviderContext cartServiceProviderContext, Map map) {
        cartServiceProviderContext.getClass();
        this.f40298a.setAdditionalContext(a(this.b, cartServiceProviderContext), map);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final io.reactivex.d subscribeActiveCartEntries() {
        io.reactivex.d<Unit> dVarSubscribeActiveCartChanges = this.f40298a.subscribeActiveCartChanges();
        androidx.activity.f0 f0Var = new androidx.activity.f0(new r9(this, 0), 24);
        dVarSubscribeActiveCartChanges.getClass();
        return new io.reactivex.internal.operators.flowable.z(dVarSubscribeActiveCartChanges, f0Var);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final io.reactivex.d subscribeActiveCartEntriesForScope(String str) {
        str.getClass();
        io.reactivex.d<Unit> dVarSubscribeActiveCartChanges = this.f40298a.subscribeActiveCartChanges();
        in.swiggy.android.commonsui.utils.dls.f fVar = new in.swiggy.android.commonsui.utils.dls.f(new in.swiggy.android.compose.search.result.l0(24, this, str), 12);
        dVarSubscribeActiveCartChanges.getClass();
        return new io.reactivex.internal.operators.flowable.z(dVarSubscribeActiveCartChanges, fVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final io.reactivex.d subscribeActiveCartServiceChanges() {
        return this.f40298a.subscribeActiveCartChanges();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartServiceProvider
    public final io.reactivex.d subscribeAllActiveCartEntries() {
        io.reactivex.d<Unit> dVarSubscribeActiveCartChanges = this.f40298a.subscribeActiveCartChanges();
        androidx.activity.f0 f0Var = new androidx.activity.f0(new r9(this, 1), 25);
        dVarSubscribeActiveCartChanges.getClass();
        return new io.reactivex.internal.operators.flowable.z(dVarSubscribeActiveCartChanges, f0Var);
    }
}
