package in.swiggy.android.docart.cart;

import android.os.Handler;
import android.os.Looper;
import androidx.concurrent.futures.q;
import androidx.databinding.ObservableBoolean;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dodigitalmenu.viewmodel.m;
import in.swiggy.android.dodigitalmenu.viewmodel.s;
import in.swiggy.android.repositories.cart.services.CartService;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineoutMenuCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.Instructions;
import in.swiggy.android.swiggylynx.plugin.dinersCart.g;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import io.reactivex.internal.operators.flowable.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements ICartService, in.swiggy.android.repositories.cart.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f45498a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ICartService f45502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f45503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f45504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f45505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f45506j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f45507k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f45508l;

    public d(g gVar, String str, String str2, String str3, String str4, ICartService iCartService, q qVar, m mVar, in.swiggy.android.repositories.interfaces.a aVar) {
        iCartService.getClass();
        this.f45498a = gVar;
        this.b = str;
        this.f45499c = str2;
        this.f45500d = str3;
        this.f45501e = str4;
        this.f45502f = iCartService;
        this.f45503g = qVar;
        this.f45504h = mVar;
        this.f45505i = aVar;
        this.f45506j = kotlinx.coroutines.sync.d.a();
        n.w(qVar, null, null, new DineoutCartService$1(this, null), 3);
        ((in.swiggy.android.docart.persistance.a) gVar).f45511d.put(str, new c(this, 0));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0016  */
    /* JADX WARN: Code duplicated, block: B:21:0x002b  */
    /* JADX WARN: Code duplicated, block: B:31:0x003f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0052  */
    public static final DineoutMenuCartData a(d dVar, LinkedHashMap linkedHashMap, List list, String str) {
        String str2;
        m mVar = dVar.f45504h;
        String str3 = mVar.b;
        if (str3 == null) {
            str3 = dVar.f45501e;
        } else {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 == null) {
                str3 = dVar.f45501e;
            }
        }
        String str4 = str3;
        String str5 = mVar.f46446c;
        if (str5 == null) {
            str5 = dVar.f45500d;
        } else {
            if (str5.length() <= 0) {
                str5 = null;
            }
            if (str5 == null) {
                str5 = dVar.f45500d;
            }
        }
        String str6 = str5;
        String str7 = mVar.f46445a;
        if (str7 == null) {
            str7 = dVar.f45499c;
        } else {
            if (str7.length() <= 0) {
                str7 = null;
            }
            if (str7 == null) {
                str7 = dVar.f45499c;
            }
        }
        String str8 = str7;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str.length() > 0 ? str : null;
            if (str2 == null) {
                str2 = "";
            }
        }
        return new DineoutMenuCartData(str8, dVar.b, (String) null, linkedHashMap, list, System.currentTimeMillis(), (Long) null, str4, (String) null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (String) null, str6, str2, 1860, (DefaultConstructorMarker) null);
    }

    public static MenuItemInCart b(MenuItemInCart menuItemInCart, MenuItem menuItem, int i2) {
        MenuItemInCart menuItemInCart2 = new MenuItemInCart();
        menuItemInCart2.v(menuItem);
        menuItemInCart2.y(menuItemInCart.mAddons);
        menuItemInCart2.z(menuItemInCart.mVariants);
        String strN = menuItemInCart.n();
        if (strN == null) {
            strN = "";
        }
        menuItemInCart2.w(strN);
        menuItemInCart2.x(i2);
        return menuItemInCart2;
    }

    public final boolean c() {
        m mVar = this.f45504h;
        Function0 function0 = mVar.f46447d;
        if (!(function0 != null ? ((Boolean) function0.invoke()).booleanValue() : true)) {
            return false;
        }
        if (!((f) this.f45505i).T()) {
            Function0 function1 = mVar.f46447d;
            if (!(function1 != null ? ((Boolean) function1.invoke()).booleanValue() : true)) {
                return false;
            }
        }
        return true;
    }

    public final void d() {
        try {
            ICartService iCartService = this.f45502f;
            if (iCartService != null) {
                in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = iCartService.getDineoutCart();
                a aVar = dineoutCart instanceof a ? (a) dineoutCart : null;
                if (aVar != null) {
                    HashMap map = aVar.f45493a;
                    Collection collectionValues = map.values();
                    collectionValues.getClass();
                    List listE0 = CollectionsKt.E0(collectionValues);
                    ArrayList arrayList = new ArrayList(b0.q(listE0, 10));
                    Iterator it = listE0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((DigitalMenuCartItem) it.next()).getMenuItemUuid());
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        aVar.h((String) it2.next());
                    }
                    map.clear();
                    aVar.b = 0;
                }
            }
            s sVar = this.f45504h.f46448e;
            if (sVar != null) {
                sVar.invoke(0);
            }
        } catch (Exception e2) {
            w.l("DineoutCartOpsWrapper", e2);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void decreaseQuantityForComboItem(MenuComboItem menuComboItem) {
        menuComboItem.getClass();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void decrementQuantityForMenuItem(MenuItem menuItem) {
        a aVarF;
        menuItem.getClass();
        if (c() && (aVarF = f()) != null) {
            int iE = aVarF.e(menuItem);
            if (iE <= 0) {
                MenuItemInCart menuItemInCart = new MenuItemInCart();
                menuItemInCart.v(menuItem);
                menuItemInCart.x(0);
                j(menuItemInCart);
                return;
            }
            MenuItemInCart menuItemInCart2 = new MenuItemInCart();
            menuItemInCart2.v(menuItem);
            menuItemInCart2.x(iE - 1);
            j(menuItemInCart2);
            k();
            h();
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void decrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        a aVarF;
        menuItemInCart.getClass();
        MenuItem menuItemM = menuItemInCart.m();
        if (menuItemM == null || (aVarF = f()) == null) {
            return;
        }
        ArrayList arrayListA = a.a(menuItemInCart);
        ArrayList arrayListB = a.b(menuItemM, menuItemInCart);
        String str = menuItemM.mId;
        if (str == null) {
            return;
        }
        DigitalMenuCartItem digitalMenuCartItem = (DigitalMenuCartItem) aVarF.f45493a.get(a.c(arrayListA, arrayListB, str));
        int quantity = (digitalMenuCartItem != null ? digitalMenuCartItem.getQuantity() : 0) - 1;
        j(b(menuItemInCart, menuItemM, quantity >= 0 ? quantity : 0));
        k();
        h();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002d A[Catch: Exception -> 0x0084, TryCatch #0 {Exception -> 0x0084, blocks: (B:3:0x0002, B:4:0x0013, B:6:0x0019, B:7:0x0027, B:10:0x002f, B:13:0x0036, B:14:0x0050, B:16:0x0056, B:18:0x0067, B:19:0x006b, B:20:0x006f, B:22:0x0075, B:9:0x002d), top: B:28:0x0002 }] */
    public final void e(List list) {
        Set setI0;
        if (list != null) {
            try {
                List list2 = list;
                ArrayList arrayList = new ArrayList(b0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((DigitalMenuCartItem) it.next()).getMenuItemUuid());
                }
                setI0 = CollectionsKt.I0(arrayList);
                if (setI0 == null) {
                    setI0 = EmptySet.f87282a;
                }
            } catch (Exception e2) {
                w.l("DineoutCartOpsWrapper", e2);
                return;
            }
        } else {
            setI0 = EmptySet.f87282a;
        }
        a aVarF = f();
        if (aVarF == null) {
            return;
        }
        Collection collectionValues = aVarF.f45493a.values();
        collectionValues.getClass();
        List listE0 = CollectionsKt.E0(collectionValues);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listE0) {
            if (!setI0.contains(((DigitalMenuCartItem) obj).getMenuItemUuid())) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            aVarF.h(((DigitalMenuCartItem) it2.next()).getMenuItemUuid());
        }
    }

    public final a f() {
        ICartService iCartService = this.f45502f;
        in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = iCartService != null ? iCartService.getDineoutCart() : null;
        if (dineoutCart instanceof a) {
            return (a) dineoutCart;
        }
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void flushMenuItemSubscriptions() {
        ICartService iCartService = this.f45502f;
        if (iCartService != null) {
            iCartService.flushMenuItemSubscriptions();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(ContinuationImpl continuationImpl) {
        DineoutCartService$loadFromDinersCartStorage$1 dineoutCartService$loadFromDinersCartStorage$1;
        if (continuationImpl instanceof DineoutCartService$loadFromDinersCartStorage$1) {
            dineoutCartService$loadFromDinersCartStorage$1 = (DineoutCartService$loadFromDinersCartStorage$1) continuationImpl;
            int i2 = dineoutCartService$loadFromDinersCartStorage$1.f45484c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dineoutCartService$loadFromDinersCartStorage$1.f45484c = i2 - Integer.MIN_VALUE;
            } else {
                dineoutCartService$loadFromDinersCartStorage$1 = new DineoutCartService$loadFromDinersCartStorage$1(this, continuationImpl);
            }
        } else {
            dineoutCartService$loadFromDinersCartStorage$1 = new DineoutCartService$loadFromDinersCartStorage$1(this, continuationImpl);
        }
        Object objB = dineoutCartService$loadFromDinersCartStorage$1.f45483a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dineoutCartService$loadFromDinersCartStorage$1.f45484c;
        if (i3 == 0) {
            l.b(objB);
            dineoutCartService$loadFromDinersCartStorage$1.f45484c = 1;
            objB = ((in.swiggy.android.docart.persistance.a) this.f45498a).b(this.b);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objB);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.commonsui.bindingadapters.b(13, this, objB instanceof DineoutMenuCartData ? (DineoutMenuCartData) objB : null), 200L);
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final in.swiggy.android.repositories.cart.interfaces.cart.a getCart() {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.f45502f.getCart();
        cart.getClass();
        return cart;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final CartType getCartType() {
        return CartType.REGULAR;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final List getComboItemsInCartForComboItem(MenuComboItem menuComboItem) {
        menuComboItem.getClass();
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final ObservableBoolean getCustomizationSheetDismissCallback() {
        ObservableBoolean customizationSheetDismissCallback;
        ICartService iCartService = this.f45502f;
        return (iCartService == null || (customizationSheetDismissCallback = iCartService.getCustomizationSheetDismissCallback()) == null) ? new ObservableBoolean(false) : customizationSheetDismissCallback;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final in.swiggy.android.repositories.cart.interfaces.cart.b getDineoutCart() {
        ICartService iCartService = this.f45502f;
        if (iCartService != null) {
            return iCartService.getDineoutCart();
        }
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final in.swiggy.android.repositories.cart.interfaces.cart.c getInstamartCart() {
        in.swiggy.android.repositories.cart.interfaces.cart.c instamartCart = this.f45502f.getInstamartCart();
        instamartCart.getClass();
        return instamartCart;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final Boolean getIsFromReorder() {
        return Boolean.FALSE;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final String getSuperInfoText() {
        return "";
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final String getSuperInterText() {
        return "";
    }

    public final void h() {
        n.w(this.f45503g, null, null, new DineoutCartService$saveToDinersCartStorage$1(this, null), 3);
    }

    public final void i() {
        if (this.f45507k) {
            return;
        }
        n.w(this.f45503g, null, null, new DineoutCartService$syncCartFromStorage$1(this, null), 3);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void increaseQuantityForComboItem(MenuComboItem menuComboItem) {
        menuComboItem.getClass();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void incrementQuantityForMenuItem(MenuItem menuItem) {
        a aVarF;
        menuItem.getClass();
        if (c() && (aVarF = f()) != null) {
            if (!menuItem.isFromMenuCrossSellSource) {
                ICartService iCartService = this.f45502f;
                CartService cartService = iCartService instanceof CartService ? (CartService) iCartService : null;
                if (cartService != null) {
                    cartService.notifyDineoutTriggerCrossSell(menuItem);
                }
            }
            int iE = aVarF.e(menuItem);
            MenuItemInCart menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(menuItem);
            menuItemInCart.x(iE + 1);
            j(menuItemInCart);
            k();
            h();
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void incrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        MenuItem menuItemM;
        a aVarF;
        menuItemInCart.getClass();
        if (!c() || (menuItemM = menuItemInCart.m()) == null || (aVarF = f()) == null) {
            return;
        }
        ArrayList arrayListA = a.a(menuItemInCart);
        ArrayList arrayListB = a.b(menuItemM, menuItemInCart);
        String str = menuItemM.mId;
        if (str == null) {
            return;
        }
        DigitalMenuCartItem digitalMenuCartItem = (DigitalMenuCartItem) aVarF.f45493a.get(a.c(arrayListA, arrayListB, str));
        j(b(menuItemInCart, menuItemM, (digitalMenuCartItem != null ? digitalMenuCartItem.getQuantity() : 0) + 1));
        k();
        h();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    public final void j(MenuItemInCart menuItemInCart) {
        a aVarF;
        MenuItem menuItemM;
        String str;
        Instructions instructions;
        MenuItem menuItemM2 = menuItemInCart.m();
        if (menuItemM2 == null) {
            return;
        }
        int iP = menuItemInCart.p();
        String str2 = menuItemM2.mId;
        if (str2 == null || (aVarF = f()) == null) {
            return;
        }
        DigitalMenuCartItem digitalMenuCartItem = null;
        Instructions instructions2 = null;
        digitalMenuCartItem = null;
        digitalMenuCartItem = null;
        String strC = a.c(f() != null ? a.a(menuItemInCart) : null, f() != null ? a.b(menuItemM2, menuItemInCart) : null, str2);
        if (iP <= 0) {
            aVarF.h(strC);
            return;
        }
        DigitalMenuCartItem digitalMenuCartItem2 = (DigitalMenuCartItem) aVarF.f45493a.get(strC);
        if (f() != null && (menuItemM = menuItemInCart.m()) != null && (str = menuItemM.mId) != null) {
            ArrayList arrayListA = a.a(menuItemInCart);
            ArrayList arrayListB = a.b(menuItemM, menuItemInCart);
            String strC2 = a.c(arrayListA, arrayListB, str);
            String strN = menuItemInCart.n();
            if (strN == null) {
                if (digitalMenuCartItem2 != null || (instructions = digitalMenuCartItem2.getInstructions()) == null) {
                    strN = null;
                } else {
                    strN = instructions.getSpecialInstructions();
                }
                if (strN == null) {
                    strN = "";
                }
            } else {
                if (strN.length() <= 0) {
                    strN = null;
                }
                if (strN == null) {
                    if (digitalMenuCartItem2 != null) {
                        strN = null;
                    } else {
                        strN = null;
                    }
                    if (strN == null) {
                        strN = "";
                    }
                }
            }
            if (strN.length() > 0) {
                instructions2 = new Instructions(strN);
            } else if (digitalMenuCartItem2 != null) {
                instructions2 = digitalMenuCartItem2.getInstructions();
            }
            digitalMenuCartItem = new DigitalMenuCartItem(str, strC2, arrayListA, arrayListB, menuItemInCart.p(), instructions2, menuItemM.mName);
        }
        if (digitalMenuCartItem != null) {
            aVarF.i(digitalMenuCartItem, menuItemM2);
        }
    }

    public final void k() {
        in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart;
        ICartService iCartService = this.f45502f;
        int i2 = (iCartService == null || (dineoutCart = iCartService.getDineoutCart()) == null) ? 0 : ((a) dineoutCart).b;
        s sVar = this.f45504h.f46448e;
        if (sVar != null) {
            sVar.invoke(Integer.valueOf(i2));
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void removeOnCartChangedListener(in.swiggy.android.repositories.cart.interfaces.a aVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void removeOnDineoutCartChangedListener(in.swiggy.android.repositories.cart.interfaces.d dVar) {
        ICartService iCartService;
        if (dVar == null || (iCartService = this.f45502f) == null) {
            return;
        }
        iCartService.removeOnDineoutCartChangedListener(dVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void removeOnIMCartChangedListener(in.swiggy.android.repositories.cart.interfaces.e eVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void reorderFromPreviousOrder(Order order) {
        order.getClass();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void reorderFromReorderItem(in.swiggy.android.tejas.commons.oldapi.models.reorder.a aVar) {
        aVar.getClass();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void save() {
        h();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void saveDineoutCart() {
        ICartService iCartService = this.f45502f;
        if (iCartService != null) {
            iCartService.saveDineoutCart();
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void saveIMCart() {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void setOnCartChangedListener(in.swiggy.android.repositories.cart.interfaces.a aVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void setOnDineoutCartChangedListener(in.swiggy.android.repositories.cart.interfaces.d dVar) {
        ICartService iCartService;
        if (dVar == null || (iCartService = this.f45502f) == null) {
            return;
        }
        iCartService.setOnDineoutCartChangedListener(dVar);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void setOnIMCartChangedListener(in.swiggy.android.repositories.cart.interfaces.e eVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void setSuperInfoText(String str) {
        str.getClass();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void setSuperInterText(String str) {
        str.getClass();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeCartSwitch() {
        int i2 = io.reactivex.d.f86431a;
        return p.b;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeComboItemChanged(String str) {
        int i2 = io.reactivex.d.f86431a;
        return p.b;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeDineoutItemChanged(String str) {
        str.getClass();
        io.reactivex.d dVarSubscribeDineoutItemChanged = this.f45502f.subscribeDineoutItemChanged(str);
        dVarSubscribeDineoutItemChanged.getClass();
        return dVarSubscribeDineoutItemChanged;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeFirstItemAdded() {
        io.reactivex.d dVarSubscribeFirstItemAdded;
        ICartService iCartService = this.f45502f;
        if (iCartService != null && (dVarSubscribeFirstItemAdded = iCartService.subscribeFirstItemAdded()) != null) {
            return dVarSubscribeFirstItemAdded;
        }
        int i2 = io.reactivex.d.f86431a;
        return p.b;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeInstamartItemChanged(String str) {
        int i2 = io.reactivex.d.f86431a;
        return p.b;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeMenuItemChanged(String str) {
        str.getClass();
        if (f() == null) {
            int i2 = io.reactivex.d.f86431a;
            return p.b;
        }
        io.reactivex.d dVarSubscribeDineoutItemChanged = this.f45502f.subscribeDineoutItemChanged(str);
        dVarSubscribeDineoutItemChanged.getClass();
        return dVarSubscribeDineoutItemChanged;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeToCartItemChanged() {
        io.reactivex.d dVarSubscribeToCartItemChanged;
        ICartService iCartService = this.f45502f;
        if (iCartService != null && (dVarSubscribeToCartItemChanged = iCartService.subscribeToCartItemChanged()) != null) {
            return dVarSubscribeToCartItemChanged;
        }
        int i2 = io.reactivex.d.f86431a;
        return p.b;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeToCurrentItem() {
        io.reactivex.d dVarSubscribeToCurrentItem;
        ICartService iCartService = this.f45502f;
        if (iCartService != null && (dVarSubscribeToCurrentItem = iCartService.subscribeToCurrentItem()) != null) {
            return dVarSubscribeToCurrentItem;
        }
        int i2 = io.reactivex.d.f86431a;
        return p.b;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.processors.c subscribeToFlushCart() {
        io.reactivex.processors.c cVarSubscribeToFlushCart;
        ICartService iCartService = this.f45502f;
        return (iCartService == null || (cVarSubscribeToFlushCart = iCartService.subscribeToFlushCart()) == null) ? new io.reactivex.processors.c() : cVarSubscribeToFlushCart;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final in.swiggy.android.repositories.cart.interfaces.cart.a switchCart(CartType cartType) {
        cartType.getClass();
        return this.f45502f.getCart();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final in.swiggy.android.repositories.cart.interfaces.cart.a switchToPreviousCart() {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.f45502f.getCart();
        cart.getClass();
        return cart;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void updateCartWithMenuComboItem(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2) {
        comboItemInCart.getClass();
        menuComboItem.getClass();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void updateComboItemInCart(ComboItemInCart comboItemInCart, int i2) {
        comboItemInCart.getClass();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void updateCompoundMenuItem(MenuItem menuItem, int i2, HashMap map, Map map2, String str, double d2) {
        menuItem.getClass();
        if (c()) {
            MenuItemInCart menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(menuItem);
            menuItemInCart.y(map);
            menuItemInCart.z(map2);
            if (str == null) {
                str = "";
            }
            menuItemInCart.w(str);
            menuItemInCart.x(i2);
            menuItemInCart.u(d2);
            if (!menuItem.isFromMenuCrossSellSource) {
                ICartService iCartService = this.f45502f;
                CartService cartService = iCartService instanceof CartService ? (CartService) iCartService : null;
                if (cartService != null) {
                    cartService.notifyDineoutTriggerCrossSell(menuItem);
                }
            }
            j(menuItemInCart);
            k();
            if (this.f45508l) {
                return;
            }
            h();
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void wipe() {
        d();
        ICartService iCartService = this.f45502f;
        if (iCartService != null) {
            iCartService.wipeDineoutCart();
        }
        n.w(this.f45503g, null, null, new DineoutCartService$wipe$1(this, null), 3);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void wipeDineoutCart() {
        ICartService iCartService = this.f45502f;
        if (iCartService != null) {
            iCartService.wipeDineoutCart();
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void wipeIMCart() {
    }
}
