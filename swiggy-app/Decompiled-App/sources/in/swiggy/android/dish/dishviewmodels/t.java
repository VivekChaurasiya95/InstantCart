package in.swiggy.android.dish.dishviewmodels;

import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43685a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ t(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f43685a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0330  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a() {
        Integer position;
        String clickObjectName;
        String screenName;
        Restaurant restaurant;
        Integer position2;
        Integer position3;
        int i2 = this.f43685a;
        int iIntValue = 9999;
        String str = "-add";
        String strConcat = "click-item-add-ad";
        boolean z = false;
         = 0;
        ?? r7 = 0;
         = 0;
        ?? r8 = 0;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                u uVar = (u) aVar;
                AnalyticsData analyticsDataL = uVar.l();
                if (analyticsDataL != null && (position = analyticsDataL.getPosition()) != null) {
                    iIntValue = position.intValue();
                }
                v vVar = uVar.f43689g;
                in.swiggy.android.dish.impl.c cVar = vVar.f43704j;
                if (cVar != null && cVar.f43728a) {
                    cVar.a();
                    return;
                } else {
                    vVar.b().c(uVar.f43692j, uVar.o);
                    uVar.Y3(iIntValue, "-add");
                    return;
                }
            case 1:
                i0 i0Var = (i0) aVar;
                AnalyticsData analyticsData = i0Var.f43569c;
                Integer position4 = analyticsData != null ? analyticsData.getPosition() : null;
                Restaurant restaurant2 = i0Var.b;
                restaurant2.getClass();
                i0Var.m("click-item-add", position4, androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(h0.T(restaurant2) || restaurant2.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a())), null);
                i0.a(i0Var);
                return;
            case 2:
                in.swiggy.android.dish.pdp.viewmodels.h hVar = (in.swiggy.android.dish.pdp.viewmodels.h) aVar;
                in.swiggy.android.dish.impl.a aVar2 = hVar.D;
                MenuItem menuItem = hVar.f43766g;
                if (menuItem != null && menuItem.mIsMealItem) {
                    strConcat = "click-meal-item-add";
                } else if (((in.swiggy.android.dependencyconfig.d) hVar.R3()).a() == AppType.Toing) {
                    Restaurant restaurant3 = hVar.f43767h;
                    String str2 = restaurant3 != null ? restaurant3.adTrackingID : null;
                    if (str2 == null || str2.length() == 0) {
                        strConcat = "click-item-add";
                    }
                } else {
                    AnalyticsData analyticsData2 = hVar.X;
                    if (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) {
                        clickObjectName = "";
                    }
                    List listC = kotlin.collections.z.c("guided-shopping-item-detail");
                    AnalyticsData analyticsData3 = hVar.X;
                    if (analyticsData3 != null && (screenName = analyticsData3.getScreenName()) != null) {
                        if ((listC.contains(screenName) && (restaurant = hVar.f43767h) != null && restaurant.isPromoted) || hVar.Z) {
                            str = "-add-ad";
                        } else {
                            IFeatureFlags iFeatureFlagsW3 = hVar.W3();
                            Restaurant restaurant4 = hVar.f43767h;
                            String str3 = restaurant4 != null ? restaurant4.adTrackingID : null;
                            if (com.facebook.appevents.j.O(iFeatureFlagsW3.getValue("fmp_rdg_collection_ads"), false) && str3 != null && !StringsKt.T(str3)) {
                                str = "-add-ad";
                            }
                        }
                    }
                    strConcat = clickObjectName.concat(str);
                }
                aVar2.f43725a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.dishkit.s.f43895a));
                AnalyticsData analyticsData4 = hVar.X;
                if (analyticsData4 != null && (position2 = analyticsData4.getPosition()) != null) {
                    iIntValue = position2.intValue();
                }
                hVar.g4(iIntValue, strConcat);
                Restaurant restaurant5 = hVar.f43767h;
                MenuItem menuItem2 = hVar.f43766g;
                if (restaurant5 == null || menuItem2 == null) {
                    return;
                }
                aVar2.c(menuItem2, restaurant5);
                return;
            case 3:
                in.swiggy.android.feature.menuv2.viewmodel.f fVar = (in.swiggy.android.feature.menuv2.viewmodel.f) aVar;
                AnalyticsData analyticsData5 = fVar.R;
                if (analyticsData5 != null && (position3 = analyticsData5.getPosition()) != null) {
                    iIntValue = position3.intValue();
                }
                fVar.r4(iIntValue, "-add");
                fVar.F.b.j(fVar.P, fVar.Q, MenuItem.NON_VEG);
                return;
            case 4:
                in.swiggy.android.itemcollection.quicks.viewmodel.d dVar = (in.swiggy.android.itemcollection.quicks.viewmodel.d) aVar;
                in.swiggy.android.itemcollection.quicks.analytics.a aVar3 = dVar.f55350j;
                MenuItem menuItem3 = dVar.f55345e;
                int i3 = dVar.f55347g;
                in.swiggy.dls.componentkit.menuitem.i0 i0Var2 = (in.swiggy.dls.componentkit.menuitem.i0) dVar.x.b;
                aVar3.e(i3, i0Var2 != null ? i0Var2.f81074a : 0, dVar.f55346f, menuItem3, dVar.f55344d, dVar.f55348h, dVar.f55349i, dVar.o);
                in.swiggy.android.dish.impl.a aVar4 = dVar.v;
                if (aVar4 != null) {
                    aVar4.c(dVar.f55345e, dVar.f55344d);
                    return;
                } else {
                    Intrinsics.l("dishClickNavigationService");
                    throw null;
                }
            case 5:
                in.swiggy.android.restaurantlistingpage.repeatitems.g gVar = (in.swiggy.android.restaurantlistingpage.repeatitems.g) aVar;
                AnalyticsData analyticsData6 = gVar.b;
                gVar.i(analyticsData6 != null ? analyticsData6.getPosition() : null, "click-item-add");
                in.swiggy.android.cartkit.interfaces.a aVar5 = gVar.s;
                if (aVar5 != null) {
                    aVar5.j(gVar.f62874a.getMenuItem(), gVar.C, MenuItem.NON_VEG);
                    return;
                } else {
                    Intrinsics.l("cartCommunicationService");
                    throw null;
                }
            case 6:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.i iVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.i) aVar;
                int i4 = iVar.f78028k;
                in.swiggy.android.cartkit.interfaces.a aVar6 = iVar.f78022e;
                Restaurant restaurant6 = iVar.b;
                ListingMenuItem listingMenuItem = iVar.f78019a;
                ICartService iCartService = iVar.w;
                ?? r12 = false;
                for (MenuItemInCart menuItemInCart : iCartService.getCart().B()) {
                    if (menuItemInCart != null && menuItemInCart.m() != null && menuItemInCart.m().B()) {
                        r12 = true;
                    }
                }
                if (r12 != false && !listingMenuItem.getMenuItem().B()) {
                    r8 = 1;
                }
                if (!iVar.d().isEmpty() && r8 != 0) {
                    if (aVar6 != null) {
                        aVar6.v(Boolean.valueOf(iCartService.getCart().U(restaurant6.mId)), listingMenuItem.getMenuItem(), restaurant6);
                        return;
                    }
                    return;
                }
                iVar.o(iVar.k() ? "click-item-add-ad" : iVar.q, iVar.f78026i, String.valueOf(iVar.f78025h), String.valueOf(i4));
                iVar.W = true;
                if (aVar6 != null) {
                    aVar6.j(listingMenuItem.getMenuItem(), restaurant6, MenuItem.NON_VEG);
                }
                if (iCartService.getCart().U(restaurant6.mId) || listingMenuItem.getMenuItem().y() || i4 < 1) {
                    return;
                }
                if (i4 == 1) {
                    iVar.m();
                    return;
                }
                in.swiggy.android.analytics.gtm.c cVarQ = iVar.t.q("affordable-meals", "impression-item-added", defpackage.w.m(restaurant6.mId, "~", listingMenuItem.getMenuItem().mId), APIConstants.AUTH_OUTSIDE_PAYU, iVar.f(APIConstants.AUTH_OUTSIDE_PAYU, null, String.valueOf(i4)));
                cVarQ.getClass();
                iVar.t.a(cVarQ);
                return;
            case 7:
                in.swiggy.android.widget.rxcards.viewmodels.rig.c cVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rig.c) aVar;
                cVar2.f(cVar2.f78048c.getPosition(), "click-item-add");
                in.swiggy.android.cartkit.interfaces.a aVar7 = cVar2.f78051f;
                if (aVar7 != null) {
                    aVar7.j(cVar2.f78047a.getMenuItem(), cVar2.b, MenuItem.NON_VEG);
                    return;
                }
                return;
            case 8:
                in.swiggy.android.widget.rxcards.viewmodels.rig.i iVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rig.i) aVar;
                iVar2.b(iVar2.f78062c.getPosition(), iVar2.A ? "click-item-add-ad" : "click-item-add");
                in.swiggy.android.cartkit.interfaces.a aVar8 = iVar2.f78065f;
                if (aVar8 != null) {
                    aVar8.j(iVar2.f78061a.getMenuItem(), iVar2.b, MenuItem.NON_VEG);
                    return;
                }
                return;
            case 9:
                in.swiggy.android.widget.rxcards.viewmodels.rig.m mVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.m) aVar;
                ListingMenuItem listingMenuItem2 = mVar.f78074a;
                mVar.f(mVar.f78075c.getPosition(), mVar.A ? "click-item-add-ad" : "click-item-add");
                in.swiggy.android.cartkit.interfaces.a aVar9 = mVar.f78077e;
                if (aVar9 != null) {
                    aVar9.j(listingMenuItem2.getMenuItem(), mVar.b, listingMenuItem2.getMenuItem().r());
                    return;
                }
                return;
            case 10:
                in.swiggy.android.widget.rxcards.viewmodels.rig.p pVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.p) aVar;
                ListingMenuItem listingMenuItem3 = pVar.f78088a;
                strConcat = pVar.B ? "click-item-add-ad" : "click-item-add";
                AnalyticsData analyticsData7 = pVar.f78089c;
                pVar.i(analyticsData7 != null ? analyticsData7.getPosition() : null, strConcat);
                in.swiggy.android.cartkit.interfaces.a aVar10 = pVar.f78091e;
                if (aVar10 != null) {
                    aVar10.j(listingMenuItem3.getMenuItem(), pVar.b, listingMenuItem3.getMenuItem().r());
                    return;
                }
                return;
            case 11:
                in.swiggy.android.widgetitem.dishfirst.h hVar2 = (in.swiggy.android.widgetitem.dishfirst.h) aVar;
                hVar2.V0("click-item-add", hVar2.n, hVar2.f79457i);
                hVar2.D = true;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarF0 = hVar2.F0();
                ListingMenuItem listingMenuItem4 = hVar2.f79450a;
                int iC0 = aVarF0.c0(listingMenuItem4.getMenuItem());
                int iS = hVar2.F0().S();
                in.swiggy.android.cartkit.interfaces.a aVar11 = hVar2.f79453e;
                if (aVar11 != null) {
                    aVar11.A(listingMenuItem4.getMenuItem(), hVar2.b, MenuItem.NON_VEG, new in.swiggy.android.widgetitem.dishfirst.g(hVar2, iC0, iS, z ? 1 : 0));
                    return;
                }
                return;
            default:
                in.swiggy.android.widgetitem.dishfirst.o oVar = (in.swiggy.android.widgetitem.dishfirst.o) aVar;
                in.swiggy.android.mvvm.viewmodels.j jVar = oVar.T1;
                Restaurant restaurant7 = oVar.U;
                MenuItem menuItem4 = oVar.T;
                ?? r5 = false;
                for (MenuItemInCart menuItemInCart2 : oVar.U0().getCart().B()) {
                    if (menuItemInCart2 != null && menuItemInCart2.m() != null && menuItemInCart2.m().B()) {
                        r5 = true;
                    }
                }
                if (r5 != false && !menuItem4.B()) {
                    r7 = 1;
                }
                if (!oVar.T0().isEmpty() && r7 != 0) {
                    in.swiggy.android.cartkit.interfaces.a aVar12 = oVar.f79498f;
                    if (aVar12 != null) {
                        aVar12.v(Boolean.valueOf(oVar.U0().getCart().U(restaurant7.mId)), menuItem4, restaurant7);
                        return;
                    }
                    return;
                }
                in.swiggy.android.widgetitem.dishfirst.o.I0(oVar, "click-item-add", oVar.r, oVar.q);
                oVar.O = true;
                oVar.U0().getCustomizationSheetDismissCallback().y3(jVar);
                oVar.U0().getCustomizationSheetDismissCallback().z(jVar);
                in.swiggy.android.widgetitem.dishfirst.o.F0(oVar);
                return;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b() {
        String clickObjectName;
        int i2 = this.f43685a;
        String strConcat = "click-item-decrement";
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                u uVar = (u) aVar;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarR3 = uVar.R3();
                MenuItem menuItem = uVar.f43692j;
                int iC0 = aVarR3.c0(menuItem) - 1;
                v vVar = uVar.f43689g;
                in.swiggy.android.dish.impl.c cVar = vVar.f43704j;
                if (cVar != null && cVar.f43728a) {
                    cVar.a();
                    return;
                } else {
                    vVar.b().a(menuItem, uVar.o);
                    uVar.Y3(iC0, "-decrement");
                    return;
                }
            case 1:
                i0 i0Var = (i0) aVar;
                Restaurant restaurant = i0Var.b;
                in.swiggy.dls.componentkit.menuitem.i0 i0Var2 = (in.swiggy.dls.componentkit.menuitem.i0) i0Var.P.b;
                Integer numValueOf = i0Var2 != null ? Integer.valueOf(i0Var2.f81074a - 1) : null;
                restaurant.getClass();
                i0Var.m("click-item-decrement", numValueOf, androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a())), null);
                i0Var.f43571e.e(i0Var.f43568a, restaurant, MenuItem.NON_VEG);
                return;
            case 2:
                in.swiggy.android.dish.pdp.viewmodels.h hVar = (in.swiggy.android.dish.pdp.viewmodels.h) aVar;
                in.swiggy.android.dish.impl.a aVar2 = hVar.D;
                MenuItem menuItem2 = hVar.f43766g;
                if (menuItem2 != null && menuItem2.mIsMealItem) {
                    strConcat = "click-meal-item-decrement";
                } else if (((in.swiggy.android.dependencyconfig.d) hVar.R3()).a() != AppType.Toing) {
                    AnalyticsData analyticsData = hVar.X;
                    if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                        clickObjectName = "";
                    }
                    strConcat = clickObjectName.concat("-decrement");
                }
                aVar2.f43725a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.dishkit.s.f43895a));
                hVar.g4(hVar.Y3() - 1, strConcat);
                Restaurant restaurant2 = hVar.f43767h;
                MenuItem menuItem3 = hVar.f43766g;
                if (restaurant2 == null || menuItem3 == null) {
                    return;
                }
                aVar2.a(menuItem3, restaurant2);
                return;
            case 3:
                in.swiggy.android.feature.menuv2.viewmodel.f fVar = (in.swiggy.android.feature.menuv2.viewmodel.f) aVar;
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = fVar.q4().getCart();
                fVar.r4((cart != null ? cart.c0(fVar.P) : 0) - 1, "-decrement");
                fVar.F.b.e(fVar.P, fVar.Q, MenuItem.NON_VEG);
                return;
            case 4:
                in.swiggy.android.itemcollection.quicks.viewmodel.d dVar = (in.swiggy.android.itemcollection.quicks.viewmodel.d) aVar;
                in.swiggy.android.itemcollection.quicks.analytics.a aVar3 = dVar.f55350j;
                MenuItem menuItem4 = dVar.f55345e;
                in.swiggy.dls.componentkit.menuitem.i0 i0Var3 = (in.swiggy.dls.componentkit.menuitem.i0) dVar.x.b;
                aVar3.d(i0Var3 != null ? i0Var3.f81074a : 0, dVar.f55346f, dVar.f55347g, menuItem4, dVar.f55344d, dVar.f55348h, dVar.f55349i, dVar.o);
                in.swiggy.android.dish.impl.a aVar4 = dVar.v;
                if (aVar4 != null) {
                    aVar4.a(dVar.f55345e, dVar.f55344d);
                    return;
                } else {
                    Intrinsics.l("dishClickNavigationService");
                    throw null;
                }
            case 5:
                in.swiggy.android.restaurantlistingpage.repeatitems.g gVar = (in.swiggy.android.restaurantlistingpage.repeatitems.g) aVar;
                Integer num = (Integer) gVar.F.b;
                gVar.i(num != null ? Integer.valueOf(num.intValue() - 1) : null, "click-item-decrement");
                in.swiggy.android.cartkit.interfaces.a aVar5 = gVar.s;
                if (aVar5 != null) {
                    aVar5.e(gVar.f62874a.getMenuItem(), gVar.C, MenuItem.NON_VEG);
                    return;
                } else {
                    Intrinsics.l("cartCommunicationService");
                    throw null;
                }
            case 6:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.i iVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.i) aVar;
                iVar.o("click-item-decrement", iVar.f78026i, String.valueOf(iVar.f78025h), String.valueOf(iVar.f78028k));
                iVar.W = true;
                in.swiggy.android.cartkit.interfaces.a aVar6 = iVar.f78022e;
                if (aVar6 != null) {
                    aVar6.e(iVar.f78019a.getMenuItem(), iVar.b, MenuItem.NON_VEG);
                    return;
                }
                return;
            case 7:
                in.swiggy.android.widget.rxcards.viewmodels.rig.c cVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rig.c) aVar;
                Integer num2 = (Integer) cVar2.z.b;
                cVar2.f(num2 != null ? Integer.valueOf(num2.intValue() - 1) : null, "click-item-decrement");
                in.swiggy.android.cartkit.interfaces.a aVar7 = cVar2.f78051f;
                if (aVar7 != null) {
                    aVar7.e(cVar2.f78047a.getMenuItem(), cVar2.b, MenuItem.NON_VEG);
                    return;
                }
                return;
            case 8:
                in.swiggy.android.widget.rxcards.viewmodels.rig.i iVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rig.i) aVar;
                Integer num3 = (Integer) iVar2.G.b;
                iVar2.b(num3 != null ? Integer.valueOf(num3.intValue() - 1) : null, "click-item-decrement");
                in.swiggy.android.cartkit.interfaces.a aVar8 = iVar2.f78065f;
                if (aVar8 != null) {
                    aVar8.e(iVar2.f78061a.getMenuItem(), iVar2.b, MenuItem.NON_VEG);
                    return;
                }
                return;
            case 9:
                in.swiggy.android.widget.rxcards.viewmodels.rig.m mVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.m) aVar;
                ListingMenuItem listingMenuItem = mVar.f78074a;
                Integer num4 = (Integer) mVar.B.b;
                mVar.f(num4 != null ? Integer.valueOf(num4.intValue() - 1) : null, "click-item-decrement");
                in.swiggy.android.cartkit.interfaces.a aVar9 = mVar.f78077e;
                if (aVar9 != null) {
                    aVar9.e(listingMenuItem.getMenuItem(), mVar.b, listingMenuItem.getMenuItem().r());
                    return;
                }
                return;
            case 10:
                in.swiggy.android.widget.rxcards.viewmodels.rig.p pVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.p) aVar;
                ListingMenuItem listingMenuItem2 = pVar.f78088a;
                Integer num5 = (Integer) pVar.C.b;
                pVar.i(num5 != null ? Integer.valueOf(num5.intValue() - 1) : null, "click-item-decrement");
                in.swiggy.android.cartkit.interfaces.a aVar10 = pVar.f78091e;
                if (aVar10 != null) {
                    aVar10.e(listingMenuItem2.getMenuItem(), pVar.b, listingMenuItem2.getMenuItem().r());
                    return;
                }
                return;
            case 11:
                in.swiggy.android.widgetitem.dishfirst.h hVar2 = (in.swiggy.android.widgetitem.dishfirst.h) aVar;
                hVar2.V0("click-item-decrement", hVar2.n, hVar2.f79457i);
                hVar2.D = true;
                in.swiggy.android.cartkit.interfaces.a aVar11 = hVar2.f79453e;
                if (aVar11 != null) {
                    aVar11.e(hVar2.f79450a.getMenuItem(), hVar2.b, MenuItem.NON_VEG);
                    return;
                }
                return;
            default:
                in.swiggy.android.widgetitem.dishfirst.o oVar = (in.swiggy.android.widgetitem.dishfirst.o) aVar;
                Restaurant restaurant3 = oVar.U;
                in.swiggy.android.cartkit.interfaces.a aVar12 = oVar.f79498f;
                in.swiggy.android.widgetitem.dishfirst.o.I0(oVar, "click-item-decrement", oVar.r, oVar.q);
                oVar.O = true;
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar13 = oVar.f79494a;
                List comboItems = aVar13.getComboItems();
                if (comboItems == null || comboItems.isEmpty()) {
                    if (aVar12 != null) {
                        aVar12.e(oVar.T, restaurant3, oVar.Q0());
                        return;
                    }
                    return;
                } else {
                    if (aVar12 != null) {
                        MenuComboEntity menuComboEntity = aVar13.getMenuComboEntity();
                        aVar12.g(menuComboEntity != null ? menuComboEntity.getData() : null, restaurant3, oVar.Q0());
                        return;
                    }
                    return;
                }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c() {
        String clickObjectName;
        int i2 = this.f43685a;
        String strConcat = "click-item-increment";
        int i3 = 1;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                u uVar = (u) aVar;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarR3 = uVar.R3();
                MenuItem menuItem = uVar.f43692j;
                int iC0 = aVarR3.c0(menuItem) + 1;
                v vVar = uVar.f43689g;
                in.swiggy.android.dish.impl.c cVar = vVar.f43704j;
                if (cVar != null && cVar.f43728a) {
                    cVar.a();
                    return;
                } else {
                    vVar.b().c(menuItem, uVar.o);
                    uVar.Y3(iC0, "-increment");
                    return;
                }
            case 1:
                i0 i0Var = (i0) aVar;
                in.swiggy.dls.componentkit.menuitem.i0 i0Var2 = (in.swiggy.dls.componentkit.menuitem.i0) i0Var.P.b;
                Integer numValueOf = i0Var2 != null ? Integer.valueOf(i0Var2.f81074a + 1) : null;
                Restaurant restaurant = i0Var.b;
                restaurant.getClass();
                i0Var.m("click-item-increment", numValueOf, androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a())), null);
                i0.a(i0Var);
                return;
            case 2:
                in.swiggy.android.dish.pdp.viewmodels.h hVar = (in.swiggy.android.dish.pdp.viewmodels.h) aVar;
                in.swiggy.android.dish.impl.a aVar2 = hVar.D;
                MenuItem menuItem2 = hVar.f43766g;
                if (menuItem2 != null && menuItem2.mIsMealItem) {
                    strConcat = "click-meal-item-increment";
                } else if (((in.swiggy.android.dependencyconfig.d) hVar.R3()).a() != AppType.Toing) {
                    AnalyticsData analyticsData = hVar.X;
                    if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                        clickObjectName = "";
                    }
                    strConcat = clickObjectName.concat("-increment");
                }
                int iY3 = hVar.Y3();
                aVar2.f43725a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.dishkit.s.f43895a));
                hVar.g4(iY3 + 1, strConcat);
                Restaurant restaurant2 = hVar.f43767h;
                MenuItem menuItem3 = hVar.f43766g;
                if (restaurant2 == null || menuItem3 == null) {
                    return;
                }
                aVar2.c(menuItem3, restaurant2);
                return;
            case 3:
                in.swiggy.android.feature.menuv2.viewmodel.f fVar = (in.swiggy.android.feature.menuv2.viewmodel.f) aVar;
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = fVar.q4().getCart();
                fVar.r4((cart != null ? cart.c0(fVar.P) : 0) + 1, "-increment");
                fVar.F.b.j(fVar.P, fVar.Q, MenuItem.NON_VEG);
                return;
            case 4:
                in.swiggy.android.itemcollection.quicks.viewmodel.d dVar = (in.swiggy.android.itemcollection.quicks.viewmodel.d) aVar;
                in.swiggy.android.itemcollection.quicks.analytics.a aVar3 = dVar.f55350j;
                MenuItem menuItem4 = dVar.f55345e;
                int i4 = dVar.f55347g;
                in.swiggy.dls.componentkit.menuitem.i0 i0Var3 = (in.swiggy.dls.componentkit.menuitem.i0) dVar.x.b;
                aVar3.e(i4, i0Var3 != null ? i0Var3.f81074a : 0, dVar.f55346f, menuItem4, dVar.f55344d, dVar.f55348h, dVar.f55349i, dVar.o);
                in.swiggy.android.dish.impl.a aVar4 = dVar.v;
                if (aVar4 != null) {
                    aVar4.c(dVar.f55345e, dVar.f55344d);
                    return;
                } else {
                    Intrinsics.l("dishClickNavigationService");
                    throw null;
                }
            case 5:
                in.swiggy.android.restaurantlistingpage.repeatitems.g gVar = (in.swiggy.android.restaurantlistingpage.repeatitems.g) aVar;
                Integer num = (Integer) gVar.F.b;
                gVar.i(num != null ? Integer.valueOf(num.intValue() + 1) : null, "click-item-increment");
                in.swiggy.android.cartkit.interfaces.a aVar5 = gVar.s;
                if (aVar5 != null) {
                    aVar5.j(gVar.f62874a.getMenuItem(), gVar.C, MenuItem.NON_VEG);
                    return;
                } else {
                    Intrinsics.l("cartCommunicationService");
                    throw null;
                }
            case 6:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.i iVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.i) aVar;
                iVar.o("click-item-increment", iVar.f78026i, String.valueOf(iVar.f78025h), String.valueOf(iVar.f78028k));
                iVar.W = true;
                in.swiggy.android.cartkit.interfaces.a aVar6 = iVar.f78022e;
                if (aVar6 != null) {
                    aVar6.j(iVar.f78019a.getMenuItem(), iVar.b, MenuItem.NON_VEG);
                    return;
                }
                return;
            case 7:
                in.swiggy.android.widget.rxcards.viewmodels.rig.c cVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rig.c) aVar;
                Integer num2 = (Integer) cVar2.z.b;
                cVar2.f(num2 != null ? Integer.valueOf(num2.intValue() + 1) : null, "click-item-increment");
                in.swiggy.android.cartkit.interfaces.a aVar7 = cVar2.f78051f;
                if (aVar7 != null) {
                    aVar7.j(cVar2.f78047a.getMenuItem(), cVar2.b, MenuItem.NON_VEG);
                    return;
                }
                return;
            case 8:
                in.swiggy.android.widget.rxcards.viewmodels.rig.i iVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rig.i) aVar;
                Integer num3 = (Integer) iVar2.G.b;
                iVar2.b(num3 != null ? Integer.valueOf(num3.intValue() + 1) : null, "click-item-increment");
                in.swiggy.android.cartkit.interfaces.a aVar8 = iVar2.f78065f;
                if (aVar8 != null) {
                    aVar8.j(iVar2.f78061a.getMenuItem(), iVar2.b, MenuItem.NON_VEG);
                    return;
                }
                return;
            case 9:
                in.swiggy.android.widget.rxcards.viewmodels.rig.m mVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.m) aVar;
                ListingMenuItem listingMenuItem = mVar.f78074a;
                Integer num4 = (Integer) mVar.B.b;
                mVar.f(num4 != null ? Integer.valueOf(num4.intValue() + 1) : null, "click-item-increment");
                in.swiggy.android.cartkit.interfaces.a aVar9 = mVar.f78077e;
                if (aVar9 != null) {
                    aVar9.j(listingMenuItem.getMenuItem(), mVar.b, listingMenuItem.getMenuItem().r());
                    return;
                }
                return;
            case 10:
                in.swiggy.android.widget.rxcards.viewmodels.rig.p pVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.p) aVar;
                ListingMenuItem listingMenuItem2 = pVar.f78088a;
                Integer num5 = (Integer) pVar.C.b;
                pVar.i(num5 != null ? Integer.valueOf(num5.intValue() + 1) : null, "click-item-increment");
                in.swiggy.android.cartkit.interfaces.a aVar10 = pVar.f78091e;
                if (aVar10 != null) {
                    aVar10.j(listingMenuItem2.getMenuItem(), pVar.b, listingMenuItem2.getMenuItem().r());
                    return;
                }
                return;
            case 11:
                in.swiggy.android.widgetitem.dishfirst.h hVar2 = (in.swiggy.android.widgetitem.dishfirst.h) aVar;
                hVar2.V0("click-item-increment", hVar2.n, hVar2.f79457i);
                hVar2.D = true;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarF0 = hVar2.F0();
                ListingMenuItem listingMenuItem3 = hVar2.f79450a;
                int iC1 = aVarF0.c0(listingMenuItem3.getMenuItem());
                int iS = hVar2.F0().S();
                in.swiggy.android.cartkit.interfaces.a aVar11 = hVar2.f79453e;
                if (aVar11 != null) {
                    aVar11.A(listingMenuItem3.getMenuItem(), hVar2.b, MenuItem.NON_VEG, new in.swiggy.android.widgetitem.dishfirst.g(hVar2, iC1, iS, i3));
                    return;
                }
                return;
            default:
                in.swiggy.android.widgetitem.dishfirst.o oVar = (in.swiggy.android.widgetitem.dishfirst.o) aVar;
                in.swiggy.android.widgetitem.dishfirst.o.I0(oVar, "click-item-increment", oVar.r, oVar.q);
                oVar.O = true;
                in.swiggy.android.widgetitem.dishfirst.o.F0(oVar);
                return;
        }
    }
}
