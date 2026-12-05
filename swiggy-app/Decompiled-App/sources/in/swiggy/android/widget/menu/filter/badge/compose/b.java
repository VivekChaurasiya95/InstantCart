package in.swiggy.android.widget.menu.filter.badge.compose;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.assure.v1.x0;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget.restaurant.card.compose.e0;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import in.swiggy.android.widget.rig.compose.factory.g0;
import in.swiggy.android.widget.rig.compose.kit.i0;
import in.swiggy.dls.componentkit.basecrouton.models.t0;
import in.swiggy.dls.componentkit.basecrouton.models.u0;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.databinding.a2;
import in.swiggy.dls.componentkit.reminderWidgetV2.ui.ReminderWidgetV2Item;
import in.swiggy.dls.componentkit.restaurantcard.RestaurantCardItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75191a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f75192c;

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f75191a = i2;
        this.b = obj;
        this.f75192c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v3, types: [in.swiggy.android.analytics.interfaces.a] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CTA action;
        Integer position;
        String screenName;
        String clickObjectName;
        u0 u0Var;
        t0 t0Var;
        in.swiggy.dls.componentkit.basecrouton.models.a aVar;
        in.swiggy.dls.componentkit.basecrouton.models.b bVar;
        int i2 = this.f75191a;
        int iIntValue = 9999;
        String str = "-";
        String strM = "";
        Object obj = null;
        boolean z = false;
        Object obj2 = this.f75192c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((Function1) obj3).invoke(Boolean.valueOf(!((in.swiggy.android.widget.menu.filter.badge.compose.kit.l) obj2).f75271d));
                return Unit.f87273a;
            case 1:
                in.swiggy.android.widget.menu.reorder.compose.factory.d dVar = (in.swiggy.android.widget.menu.reorder.compose.factory.d) obj3;
                String str2 = ((MenuItemV2Entity) obj2).getData().getMenuItem().mId;
                dVar.f75772m = str2 != null ? str2 : "";
                return Unit.f87273a;
            case 2:
                in.swiggy.android.widget.multisizemxn.d dVar2 = (in.swiggy.android.widget.multisizemxn.d) obj3;
                in.swiggy.android.differentialapps.b bVar2 = (in.swiggy.android.differentialapps.b) obj2;
                GridHeaderData gridHeaderDataC = dVar2.G.c();
                if (gridHeaderDataC == null || (action = gridHeaderDataC.getAction()) == null) {
                    return null;
                }
                return new in.swiggy.android.widget.commons.cardheader.b(action, null, dVar2.f75883d, dVar2.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, bVar2, dVar2.f75885f, null, null, dVar2.r1(), null, false, false, 121318);
            case 3:
                in.swiggy.android.widget.multisizemxn.item.g gVar = (in.swiggy.android.widget.multisizemxn.item.g) obj3;
                gVar.f75941m = true;
                gVar.p.f(false);
                gVar.f75939k.invoke(100);
                gVar.f75937i.invoke(in.swiggy.android.widget.multisizemxn.rvaction.a.f75992a);
                gVar.f75935g.d(gVar.f75935g.i(gVar.f75936h.getScreenName(), "click-snack-bar", "close", "-", (String) obj2, new LinkedHashMap()));
                return Unit.f87273a;
            case 4:
                in.swiggy.android.widget.compose.kit.h hVar = (in.swiggy.android.widget.compose.kit.h) obj2;
                if (!((Ref$BooleanRef) obj3).f87424a && ((Boolean) hVar.f69887l.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                ((Function1) obj3).invoke(((in.swiggy.android.widget.primary.filters.compose.kit.e) obj2).f76372a);
                return Unit.f87273a;
            case 6:
                ((Function1) obj3).invoke(new in.swiggy.android.widget.rating.item.compose.kit.a(((in.swiggy.android.widget.rating.item.compose.kit.d) obj2).f76577c));
                return Unit.f87273a;
            case 7:
                in.swiggy.android.widget.grid.meals.view.di.a.C((ReminderWidgetV2Item) obj3, Haptic.Weak);
                ((y) obj2).f69998a.invoke(in.swiggy.android.widget.reminder.nudge.v2.compose.kit.a.f76735a);
                return Unit.f87273a;
            case 8:
                ((Function1) obj3).invoke(((e0) obj2).f76829a);
                return Unit.f87273a;
            case 9:
                ((Function1) obj3).invoke(((i0) obj2).f77715a);
                return Unit.f87273a;
            case 10:
                Function0 function0 = (Function0) obj2;
                if (((Boolean) ((g0) obj3).f77505c.invoke()).booleanValue()) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 11:
                h0 h0Var = (h0) obj2;
                if (((Boolean) ((Function0) obj3).invoke()).booleanValue()) {
                    h0Var.u.invoke();
                }
                return Unit.f87273a;
            case 12:
                in.swiggy.android.widget.rxcards.viewmodels.item.d dVar3 = (in.swiggy.android.widget.rxcards.viewmodels.item.d) obj3;
                ?? r9 = (in.swiggy.android.analytics.interfaces.a) obj2;
                RestaurantEntity restaurantEntity = dVar3.e1;
                RestaurantEntity restaurantEntity2 = dVar3.x;
                ObservableBoolean observableBoolean = dVar3.O2;
                CollectionMetadata collectionMetadata = restaurantEntity.getCollectionMetadata();
                String theme = collectionMetadata != null ? collectionMetadata.getTheme() : null;
                String str3 = dVar3.A1;
                if (theme != null && !StringsKt.T(theme)) {
                    strM = defpackage.w.D("t=", theme, "~");
                }
                if (str3 != null && !StringsKt.T(str3)) {
                    strM = defpackage.w.m(strM, "collid=", str3);
                }
                AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
                if (analyticsData != null) {
                    Pair pair = new Pair("Favorite", String.valueOf(observableBoolean.b));
                    Restaurant data = restaurantEntity2.getData();
                    data.getClass();
                    analyticsData.addExtraParam(pair, new Pair("category", x0.l("PH", String.valueOf(in.swiggy.android.dish.dishviewmodels.h0.T(data) || data.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a())));
                }
                AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
                if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                    str = screenName;
                }
                String str4 = restaurantEntity2.getData().mId;
                AnalyticsData analyticsData3 = restaurantEntity.getAnalyticsData();
                if (analyticsData3 != null && (position = analyticsData3.getPosition()) != null) {
                    iIntValue = position.intValue() + 1;
                }
                int i3 = iIntValue;
                String str5 = strM + "~Favorite=" + observableBoolean.b;
                AnalyticsData analyticsData4 = restaurantEntity.getAnalyticsData();
                in.swiggy.android.analytics.gtm.c cVarS = r9.s(str, "click-favorite-button-item", str4, i3, str5, analyticsData4 != null ? analyticsData4.getExtraData() : null);
                cVarS.getClass();
                return cVarS;
            case 13:
                RestaurantEntity restaurantEntity3 = new RestaurantEntity(((ListingMenuItem) obj3).getRestaurant(), null, null, null, null, null, false, null, null, 510, null);
                restaurantEntity3.setContextMetadata(((in.swiggy.android.widget.rxcards.viewmodels.rdg.b) obj2).c1);
                return restaurantEntity3;
            case 14:
                RestaurantEntity restaurantEntity4 = new RestaurantEntity(((ListingMenuItem) obj3).getRestaurant(), null, null, null, null, null, false, null, null, 510, null);
                restaurantEntity4.setContextMetadata(((in.swiggy.android.widget.rxcards.viewmodels.rdg.e) obj2).c1);
                return restaurantEntity4;
            case 15:
                ((in.swiggy.android.widget.rxcards.viewmodels.rig.c) obj3).e((HashMap) obj2);
                return Unit.f87273a;
            case 16:
                in.swiggy.android.widget.slot.list.compose.a aVar2 = (in.swiggy.android.widget.slot.list.compose.a) obj3;
                List list = (List) obj2;
                aVar2.getClass();
                list.getClass();
                IdentityHashMap identityHashMap = new IdentityHashMap();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    identityHashMap.put((h0) it.next(), Unit.f87273a);
                }
                Iterator it2 = aVar2.f78328a.keySet().iterator();
                while (it2.hasNext()) {
                    if (!identityHashMap.containsKey(it2.next())) {
                        it2.remove();
                    }
                }
                return Unit.f87273a;
            case 17:
                ((y) obj3).f69998a.invoke(new in.swiggy.android.widget.stacked.widget.compose.kit.h(((in.swiggy.android.widget.stacked.widget.compose.kit.d) obj2).f78433a));
                return Unit.f87273a;
            case 18:
                in.swiggy.android.widget.stackedDiscovery.viewmodels.h hVar2 = (in.swiggy.android.widget.stackedDiscovery.viewmodels.h) obj3;
                return new in.swiggy.android.listingkit.f(hVar2.f78641d, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, (in.swiggy.android.commonsui.lifecycle.a) obj2, ((Boolean) hVar2.q.getF87262a()).booleanValue(), 62);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((y) obj3).f69998a.invoke(new in.swiggy.android.widget.staggered.grid.compose.kit.g(((in.swiggy.android.widget.staggered.grid.compose.a) obj2).f78668a.f78723a));
                return Unit.f87273a;
            case 20:
                in.swiggy.android.widget.unserviceable.restaurant.compose.factory.a aVar3 = (in.swiggy.android.widget.unserviceable.restaurant.compose.factory.a) obj2;
                if (((Boolean) ((r1) obj3).invoke()).booleanValue()) {
                    aVar3.n();
                }
                return Unit.f87273a;
            case 21:
                in.swiggy.android.widget_item_booking_card.c cVar = (in.swiggy.android.widget_item_booking_card.c) obj3;
                CTA cta = (CTA) obj2;
                String text = cta.getText();
                if (text == null) {
                    text = "";
                }
                String link = cta.getLink();
                cVar.K0(text, link != null ? link : "");
                return Unit.f87273a;
            case 22:
                in.swiggy.android.widget_item_dinersone_restaurant.c cVar2 = (in.swiggy.android.widget_item_dinersone_restaurant.c) obj3;
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) obj2;
                ObservableBoolean observableBoolean2 = cVar2.E;
                String id = cVar2.f79297k.getData().getId();
                String str6 = id == null ? "" : id;
                in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar3 = cVar2.w;
                if (cVar3 == null) {
                    Intrinsics.l("dineoutFavouriteService");
                    throw null;
                }
                in.swiggy.android.repositories.interfaces.a aVar5 = cVar2.p;
                if (aVar5 == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                in.swiggy.android.listingkit.interfaces.k kVar = cVar2.q;
                if (kVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                io.reactivex.internal.disposables.a aVar6 = cVar2.t;
                if (aVar6 != null) {
                    return new in.swiggy.android.widget_item_dinersone_restaurant_kit.d(observableBoolean2, str6, cVar3, aVar5, aVar4, kVar, aVar6, new androidx.compose.foundation.lazy.layout.r1(cVar2.F, cVar2.H, cVar2.T0()));
                }
                Intrinsics.l("disposableContainer");
                throw null;
            case 23:
                in.swiggy.android.widgetitem.dishfirst.h hVar3 = (in.swiggy.android.widgetitem.dishfirst.h) obj3;
                HashMap map = (HashMap) obj2;
                int iC0 = hVar3.F0().c0(hVar3.f79450a.getMenuItem());
                int iS = hVar3.F0().S();
                String str7 = hVar3.n;
                String str8 = hVar3.f79457i;
                hVar3.V0("click-item-image", str7, str8);
                AnalyticsData analyticsData5 = hVar3.f79451c;
                if (analyticsData5 != null && (clickObjectName = analyticsData5.getClickObjectName()) != null) {
                    in.swiggy.android.analytics.interfaces.a aVarK = hVar3.k();
                    String screenName2 = analyticsData5.getScreenName();
                    String value = analyticsData5.getValue();
                    String str9 = value == null ? "-" : value;
                    Integer position2 = analyticsData5.getPosition();
                    in.swiggy.android.analytics.gtm.c cVarS2 = aVarK.s(screenName2, clickObjectName, str9, position2 != null ? position2.intValue() + 1 : 9999, analyticsData5.getContext(), analyticsData5.getExtraData());
                    cVarS2.getClass();
                    hVar3.k().d(cVarS2);
                }
                in.swiggy.android.dishkit.interfaces.a aVar7 = hVar3.f79455g;
                if (aVar7 != null) {
                    aVar7.F(hVar3.f79450a, null, analyticsData5 != null ? analyticsData5.copyWithModifiedContext(hVar3.K0(str7, str8)) : null, (224 & 64) != 0 ? null : null, hVar3.b, map, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : new com.moengage.core.internal.storage.database.b(hVar3, iC0, iS, 4), (224 & 128) != 0 ? false : false);
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.dls.componentkit.databinding.h hVar4 = ((CroutonView) obj3).f80185e;
                in.swiggy.android.foodcartcommons.services.c.Z(hVar4.x, false);
                in.swiggy.android.foodcartcommons.services.c.Z(hVar4.w, true);
                hVar4.w.setIcon((Icon) obj2);
                return Unit.f87273a;
            case 25:
                t0 t0Var2 = (t0) obj2;
                in.swiggy.dls.componentkit.basecrouton.models.i iVar = ((CroutonView) obj3).f80182a;
                if (iVar != null && (u0Var = iVar.f80038d) != null && (t0Var = u0Var.f80158c) != null) {
                    obj = t0Var.f80152a;
                }
                return Boolean.valueOf(Intrinsics.e(obj, t0Var2.f80152a));
            case 26:
                in.swiggy.dls.componentkit.basecrouton.models.b bVar3 = (in.swiggy.dls.componentkit.basecrouton.models.b) obj2;
                in.swiggy.dls.componentkit.basecrouton.models.i iVar2 = ((CroutonView) obj3).f80182a;
                if (iVar2 != null && (aVar = iVar2.f80039e) != null && (bVar = aVar.f79985f) != null) {
                    obj = bVar.f79992a;
                }
                return Boolean.valueOf(Intrinsics.e(obj, bVar3.f79992a));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.dls.componentkit.checkbox.a aVar8 = (in.swiggy.dls.componentkit.checkbox.a) obj3;
                View view = (View) obj2;
                if (aVar8.b) {
                    view.performHapticFeedback(1);
                }
                Function1 function1 = aVar8.f80251e;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(!aVar8.f80248a));
                }
                return Unit.f87273a;
            case 28:
                androidx.compose.ui.input.pointer.util.d dVar4 = (androidx.compose.ui.input.pointer.util.d) ((com.google.android.exoplayer2.ui.g0) obj3).f19410h;
                int i4 = ((in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.b) obj2).w;
                int i5 = dVar4.b + 1;
                ArrayList arrayList = (ArrayList) dVar4.f7589g;
                int size = i5 % arrayList.size();
                dVar4.b = size;
                Pair pairM = in.swiggy.android.instamart_widgets.di.a.m(size, arrayList);
                boolean zBooleanValue = ((Boolean) pairM.f87263a).booleanValue();
                int iIntValue2 = ((Number) pairM.b).intValue();
                if (zBooleanValue) {
                    dVar4.b = iIntValue2;
                } else if (!((ArrayList) dVar4.f7590h).isEmpty()) {
                    dVar4.f7585c = false;
                    dVar4.f7584a = 0;
                }
                ((a0) dVar4.f7588f).invoke(Integer.valueOf(i4));
                return Unit.f87273a;
            default:
                RestaurantCardItem restaurantCardItem = (RestaurantCardItem) obj3;
                a2 a2Var = restaurantCardItem.b;
                ((ConstraintLayout) a2Var.D.b).setBackgroundResource(((in.swiggy.dls.componentkit.restaurantcard.datamodel.b) obj2).f81769e);
                ((ConstraintLayout) a2Var.D.b).setPadding(restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), 0, restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp));
                ((FrameLayout) a2Var.E.b).setVisibility(8);
                return Unit.f87273a;
        }
    }
}
