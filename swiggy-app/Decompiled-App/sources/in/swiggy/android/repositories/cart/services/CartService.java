package in.swiggy.android.repositories.cart.services;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.referral.y;
import in.swiggy.android.repositories.cart.interfaces.ICartValidator$CartValidationFailType;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItem;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuVariation;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartItem;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.internal.operators.flowable.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class CartService implements ICartService, in.swiggy.android.repositories.cart.interfaces.b {
    public static final String SUPER_KEY = "free_super_delivery_breakup";
    protected static final String TAG = "CartService";
    protected in.swiggy.android.repositories.cart.impl.a cart;
    private transient List<in.swiggy.android.repositories.cart.interfaces.a> cartChangedListenersList;
    protected in.swiggy.android.repositories.cart.a cartIOService;
    private transient io.reactivex.processors.c cartItemCountChangedSubject;
    private io.reactivex.disposables.a cartSubscriptions;
    private transient io.reactivex.processors.c cartSwitchSubject;
    protected CartType cartType;
    private transient Map<String, io.reactivex.processors.c> changedComboSubjects;
    private transient Map<String, io.reactivex.processors.c> changedDineoutSubjects;
    private transient io.reactivex.processors.c changedInstamartCart;
    private transient Map<String, io.reactivex.processors.c> changedInstamartSubjects;
    private transient ConcurrentMap<String, io.reactivex.processors.c> changedSubjects;
    protected transient io.reactivex.processors.c currentMenuItemChange;
    ObservableBoolean customizationSheetDismissState;
    protected in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart;
    private transient List<in.swiggy.android.repositories.cart.interfaces.d> dineoutCartChangeListenerList;
    protected in.swiggy.android.repositories.cart.b dineoutCartIOService;
    private transient io.reactivex.processors.c firstItemAddedSubject;
    protected in.swiggy.android.repositories.cart.c imCartIOService;
    protected in.swiggy.android.repositories.cart.impl.b instamartCart;
    private transient List<in.swiggy.android.repositories.cart.interfaces.e> instamartCartChangeListenerList;
    protected in.swiggy.koordinates.compass.core.b locationContext;
    protected CartType previousCartType;
    protected SharedPreferences sharedPreferences;
    private transient io.reactivex.processors.c subscribeToFlushCart;
    private String superInfoText;
    private String superInterText;

    public CartService(in.swiggy.android.repositories.cart.a aVar, in.swiggy.android.repositories.cart.c cVar, in.swiggy.android.repositories.cart.b bVar, SharedPreferences sharedPreferences, boolean z) {
        CartType cartType = CartType.REGULAR;
        this.previousCartType = cartType;
        this.cartType = cartType;
        this.cartSubscriptions = new io.reactivex.disposables.a();
        this.changedSubjects = new ConcurrentHashMap();
        this.changedComboSubjects = new HashMap();
        this.cartChangedListenersList = new ArrayList();
        this.firstItemAddedSubject = new io.reactivex.processors.c();
        this.cartItemCountChangedSubject = new io.reactivex.processors.c();
        this.currentMenuItemChange = new io.reactivex.processors.c();
        this.cartSwitchSubject = new io.reactivex.processors.c();
        this.subscribeToFlushCart = new io.reactivex.processors.c();
        this.instamartCartChangeListenerList = new ArrayList();
        this.changedInstamartSubjects = new HashMap();
        this.changedInstamartCart = new io.reactivex.processors.c();
        this.dineoutCartChangeListenerList = new ArrayList();
        this.changedDineoutSubjects = new HashMap();
        this.customizationSheetDismissState = new ObservableBoolean(false);
        this.cartIOService = aVar;
        this.imCartIOService = cVar;
        this.dineoutCartIOService = bVar;
        this.sharedPreferences = sharedPreferences;
        if (z) {
            internalCartSwitch(cartType, true);
            return;
        }
        this.cart = (in.swiggy.android.repositories.cart.impl.a) aVar.getCart(cartType);
        setInstaMartObj();
        subscribeListenersToCart();
    }

    private void createDineoutCartObj() {
        in.swiggy.android.repositories.cart.b bVar = this.dineoutCartIOService;
        if (bVar != null) {
            in.swiggy.android.docart.cart.b bVar2 = (in.swiggy.android.docart.cart.b) bVar;
            if (bVar2.b == null) {
                bVar2.b = new in.swiggy.android.docart.cart.a();
            }
            this.dineoutCart = bVar2.b;
        }
    }

    private void createInstaMartObj() {
        in.swiggy.android.repositories.cart.impl.b bVar = (in.swiggy.android.repositories.cart.impl.b) this.imCartIOService.getIMCart();
        this.instamartCart = bVar;
        if (bVar == null) {
            setInstaMartObj();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$incrementInstamartItemInCart$6(MartMenuItem martMenuItem, MartMenuVariation martMenuVariation) {
        in.swiggy.android.repositories.cart.impl.b bVar = this.instamartCart;
        bVar.getClass();
        martMenuItem.getClass();
        martMenuVariation.getClass();
        bVar.f62767d = martMenuItem.getStoreInfo().getStoreDetails().getImageId();
        bVar.f62768e = martMenuItem.getStoreInfo().getStoreDetails().getId();
        LocalInstamartItem localInstamartItem = bVar.f62765a.containsKey(martMenuVariation.getId()) ? (LocalInstamartItem) p0.d(bVar.f62765a, martMenuVariation.getId()) : null;
        LocalInstamartItem localInstamartItemJ = in.swiggy.android.nux.fragments.b.J(martMenuItem, martMenuVariation, (localInstamartItem != null ? localInstamartItem.getQuantity() : 0) + 1);
        bVar.f62765a.put(localInstamartItemJ.getItemId(), localInstamartItemJ);
        bVar.a("incrementInstamartItemInCart");
        bVar.c();
        bVar.f62775l.onNext(localInstamartItemJ);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$internalCartSwitch$1(CartType cartType, boolean z) {
        this.cart = (in.swiggy.android.repositories.cart.impl.a) this.cartIOService.getCart(this.cartType);
        this.cartSwitchSubject.onNext(cartType);
        if (z) {
            createInstaMartObj();
            createDineoutCartObj();
        }
        subscribeListenersToCart();
        notifyCartChangedListeners();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$subscribeListenersToCart$2(MenuItemInCart menuItemInCart) throws Exception {
        if (menuItemInCart == null || menuItemInCart.m() == null || !this.changedSubjects.containsKey(menuItemInCart.m().mId)) {
            return;
        }
        this.changedSubjects.get(menuItemInCart.m().mId).onNext(menuItemInCart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$subscribeListenersToCart$3(Throwable th) throws Exception {
        w.l(TAG, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$subscribeListenersToCart$4(Integer num) throws Exception {
        notifyItemCountChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$subscribeListenersToCart$5(Unit unit) throws Exception {
        notifyIMCartChangedListeners();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static io.reactivex.processors.c lambda$subscribeMenuItemChanged$0(String str) {
        return new io.reactivex.processors.c();
    }

    private void notifyCartChangedListeners() {
        if (this.cartChangedListenersList != null) {
            ArrayList arrayList = new ArrayList(this.cartChangedListenersList);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                in.swiggy.android.repositories.cart.interfaces.a aVar = (in.swiggy.android.repositories.cart.interfaces.a) arrayList.get(i2);
                if (aVar != null) {
                    aVar.onCartChanged();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDineoutCartChangedListeners() {
        if (this.dineoutCartChangeListenerList != null) {
            for (int i2 = 0; i2 < this.dineoutCartChangeListenerList.size(); i2++) {
                ((e0) this.dineoutCartChangeListenerList.get(i2)).G4();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyIMCartChangedListeners() {
        if (this.instamartCartChangeListenerList != null) {
            for (int i2 = 0; i2 < this.instamartCartChangeListenerList.size(); i2++) {
                ((in.swiggy.android.feature.search.instamart.h) this.instamartCartChangeListenerList.get(i2)).f();
            }
        }
    }

    private void notifyItemCountChanged() {
        if (this.cart.isEmpty() || this.cart.w0()) {
            removeCartFromReorder();
        }
        this.cartItemCountChangedSubject.onNext(Integer.valueOf(getCart().S()));
        notifyCartChangedListeners();
    }

    private void removeCartFromReorder() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null || !sharedPreferences.contains("CART_FROM_REORDER")) {
            return;
        }
        androidx.compose.ui.unit.a.s(this.sharedPreferences, "CART_FROM_REORDER");
    }

    private void setInstaMartObj() {
        this.instamartCart = new in.swiggy.android.repositories.cart.impl.b();
    }

    private void subscribeToDineoutCart() {
        io.reactivex.processors.c cVar;
        in.swiggy.android.repositories.cart.interfaces.cart.b bVar = this.dineoutCart;
        if (bVar == null || (cVar = ((in.swiggy.android.docart.cart.a) bVar).f45494c) == null) {
            return;
        }
        io.reactivex.disposables.a aVar = this.cartSubscriptions;
        a0 a0VarI = cVar.j().i(io.reactivex.android.schedulers.b.a());
        io.reactivex.subscribers.b bVar2 = new io.reactivex.subscribers.b() { // from class: in.swiggy.android.repositories.cart.services.CartService.5
            @Override // org.reactivestreams.b
            public void onComplete() {
            }

            @Override // org.reactivestreams.b
            public void onError(Throwable th) {
                w.l(CartService.TAG, th);
            }

            @Override // org.reactivestreams.b
            public void onNext(MenuItemInCart menuItemInCart) {
                if (menuItemInCart == null || menuItemInCart.m() == null) {
                    return;
                }
                String str = menuItemInCart.m().mId;
                if (CartService.this.changedDineoutSubjects != null && str != null && CartService.this.changedDineoutSubjects.containsKey(str)) {
                    ((io.reactivex.processors.c) CartService.this.changedDineoutSubjects.get(str)).onNext(menuItemInCart);
                }
                CartService.this.notifyDineoutCartChangedListeners();
            }
        };
        a0VarI.a(bVar2);
        aVar.b(bVar2);
    }

    public void cancelCurrentCartSubscriptions() {
        if (this.cart == null) {
            return;
        }
        this.cartSubscriptions.e();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public void decreaseQuantityForComboItem(MenuComboItem menuComboItem) {
        this.cart.decreaseQuantityForComboItem(menuComboItem);
    }

    public void decrementInstamartItemInCart(@NotNull MartMenuItem martMenuItem, @NotNull MartMenuVariation martMenuVariation) {
        in.swiggy.android.repositories.cart.impl.b bVar = this.instamartCart;
        bVar.getClass();
        martMenuItem.getClass();
        martMenuVariation.getClass();
        LocalInstamartItem localInstamartItem = bVar.f62765a.containsKey(martMenuVariation.getId()) ? (LocalInstamartItem) p0.d(bVar.f62765a, martMenuVariation.getId()) : null;
        int quantity = localInstamartItem != null ? localInstamartItem.getQuantity() : 0;
        LocalInstamartItem localInstamartItemJ = in.swiggy.android.nux.fragments.b.J(martMenuItem, martMenuVariation, quantity - 1);
        if (quantity > 1) {
            bVar.f62765a.put(localInstamartItemJ.getItemId(), localInstamartItemJ);
        } else if (quantity == 1) {
            bVar.f62765a.remove(localInstamartItemJ.getItemId());
        }
        bVar.c();
        bVar.f62775l.onNext(localInstamartItemJ);
    }

    public void decrementQuantityForMenuItem(MenuItem menuItem) {
        this.cart.decrementQuantityForMenuItem(menuItem);
    }

    public void decrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        this.cart.decrementQuantityForMenuItemFromCart(menuItemInCart);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void flushMenuItemSubscriptions() {
        ConcurrentMap<String, io.reactivex.processors.c> concurrentMap = this.changedSubjects;
        if (concurrentMap == null) {
            return;
        }
        Iterator<Map.Entry<String, io.reactivex.processors.c>> it = concurrentMap.entrySet().iterator();
        while (it.hasNext()) {
            if (!it.next().getValue().s()) {
                it.remove();
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public in.swiggy.android.repositories.cart.interfaces.cart.a getCart() {
        return this.cart;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public CartType getCartType() {
        CartType cartType = this.cartType;
        return cartType == null ? CartType.REGULAR : cartType;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public List<ComboItemInCart> getComboItemsInCartForComboItem(MenuComboItem menuComboItem) {
        return this.cart.getComboItemsInCartForComboItem(menuComboItem);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public ObservableBoolean getCustomizationSheetDismissCallback() {
        return this.customizationSheetDismissState;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public in.swiggy.android.repositories.cart.interfaces.cart.b getDineoutCart() {
        if (this.dineoutCart == null && this.dineoutCartIOService != null) {
            createDineoutCartObj();
        }
        return this.dineoutCart;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public in.swiggy.android.repositories.cart.interfaces.cart.c getInstamartCart() {
        return this.instamartCart;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public Boolean getIsFromReorder() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        return sharedPreferences != null ? Boolean.valueOf(sharedPreferences.getBoolean("CART_FROM_REORDER", false)) : Boolean.FALSE;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public String getSuperInfoText() {
        return this.superInfoText;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public String getSuperInterText() {
        return this.superInterText;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public void increaseQuantityForComboItem(MenuComboItem menuComboItem) {
        this.cart.increaseQuantityForComboItem(menuComboItem);
    }

    public void incrementInstamartItemInCart(@NonNull MartMenuItem martMenuItem, @NonNull MartMenuVariation martMenuVariation, @NonNull Function1<? super ICartValidator$CartValidationFailType, Unit> function1) {
        new InstamartCartValidator(this.instamartCart, martMenuItem.getStoreInfo().getStoreDetails(), martMenuVariation, new y(2, this, martMenuItem, martMenuVariation), function1).validate();
    }

    public void incrementQuantityForMenuItem(MenuItem menuItem) {
        this.cart.incrementQuantityForMenuItem(menuItem);
    }

    public void incrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        this.cart.incrementQuantityForMenuItemFromCart(menuItemInCart);
    }

    public synchronized void initializeCartIfNeeded() {
        if (this.cart == null) {
            this.cart = (in.swiggy.android.repositories.cart.impl.a) this.cartIOService.getCart(getCartType());
        }
    }

    public void internalCartSwitch(CartType cartType, boolean z) {
        cancelCurrentCartSubscriptions();
        this.previousCartType = this.cartType;
        this.cartType = cartType;
        Executors.newSingleThreadExecutor().execute(new com.moengage.pushamp.internal.b(this, cartType, z, 2));
        if (z) {
            return;
        }
        if (this.instamartCart == null) {
            setInstaMartObj();
        }
        if (this.dineoutCart != null || this.dineoutCartIOService == null) {
            return;
        }
        createDineoutCartObj();
    }

    public void notifyDineoutTriggerCrossSell(MenuItem menuItem) {
        if (menuItem == null || this.dineoutCartChangeListenerList == null) {
            return;
        }
        for (int i2 = 0; i2 < this.dineoutCartChangeListenerList.size(); i2++) {
            ((e0) this.dineoutCartChangeListenerList.get(i2)).I4(menuItem);
        }
    }

    public void removeComboItemInCart(ComboItemInCart comboItemInCart) {
        this.cart.A0(comboItemInCart);
    }

    public void removeItemFromCart(MenuItem menuItem) {
        this.cart.C0(menuItem);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void removeOnCartChangedListener(in.swiggy.android.repositories.cart.interfaces.a aVar) {
        this.cartChangedListenersList.remove(aVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void removeOnDineoutCartChangedListener(in.swiggy.android.repositories.cart.interfaces.d dVar) {
        this.dineoutCartChangeListenerList.remove(dVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void removeOnIMCartChangedListener(in.swiggy.android.repositories.cart.interfaces.e eVar) {
        this.instamartCartChangeListenerList.remove(eVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void reorderFromPreviousOrder(Order order) {
        if (this.cartType != CartType.REGULAR) {
            return;
        }
        List<OrderItem> list = order.mOrderItems;
        wipe();
        String strC = order.c();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = getCart();
        String str = order.mRestaurantId;
        String str2 = order.mRestaurantName;
        String str3 = order.mRestaurantArea;
        String str4 = order.mRestaurantCoverImageId;
        boolean zE = order.e();
        if (strC == null) {
            strC = "";
        }
        cart.h(m0.e(str, str2, str3, str4, zE, false, 0L, false, strC));
        for (int i2 = 0; i2 < list.size(); i2++) {
            OrderItem orderItem = list.get(i2);
            this.cart.H0(orderItem.b(), orderItem.mQuantity, orderItem.a(), orderItem.c());
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void reorderFromReorderItem(in.swiggy.android.tejas.commons.oldapi.models.reorder.a aVar) {
        if (this.cartType != CartType.REGULAR) {
            return;
        }
        List listB = aVar.getRestaurantItemList();
        wipe();
        if (aVar.getRestaurant() == null || listB == null || listB.isEmpty()) {
            return;
        }
        in.swiggy.android.tejas.commons.oldapi.models.reorder.c cVarA = aVar.getRestaurant();
        getCart().h(m0.e(cVarA.getId(), cVarA.getName(), cVarA.getRestaurantArea(), aVar.getRestaurant().getCloudinaryImageId(), aVar.c(), false, 0L, false, ""));
        for (int i2 = 0; i2 < listB.size(); i2++) {
            in.swiggy.android.tejas.commons.oldapi.models.reorder.b bVar = (in.swiggy.android.tejas.commons.oldapi.models.reorder.b) listB.get(i2);
            this.cart.H0(bVar.b(), bVar.getQuantity().intValue(), bVar.a(), bVar.d());
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void save() {
        this.cartIOService.save(this.cartType);
    }

    public void saveDefaultCart() {
        this.cartIOService.save(CartType.REGULAR);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void saveDineoutCart() {
        in.swiggy.android.repositories.cart.b bVar = this.dineoutCartIOService;
        if (bVar != null) {
            bVar.getClass();
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void saveIMCart() {
        this.imCartIOService.saveIMCart();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void setOnCartChangedListener(in.swiggy.android.repositories.cart.interfaces.a aVar) {
        if (this.cartChangedListenersList.contains(aVar)) {
            return;
        }
        this.cartChangedListenersList.add(aVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void setOnDineoutCartChangedListener(in.swiggy.android.repositories.cart.interfaces.d dVar) {
        if (this.dineoutCartChangeListenerList.contains(dVar)) {
            return;
        }
        this.dineoutCartChangeListenerList.add(dVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void setOnIMCartChangedListener(in.swiggy.android.repositories.cart.interfaces.e eVar) {
        if (this.instamartCartChangeListenerList.contains(eVar)) {
            return;
        }
        this.instamartCartChangeListenerList.add(eVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void setSuperInfoText(String str) {
        this.superInfoText = str;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void setSuperInterText(String str) {
        this.superInterText = str;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public io.reactivex.d<CartType> subscribeCartSwitch() {
        io.reactivex.processors.c cVar = this.cartSwitchSubject;
        cVar.getClass();
        return new k(cVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public io.reactivex.d<ComboItemInCart> subscribeComboItemChanged(String str) {
        if (this.changedComboSubjects == null) {
            this.changedComboSubjects = new HashMap();
        }
        if (!this.changedComboSubjects.containsKey(str)) {
            this.changedComboSubjects.put(str, new io.reactivex.processors.c());
        }
        return this.changedComboSubjects.get(str);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public io.reactivex.d<MenuItemInCart> subscribeDineoutItemChanged(String str) {
        if (this.changedDineoutSubjects == null) {
            this.changedDineoutSubjects = new HashMap();
        }
        if (!this.changedDineoutSubjects.containsKey(str)) {
            this.changedDineoutSubjects.put(str, new io.reactivex.processors.c());
        }
        return this.changedDineoutSubjects.get(str);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public io.reactivex.d<MenuItemInCart> subscribeFirstItemAdded() {
        return this.firstItemAddedSubject;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public io.reactivex.d<LocalInstamartItem> subscribeInstamartItemChanged(String str) {
        if (this.changedInstamartSubjects == null) {
            this.changedInstamartSubjects = new HashMap();
        }
        if (!this.changedInstamartSubjects.containsKey(str)) {
            this.changedInstamartSubjects.put(str, new io.reactivex.processors.c());
        }
        return this.changedInstamartSubjects.get(str);
    }

    public void subscribeListenersToCart() {
        io.reactivex.disposables.a aVar = this.cartSubscriptions;
        in.swiggy.android.repositories.cart.impl.a aVar2 = this.cart;
        if (aVar2.f62759g == null) {
            aVar2.f62759g = new io.reactivex.processors.c();
        }
        a0 a0VarI = aVar2.f62759g.j().i(io.reactivex.android.schedulers.b.a());
        io.reactivex.subscribers.b bVar = new io.reactivex.subscribers.b() { // from class: in.swiggy.android.repositories.cart.services.CartService.1
            @Override // org.reactivestreams.b
            public void onComplete() {
            }

            @Override // org.reactivestreams.b
            public void onError(Throwable th) {
                w.l(CartService.TAG, th);
            }

            @Override // org.reactivestreams.b
            public void onNext(MenuItemInCart menuItemInCart) {
                if (menuItemInCart == null || menuItemInCart.m() == null || !CartService.this.changedSubjects.containsKey(menuItemInCart.m().mId)) {
                    return;
                }
                ((io.reactivex.processors.c) CartService.this.changedSubjects.get(menuItemInCart.m().mId)).onNext(menuItemInCart);
                CartService.this.currentMenuItemChange.onNext(menuItemInCart);
            }
        };
        a0VarI.a(bVar);
        aVar.b(bVar);
        io.reactivex.disposables.a aVar3 = this.cartSubscriptions;
        in.swiggy.android.repositories.cart.impl.a aVar4 = this.cart;
        if (aVar4.f62761i == null) {
            aVar4.f62761i = new io.reactivex.processors.c();
        }
        a0 a0VarI2 = aVar4.f62761i.i(io.reactivex.android.schedulers.b.a());
        io.reactivex.subscribers.b bVar2 = new io.reactivex.subscribers.b() { // from class: in.swiggy.android.repositories.cart.services.CartService.2
            @Override // org.reactivestreams.b
            public void onComplete() {
            }

            @Override // org.reactivestreams.b
            public void onError(Throwable th) {
            }

            @Override // org.reactivestreams.b
            public void onNext(MenuItemInCart menuItemInCart) {
                CartService.this.firstItemAddedSubject.onNext(menuItemInCart);
            }
        };
        a0VarI2.a(bVar2);
        aVar3.b(bVar2);
        io.reactivex.disposables.a aVar5 = this.cartSubscriptions;
        in.swiggy.android.repositories.cart.impl.a aVar6 = this.cart;
        if (aVar6.f62760h == null) {
            aVar6.f62760h = new io.reactivex.processors.c();
        }
        a0 a0VarI3 = aVar6.f62760h.j().i(io.reactivex.android.schedulers.b.a());
        io.reactivex.subscribers.b bVar3 = new io.reactivex.subscribers.b() { // from class: in.swiggy.android.repositories.cart.services.CartService.3
            @Override // org.reactivestreams.b
            public void onComplete() {
            }

            @Override // org.reactivestreams.b
            public void onError(Throwable th) {
            }

            @Override // org.reactivestreams.b
            public void onNext(ComboItemInCart comboItemInCart) {
                if (comboItemInCart == null || comboItemInCart.getComboId() == null || !CartService.this.changedComboSubjects.containsKey(comboItemInCart.getComboId())) {
                    return;
                }
                ((io.reactivex.processors.c) CartService.this.changedComboSubjects.get(comboItemInCart.getComboId())).onNext(comboItemInCart);
            }
        };
        a0VarI3.a(bVar3);
        aVar5.b(bVar3);
        io.reactivex.disposables.a aVar7 = this.cartSubscriptions;
        in.swiggy.android.repositories.cart.impl.a aVar8 = this.cart;
        if (aVar8.f62763k == null) {
            aVar8.f62763k = new io.reactivex.processors.c();
        }
        final int i2 = 0;
        aVar7.b(aVar8.f62763k.j().i(io.reactivex.android.schedulers.b.a()).l(new io.reactivex.functions.b(this) { // from class: in.swiggy.android.repositories.cart.services.b
            public final /* synthetic */ CartService b;

            {
                this.b = this;
            }

            @Override // io.reactivex.functions.b
            public final void accept(Object obj) throws Exception {
                int i3 = i2;
                CartService cartService = this.b;
                switch (i3) {
                    case 0:
                        cartService.lambda$subscribeListenersToCart$2((MenuItemInCart) obj);
                        break;
                    case 1:
                        cartService.lambda$subscribeListenersToCart$4((Integer) obj);
                        break;
                    default:
                        cartService.lambda$subscribeListenersToCart$5((Unit) obj);
                        break;
                }
            }
        }, new com.google.gson.internal.c(16)));
        final int i3 = 1;
        this.cartSubscriptions.b(this.cart.f62762j.j().i(io.reactivex.android.schedulers.b.a()).k(new io.reactivex.functions.b(this) { // from class: in.swiggy.android.repositories.cart.services.b
            public final /* synthetic */ CartService b;

            {
                this.b = this;
            }

            @Override // io.reactivex.functions.b
            public final void accept(Object obj) throws Exception {
                int i4 = i3;
                CartService cartService = this.b;
                switch (i4) {
                    case 0:
                        cartService.lambda$subscribeListenersToCart$2((MenuItemInCart) obj);
                        break;
                    case 1:
                        cartService.lambda$subscribeListenersToCart$4((Integer) obj);
                        break;
                    default:
                        cartService.lambda$subscribeListenersToCart$5((Unit) obj);
                        break;
                }
            }
        }));
        final int i4 = 2;
        this.cartSubscriptions.b(this.instamartCart.f62776m.j().i(io.reactivex.android.schedulers.b.a()).k(new io.reactivex.functions.b(this) { // from class: in.swiggy.android.repositories.cart.services.b
            public final /* synthetic */ CartService b;

            {
                this.b = this;
            }

            @Override // io.reactivex.functions.b
            public final void accept(Object obj) throws Exception {
                int i5 = i4;
                CartService cartService = this.b;
                switch (i5) {
                    case 0:
                        cartService.lambda$subscribeListenersToCart$2((MenuItemInCart) obj);
                        break;
                    case 1:
                        cartService.lambda$subscribeListenersToCart$4((Integer) obj);
                        break;
                    default:
                        cartService.lambda$subscribeListenersToCart$5((Unit) obj);
                        break;
                }
            }
        }));
        io.reactivex.disposables.a aVar9 = this.cartSubscriptions;
        a0 a0VarI4 = this.instamartCart.f62775l.j().i(io.reactivex.android.schedulers.b.a());
        io.reactivex.subscribers.b bVar4 = new io.reactivex.subscribers.b() { // from class: in.swiggy.android.repositories.cart.services.CartService.4
            @Override // org.reactivestreams.b
            public void onComplete() {
            }

            @Override // org.reactivestreams.b
            public void onError(Throwable th) {
                w.l(CartService.TAG, th);
            }

            @Override // org.reactivestreams.b
            public void onNext(LocalInstamartItem localInstamartItem) {
                if (localInstamartItem == null || !CartService.this.changedInstamartSubjects.containsKey(localInstamartItem.getItemId())) {
                    return;
                }
                ((io.reactivex.processors.c) CartService.this.changedInstamartSubjects.get(localInstamartItem.getItemId())).onNext(localInstamartItem);
                CartService.this.notifyIMCartChangedListeners();
            }
        };
        a0VarI4.a(bVar4);
        aVar9.b(bVar4);
        if (this.dineoutCart != null) {
            subscribeToDineoutCart();
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public io.reactivex.d<MenuItemInCart> subscribeMenuItemChanged(String str) {
        if (this.changedSubjects == null) {
            synchronized (this) {
                try {
                    if (this.changedSubjects == null) {
                        this.changedSubjects = new ConcurrentHashMap();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.changedSubjects.computeIfAbsent(str, new Function() { // from class: in.swiggy.android.repositories.cart.services.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CartService.lambda$subscribeMenuItemChanged$0((String) obj);
            }
        });
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public io.reactivex.d<Integer> subscribeToCartItemChanged() {
        return this.cartItemCountChangedSubject;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public io.reactivex.d<MenuItemInCart> subscribeToCurrentItem() {
        if (this.currentMenuItemChange == null) {
            this.currentMenuItemChange = new io.reactivex.processors.c();
        }
        return this.currentMenuItemChange;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public io.reactivex.processors.c subscribeToFlushCart() {
        return this.subscribeToFlushCart;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public in.swiggy.android.repositories.cart.interfaces.cart.a switchCart(CartType cartType) {
        if (this.cartType == cartType) {
            return this.cart;
        }
        removeCartFromReorder();
        internalCartSwitch(cartType, false);
        return this.cart;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public in.swiggy.android.repositories.cart.interfaces.cart.a switchToPreviousCart() {
        return switchCart(this.previousCartType);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public void updateCartWithMenuComboItem(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2) {
        this.cart.updateCartWithMenuComboItem(comboItemInCart, menuComboItem, i2);
    }

    public void updateCartWithMenuItem(MenuItem menuItem, int i2) {
        this.cart.G0(menuItem, i2);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public void updateComboItemInCart(ComboItemInCart comboItemInCart, int i2) {
        this.cart.updateComboItemInCart(comboItemInCart, i2);
    }

    public void updateCompoundMenuItem(MenuItem menuItem, int i2, HashMap<String, List<Addon>> map, Map<String, Variation> map2, String str, double d2) {
        this.cart.updateCompoundMenuItem(menuItem, i2, map, map2, str, d2);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void wipe() {
        in.swiggy.android.repositories.cart.impl.a aVar = this.cart;
        aVar.E0();
        aVar.f62755c = "";
        aVar.f62756d = null;
        aVar.f62757e = null;
        aVar.f62758f = null;
        aVar.l0(Boolean.valueOf(com.facebook.appevents.f.b));
        this.cartIOService.wipe(this.cartType);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void wipeDineoutCart() {
        in.swiggy.android.repositories.cart.interfaces.cart.b bVar = this.dineoutCart;
        if (bVar != null) {
            in.swiggy.android.docart.cart.a aVar = (in.swiggy.android.docart.cart.a) bVar;
            aVar.f45493a.clear();
            aVar.b = 0;
        }
        in.swiggy.android.repositories.cart.b bVar2 = this.dineoutCartIOService;
        if (bVar2 != null) {
            in.swiggy.android.docart.cart.b bVar3 = (in.swiggy.android.docart.cart.b) bVar2;
            in.swiggy.android.docart.cart.a aVar2 = bVar3.b;
            if (aVar2 != null) {
                aVar2.f45493a.clear();
                aVar2.b = 0;
            }
            ((in.swiggy.android.docart.persistance.a) bVar3.f45496a).a("DIGITAL_MENU");
        }
        Map<String, io.reactivex.processors.c> map = this.changedDineoutSubjects;
        if (map != null) {
            map.clear();
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public void wipeIMCart() {
        this.instamartCart.d();
        this.imCartIOService.wipeIMCart();
    }

    public void removeItemFromCart(MenuItemInCart menuItemInCart) {
        this.cart.D0(menuItemInCart);
    }

    public CartService(in.swiggy.android.repositories.cart.a aVar, in.swiggy.android.repositories.cart.c cVar, in.swiggy.android.repositories.cart.b bVar, SharedPreferences sharedPreferences) {
        this(aVar, cVar, bVar, sharedPreferences, true);
    }

    public CartService(in.swiggy.android.repositories.cart.a aVar, in.swiggy.android.repositories.cart.c cVar, SharedPreferences sharedPreferences) {
        this(aVar, cVar, null, sharedPreferences);
    }
}
