package in.swiggy.android.repositories.cart.impl;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.cart.d;
import in.swiggy.android.tejas.oldapi.models.cart.d1;
import in.swiggy.android.tejas.oldapi.models.cart.f1;
import in.swiggy.android.tejas.oldapi.models.cart.i;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import in.swiggy.android.tejas.oldapi.network.responses.e0;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.q;
import in.swiggy.koordinates.core.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f62777m;

    public final d I0() {
        v0 v0Var;
        d dVar = new d();
        dVar.mRestaurantId = g0();
        dVar.mRestaurantName = f0();
        m0 m0Var = this.f62754a.p;
        dVar.date = m0Var == null ? 0L : m0Var.occasionDate;
        dVar.mCartItems = new ArrayList();
        dVar.mParentRestaurantId = E();
        m0 m0Var2 = this.f62754a.p;
        if (m0Var2 != null && m0Var2.isCafe) {
            dVar.mCartType = CartType.CAFE;
            dVar.corporatePasscode = m0Var2.corporatePasscode;
        }
        j jVar = (j) ((in.swiggy.koordinates.compass.impl.c) this.b).f85010f.getValue();
        e eVar = jVar.f84864a;
        Address address = this.f62754a.o;
        if (address != null) {
            dVar.mAddressId = address.getId();
        } else {
            q qVar = jVar.b;
            dVar.mAddressId = qVar instanceof l ? ((l) qVar).a() : "";
        }
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        if (d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d3 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            in.swiggy.android.tejas.oldapi.models.cart.e eVar2 = new in.swiggy.android.tejas.oldapi.models.cart.e();
            eVar2.a(Double.valueOf(eVar.f85061a));
            eVar2.b(Double.valueOf(d3));
            dVar.cartLatLng = eVar2;
        }
        Iterator<LinkedHashMap<String, MenuItemInCart>> it = this.f62754a.f62738a.values().iterator();
        while (it.hasNext()) {
            Iterator<MenuItemInCart> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                dVar.mCartItems.add(it2.next().g());
            }
        }
        Iterator<LinkedHashMap<String, ComboItemInCart>> it3 = this.f62754a.b.values().iterator();
        while (it3.hasNext()) {
            for (ComboItemInCart comboItemInCart : it3.next().values()) {
                for (MenuItemInCart menuItemInCart : comboItemInCart.getComboItems()) {
                    menuItemInCart.x(comboItemInCart.getQuantity());
                    dVar.mCartItems.add(menuItemInCart.g());
                }
            }
        }
        List<MenuItemInCart> list = this.f62754a.P;
        if (list != null && !list.isEmpty()) {
            Iterator<MenuItemInCart> it4 = this.f62754a.P.iterator();
            while (it4.hasNext()) {
                dVar.mCartItems.add(it4.next().g());
            }
        }
        Boolean bool = this.f62754a.F;
        if (bool != null) {
            dVar.deliveryTypeOptIn = bool.booleanValue();
        }
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        e0 e0Var = aVar.s;
        if (e0Var != null && (v0Var = e0Var.mReviewedCart) != null) {
            dVar.mCouponCode = v0Var.mCouponCode;
        }
        if (aVar.t != 0) {
            d1 d1Var = new d1();
            d1Var.b(Integer.valueOf(this.f62754a.t));
            d1Var.c();
            dVar.subscriptionCartItems.add(d1Var);
        }
        dVar.isSld = G() ? 1 : 0;
        long j2 = this.f62754a.u;
        if (j2 != 0) {
            dVar.removedSubscriptionPlanId.add(Long.valueOf(j2));
        }
        Boolean bool2 = this.f62754a.v;
        if (bool2 != null) {
            dVar.batchOptIn = bool2.booleanValue();
        }
        Boolean bool3 = this.f62754a.w;
        if (bool3 != null) {
            dVar.addressNudgeShown = bool3.booleanValue();
        }
        in.swiggy.android.repositories.cart.data.a aVar2 = this.f62754a;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = aVar2.x;
        if (bVar != null) {
            dVar.deTipDetails = bVar;
        }
        f1 f1Var = aVar2.y;
        if (f1Var != null) {
            dVar.userFlowInfo = f1Var;
        }
        List<String> list2 = aVar2.B;
        if (list2 != null) {
            dVar.selectedDeliveryInstructions = list2;
        }
        String str = aVar2.D;
        if (str != null && !str.isEmpty()) {
            dVar.slaOption = this.f62754a.D;
        }
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = this.f62754a.K;
        dVar.cartContext = cVar;
        if (cVar != null && cVar.getCartInitializationSource() != null && !this.f62754a.K.getCartInitializationSource().isEmpty()) {
            dVar.cartContext.h(this.f62754a.K.getCartInitializationSource());
        }
        in.swiggy.android.tejas.oldapi.models.cart.c cVar2 = this.f62754a.K;
        if (cVar2 != null && cVar2.getCartCategoryType() != null && !this.f62754a.K.getCartCategoryType().isEmpty()) {
            dVar.cartContext.g(this.f62754a.K.getCartCategoryType());
        }
        in.swiggy.android.tejas.oldapi.models.cart.c cVar3 = this.f62754a.K;
        if (cVar3 != null && cVar3.getRequestContexts() != null && !this.f62754a.K.getRequestContexts().isEmpty()) {
            dVar.cartContext.i(this.f62754a.K.getRequestContexts());
        }
        in.swiggy.android.tejas.oldapi.models.cart.c cVar4 = this.f62754a.K;
        if (cVar4 != null && cVar4.getAdditionalContext() != null && !this.f62754a.K.getAdditionalContext().isEmpty()) {
            dVar.cartContext.f(this.f62754a.K.getAdditionalContext());
        }
        in.swiggy.android.repositories.cart.data.a aVar3 = this.f62754a;
        Boolean bool4 = aVar3.L;
        if (bool4 != null) {
            dVar.isIncognitoCart = bool4;
        }
        String str2 = aVar3.M;
        if (str2 != null) {
            dVar.customerSelectedSlaOption = str2;
        }
        Map<String, String> map = aVar3.N;
        if (map != null) {
            dVar.cartSavedPreferences = map;
        }
        List<i> list3 = aVar3.O;
        if (list3 != null) {
            dVar.cartUpdateCouponRequest = list3;
        }
        if (com.bumptech.glide.d.e0(aVar3.T)) {
            dVar.pSegmentId = this.f62754a.T;
        } else {
            in.swiggy.android.repositories.interfaces.a aVar4 = this.f62777m;
            if (aVar4 != null) {
                dVar.pSegmentId = ((f) aVar4).C();
            }
        }
        List<MenuItemInCart> list4 = this.f62754a.Q;
        if (list4 != null && !list4.isEmpty()) {
            Iterator<MenuItemInCart> it5 = this.f62754a.Q.iterator();
            while (it5.hasNext()) {
                dVar.mCartItems.add(it5.next().g());
            }
        }
        in.swiggy.android.repositories.cart.data.a aVar5 = this.f62754a;
        Map<String, String> map2 = aVar5.V;
        if (map2 != null) {
            dVar.cartContinuityState = map2;
        }
        in.swiggy.android.tejas.oldapi.models.cart.a aVar6 = aVar5.W;
        if (aVar6 != null) {
            dVar.adsCartVoucherCrossSellWidget = aVar6;
        }
        return dVar;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final v0 j0() {
        e0 e0Var = this.f62754a.s;
        if (e0Var != null) {
            return e0Var.mReviewedCart;
        }
        return null;
    }
}
