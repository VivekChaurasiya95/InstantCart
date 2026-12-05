package in.swiggy.android.compose.screen.host;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.feature.offerPopup.OfferPopup;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.widget.compose.kit.UiEvent$DiscoveryFacetPopupType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class d6 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l6 f34793a;
    public final /* synthetic */ j1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.navigation.e f34794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f34795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f34796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f34798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.material.q3 f34799h;

    public d6(l6 l6Var, j1 j1Var, in.swiggy.android.compose.navigation.e eVar, boolean z, Context context, androidx.compose.runtime.h1 h1Var, kotlinx.coroutines.d0 d0Var, androidx.compose.material.q3 q3Var) {
        this.f34793a = l6Var;
        this.b = j1Var;
        this.f34794c = eVar;
        this.f34795d = z;
        this.f34796e = context;
        this.f34797f = h1Var;
        this.f34798g = d0Var;
        this.f34799h = q3Var;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0393  */
    /* JADX WARN: Code duplicated, block: B:167:0x0399  */
    /* JADX WARN: Code duplicated, block: B:168:0x039e  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        String duration;
        String priceComPerMonth;
        NavigationCompletionOutcome navigationCompletionOutcome;
        Object failure;
        String str;
        CTA cta;
        String link;
        boolean z;
        s sVar;
        Iterator it;
        FacetSelectionRequest facetSelectionRequest;
        Object next;
        Facet facet;
        Facet facetA;
        in.swiggy.android.widget.compose.kit.a2 a2Var = (in.swiggy.android.widget.compose.kit.a2) obj;
        j1 j1Var = this.b;
        boolean z2 = j1Var.N2;
        String str2 = j1Var.U;
        v vVar = j1Var.w;
        i3 i3Var = j1Var.n;
        l6 l6Var = this.f34793a;
        LandingCollectionRoute landingCollectionRoute = l6Var.f35191a;
        if (a2Var instanceof in.swiggy.android.widget.compose.kit.s1) {
            this.f34797f.setValue((in.swiggy.android.widget.compose.kit.s1) a2Var);
        } else {
            boolean z3 = a2Var instanceof in.swiggy.android.widget.compose.kit.t1;
            if (z3) {
                kotlinx.coroutines.n.w(this.f34798g, null, null, new LandingCollectionNavEntry$Content$10$1$1$2$1(l6Var, this.f34799h, (in.swiggy.android.widget.compose.kit.t1) a2Var, null), 3);
            } else {
                boolean z4 = false;
                if (a2Var instanceof in.swiggy.android.widget.compose.kit.q1) {
                    in.swiggy.android.widget.compose.kit.q1 q1Var = (in.swiggy.android.widget.compose.kit.q1) a2Var;
                    LinkedHashMap linkedHashMap = q1Var.f69944a;
                    if (!linkedHashMap.isEmpty()) {
                        vVar.b = false;
                        vVar.f35760e = null;
                        u uVar = vVar.f35759d;
                        String str3 = uVar.f35665a;
                        Map map = uVar.b;
                        Map map2 = uVar.f35666c;
                        boolean z5 = uVar.f35668e;
                        map.getClass();
                        map2.getClass();
                        vVar.f35759d = new u(str3, map, map2, null, z5);
                    }
                    k0 k0Var = j1Var.v;
                    k0Var.getClass();
                    k0Var.f35141a = true;
                    k0Var.b = true;
                    k0Var.f35145f = q1Var;
                    k0Var.b(linkedHashMap.keySet());
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.o0.a(linkedHashMap.size()));
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        linkedHashMap2.put(entry.getKey(), kotlin.collections.z.c(new in.swiggy.android.tejas.feature.restaurant.model.g((String) entry.getValue())));
                    }
                    k0Var.f35144e = new j0(linkedHashMap2.isEmpty() ? null : "PRIMARY_FILTER_MODE", linkedHashMap2, q1Var.b);
                    j1Var.d4(q1Var);
                } else if (a2Var instanceof in.swiggy.android.widget.compose.kit.j1) {
                    j1Var.V3((in.swiggy.android.widget.compose.kit.j1) a2Var);
                } else {
                    String strU = "";
                    if (a2Var instanceof in.swiggy.android.widget.compose.kit.o1) {
                        in.swiggy.android.widget.compose.kit.o1 o1Var = (in.swiggy.android.widget.compose.kit.o1) a2Var;
                        UiEvent$DiscoveryFacetPopupType uiEvent$DiscoveryFacetPopupType = o1Var.f69938a;
                        if (uiEvent$DiscoveryFacetPopupType == UiEvent$DiscoveryFacetPopupType.AllFilters) {
                            in.swiggy.android.analytics.interfaces.a aVar = j1Var.f35092i;
                            String str4 = j1Var.U;
                            Map mapC = o1Var.f69939c;
                            if (mapC == null) {
                                mapC = kotlin.collections.p0.c();
                            }
                            j1Var.f35092i.d(aVar.v(9999, str4, "click-sort-filter", str4, mapC));
                        }
                        String str5 = i3Var.f35035e;
                        String str6 = i3Var.y;
                        String str7 = i3Var.f35042l;
                        Map map3 = o1Var.f69939c;
                        vVar.getClass();
                        str2.getClass();
                        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = vVar.f35758c;
                        if (bVar == null) {
                            sVar = null;
                        } else {
                            HashMap map4 = new HashMap();
                            Iterator it2 = bVar.a().d().iterator();
                            while (it2.hasNext()) {
                                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) it2.next();
                                Iterable iterable = (List) vVar.f35759d.b.get(eVar.j());
                                if (iterable == null) {
                                    iterable = EmptyList.f87280a;
                                }
                                Iterable iterable2 = iterable;
                                in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = bVar;
                                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(iterable2, 10));
                                Iterator it3 = iterable2.iterator();
                                while (it3.hasNext()) {
                                    FacetSelectionRequest facetSelectionRequest2 = (FacetSelectionRequest) it3.next();
                                    Iterator it4 = eVar.e().iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            it = it3;
                                            facetSelectionRequest = facetSelectionRequest2;
                                            next = null;
                                            break;
                                        }
                                        next = it4.next();
                                        in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) next;
                                        it = it3;
                                        facetSelectionRequest = facetSelectionRequest2;
                                        if (Intrinsics.e(dVar2.a().getValue(), facetSelectionRequest.getValue()) || Intrinsics.e(dVar2.a().getId(), facetSelectionRequest.getValue())) {
                                            break;
                                        }
                                        it3 = it;
                                        facetSelectionRequest2 = facetSelectionRequest;
                                    }
                                    in.swiggy.android.tejas.feature.listing.facets.model.d dVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.d) next;
                                    if (dVar3 == null || (facetA = dVar3.a()) == null) {
                                        String value = facetSelectionRequest.getValue();
                                        FacetSelectionRequest facetSelectionRequest3 = facetSelectionRequest;
                                        String value2 = facetSelectionRequest3.getValue();
                                        String label = facetSelectionRequest3.getLabel();
                                        facet = new Facet(value, value2, 2008, label == null ? "" : label, true);
                                    } else {
                                        facet = Facet.b(facetA, true, 2015);
                                    }
                                    arrayList.add(facet);
                                    it3 = it;
                                    it2 = it2;
                                }
                                Iterator it5 = it2;
                                if (!arrayList.isEmpty()) {
                                    map4.put(eVar.j(), new ArrayList(arrayList));
                                }
                                bVar = bVar2;
                                it2 = it5;
                            }
                            sVar = new s(bVar, map4, vVar.f35759d.f35665a, str2, str5, str6, str7, map3);
                        }
                        if (sVar != null) {
                            j1Var.c0.setValue(new in.swiggy.android.commons.utils.l(new j3(uiEvent$DiscoveryFacetPopupType, o1Var.b, sVar, o1Var.f69940d)));
                        }
                    } else if (a2Var instanceof in.swiggy.android.widget.compose.kit.k1) {
                        in.swiggy.android.widget.compose.kit.k1 k1Var = (in.swiggy.android.widget.compose.kit.k1) a2Var;
                        MenuItemV2Entity menuItemV2Entity = k1Var.f69921a;
                        if (!z2) {
                            l1 l1Var = j1Var.b2;
                            int i2 = k1Var.b;
                            Function0 function0 = k1Var.f69922c;
                            l1Var.getClass();
                            String str8 = menuItemV2Entity.getData().getRestaurant().mId;
                            strU = str8 != null ? str8 : "";
                            in.swiggy.android.repositories.cart.interfaces.cart.a aVar2 = (in.swiggy.android.repositories.cart.interfaces.cart.a) l1Var.f35172a.invoke(strU);
                            String strG0 = aVar2.g0();
                            strG0.getClass();
                            if (StringsKt.T(strG0)) {
                                strG0 = null;
                            }
                            if (strG0 != null) {
                                strU = strG0;
                            }
                            boolean zEquals = ((!StringsKt.T(l1Var.f35177g) || i2 <= 0) ? l1Var.f35177g : strU).equals(strU);
                            boolean z6 = zEquals && i2 == 0 && aVar2.S() > 0;
                            boolean zBooleanValue = ((Boolean) ((ComposeCollectionViewModel$composeDishToMenuNavigationUseCase$3) l1Var.f35176f).invoke()).booleanValue();
                            if (zBooleanValue) {
                                if (zEquals) {
                                    if (z6) {
                                        IFeatureFlags iFeatureFlags = l1Var.f35173c;
                                        in.swiggy.android.repositories.interfaces.b bVar3 = l1Var.f35174d;
                                        iFeatureFlags.getClass();
                                        bVar3.getClass();
                                        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                                        boolean zEquals2 = ((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("search_skip_dish_add", "dish_page").equals("dish_page");
                                        if (!zO || zEquals2) {
                                        }
                                    }
                                    z = false;
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z7 = zBooleanValue && (!zEquals || (z6 && !l1Var.f35178h));
                            if (!l1Var.f35178h && z) {
                                z4 = true;
                            }
                            String deeplink = menuItemV2Entity.getDeeplink();
                            l1Var.f35177g = strU;
                            if (z4 && deeplink != null && !StringsKt.T(deeplink)) {
                                function0.invoke();
                                l1Var.f35178h = true;
                                kotlinx.coroutines.n.w(l1Var.b, null, null, new ComposeDishToMenuNavigationUseCase$handleMenuCartItemNavigation$1(l1Var, menuItemV2Entity, deeplink, null), 3);
                            }
                            j1Var.M3(menuItemV2Entity.getData().getRestaurant(), z7);
                        }
                    } else if (a2Var instanceof in.swiggy.android.widget.compose.kit.f1) {
                        in.swiggy.android.widget.compose.kit.f1 f1Var = (in.swiggy.android.widget.compose.kit.f1) a2Var;
                        BoltMenuItemEntity boltMenuItemEntity = f1Var.f69873a;
                        if (!z2) {
                            t0 t0Var = (t0) j1Var.c2.getF87262a();
                            Function0 function1 = f1Var.b;
                            t0Var.getClass();
                            String str9 = boltMenuItemEntity.getData().getRestaurant().mId;
                            if (str9 == null) {
                                str9 = "";
                            }
                            in.swiggy.android.repositories.cart.interfaces.cart.a aVar3 = (in.swiggy.android.repositories.cart.interfaces.cart.a) t0Var.f35595a.invoke(str9);
                            int iS = aVar3.S();
                            String strG1 = aVar3.g0();
                            strG1.getClass();
                            if (StringsKt.T(strG1)) {
                                strG1 = null;
                            }
                            if (strG1 != null) {
                                str9 = strG1;
                            }
                            if ((iS == 1 && t0Var.f35598e == iS) || !t0Var.f35597d.equals(str9)) {
                                t0Var.f35597d = "";
                                t0Var.f35598e = 0;
                            }
                            boolean zEquals3 = t0Var.f35597d.equals(str9);
                            boolean z8 = t0Var.f35598e < iS;
                            String deeplink2 = boltMenuItemEntity.getDeeplink();
                            if (deeplink2 == null) {
                                cta = boltMenuItemEntity.getCta();
                                if (cta != null) {
                                    link = cta.getLink();
                                } else {
                                    link = null;
                                }
                            } else {
                                if (StringsKt.T(deeplink2)) {
                                    deeplink2 = null;
                                }
                                if (deeplink2 == null) {
                                    cta = boltMenuItemEntity.getCta();
                                    if (cta != null) {
                                        link = cta.getLink();
                                    } else {
                                        link = null;
                                    }
                                } else {
                                    link = deeplink2;
                                }
                            }
                            String str10 = boltMenuItemEntity.getData().getRestaurant().mId;
                            str10.getClass();
                            String str11 = boltMenuItemEntity.getData().getMenuItem().mId;
                            str11.getClass();
                            if (link != null && !StringsKt.T(link)) {
                                strU = in.swiggy.android.instamart_widgets.di.a.U(link, str10, "layout_VALUE_MEALS_ITEM_ADD", str11);
                            }
                            boolean z9 = ((Boolean) ((ComposeCollectionViewModel$composeCarouselCartNavigationUseCase$2$2) t0Var.b).invoke()).booleanValue() && !zEquals3 && z8 && !StringsKt.T(strU);
                            if (z9) {
                                function1.invoke();
                                t0Var.f35596c.invoke(strU);
                            }
                            t0Var.f35597d = str9;
                            t0Var.f35598e = iS;
                            j1Var.M3(boltMenuItemEntity.getData().getRestaurant(), z9);
                        }
                    } else {
                        boolean z10 = a2Var instanceof in.swiggy.android.widget.compose.kit.n1;
                        in.swiggy.android.compose.navigation.e eVar2 = this.f34794c;
                        if (z10) {
                            String str12 = ((in.swiggy.android.widget.compose.kit.n1) a2Var).f69937a;
                            FlowContext flowContext = i3Var.F;
                            if (flowContext == null) {
                                str = str12;
                            } else {
                                try {
                                    kotlin.k kVar = Result.b;
                                    HashMap mapE = kotlin.collections.p0.e(new Pair("flow", flowContext.getType()), new Pair("start_time", Long.valueOf(flowContext.getStartTime())), new Pair("end_time", Long.valueOf(flowContext.getEndTime())));
                                    Long offsetTime = flowContext.getOffsetTime();
                                    if (offsetTime != null) {
                                        mapE.put("offset_time", Long.valueOf(offsetTime.longValue()));
                                    }
                                    Uri uri = Uri.parse(str12);
                                    uri.getClass();
                                    failure = in.swiggy.android.tejas.utils.e.b(uri, mapE).toString();
                                } catch (Throwable th) {
                                    kotlin.k kVar2 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (failure instanceof Result.Failure) {
                                    failure = str12;
                                }
                                str = (String) failure;
                            }
                            String strY = kc.y(landingCollectionRoute, str);
                            if (strY != null) {
                                str12 = strY;
                            }
                            eVar2.a(new in.swiggy.android.compose.navigation.kit.a(str12));
                        } else {
                            boolean z11 = a2Var instanceof in.swiggy.android.widget.compose.kit.p1;
                            Context context = this.f34796e;
                            if (z11) {
                                int i3 = ((in.swiggy.android.widget.compose.kit.p1) a2Var).f69941a;
                                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                MediaPlayer mediaPlayerCreate = MediaPlayer.create(context, i3);
                                ref$ObjectRef.f87429a = mediaPlayerCreate;
                                if (mediaPlayerCreate != null) {
                                    mediaPlayerCreate.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: in.swiggy.android.compose.screen.host.m6
                                        @Override // android.media.MediaPlayer.OnCompletionListener
                                        public final void onCompletion(MediaPlayer mediaPlayer) {
                                            Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                                            MediaPlayer mediaPlayer2 = (MediaPlayer) ref$ObjectRef2.f87429a;
                                            if (mediaPlayer2 != null) {
                                                mediaPlayer2.release();
                                            }
                                            ref$ObjectRef2.f87429a = null;
                                        }
                                    });
                                }
                                MediaPlayer mediaPlayer = (MediaPlayer) ref$ObjectRef.f87429a;
                                if (mediaPlayer != null) {
                                    mediaPlayer.start();
                                }
                            } else if (a2Var instanceof in.swiggy.android.widget.compose.kit.d1) {
                                eVar2.b();
                            } else if (a2Var instanceof in.swiggy.android.widget.compose.kit.h1) {
                                l6Var.d((in.swiggy.android.widget.compose.kit.h1) a2Var, j1Var);
                            } else if (a2Var instanceof in.swiggy.android.widget.compose.kit.r1) {
                                in.swiggy.android.dagger.i7 i7Var = l6Var.f35202m;
                                String str13 = i3Var.f35035e;
                                PopupInfo popupInfo = ((in.swiggy.android.widget.compose.kit.r1) a2Var).f69954a;
                                i7Var.getClass();
                                str2.getClass();
                                popupInfo.getClass();
                                AppCompatActivity appCompatActivity = i7Var.f39779a;
                                if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity) && appCompatActivity.getSupportFragmentManager().findFragmentByTag("OfferInfoPopupFragment") == null) {
                                    OfferPopup offerPopup = new OfferPopup(popupInfo, str2, str13);
                                    OfferInfoPopupFragment offerInfoPopupFragment = new OfferInfoPopupFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putParcelable("offer_popup_data", offerPopup);
                                    offerInfoPopupFragment.setArguments(bundle);
                                    offerInfoPopupFragment.N = i7Var.b;
                                    FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                                    supportFragmentManager.getClass();
                                    in.swiggy.android.dodineoutwidgets.di.a.M(offerInfoPopupFragment, supportFragmentManager, "OfferInfoPopupFragment", true);
                                }
                            } else if (!(a2Var instanceof in.swiggy.android.widget.compose.kit.g1)) {
                                if (a2Var instanceof in.swiggy.android.widget.compose.kit.e1) {
                                    in.swiggy.android.widget.compose.kit.e1 e1Var = (in.swiggy.android.widget.compose.kit.e1) a2Var;
                                    Activity activity = context instanceof Activity ? (Activity) context : null;
                                    if (activity != null) {
                                        SharedPreferences sharedPreferences = l6Var.f35195f;
                                        CTA cta2 = e1Var.b;
                                        in.swiggy.android.tejas.superV2.collection.g gVar = e1Var.f69869a;
                                        if (Intrinsics.e(cta2.getType(), "BUY_SWIGGY_SUPER")) {
                                            new k6().init(activity);
                                            in.swiggy.android.feature.payment.services.interfaces.a aVar4 = l6Var.f35198i;
                                            String strValueOf = String.valueOf(gVar != null ? gVar.getId() : null);
                                            String str14 = e1Var.f69870c;
                                            if (str14 == null) {
                                                String string = sharedPreferences.getString("current_city_id", null);
                                                str14 = string != null ? string : "";
                                            }
                                            String str15 = e1Var.f69871d;
                                            in.swiggy.android.feature.payment.services.a aVar5 = (in.swiggy.android.feature.payment.services.a) aVar4;
                                            aVar5.getClass();
                                            sharedPreferences.getClass();
                                            LynxData lynxDataC = aVar5.c(sharedPreferences, strValueOf, str14, str15);
                                            int requestCode = lynxDataC.getRequestCode();
                                            Intent intent = new Intent(activity, (Class<?>) LynxActivity.class);
                                            intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxDataC, false, null, null, null, null, null, 126).b());
                                            if (requestCode == -9) {
                                                activity.startActivity(intent, null);
                                            } else {
                                                activity.startActivityForResult(intent, requestCode, null);
                                            }
                                        } else if (Intrinsics.e(cta2.getType(), "ADD_SWIGGY_SUPER")) {
                                            Intent intentPutExtra = new Intent().putExtra("superV2SelectedPlanId", String.valueOf(gVar != null ? gVar.getId() : null));
                                            intentPutExtra.getClass();
                                            String str16 = landingCollectionRoute.M;
                                            a2 a2Var2 = l6Var.f35199j;
                                            eVar2.getClass();
                                            a2Var2.getClass();
                                            if (str16 != null) {
                                                String str17 = eVar2.b;
                                                if (str17 == null) {
                                                    com.google.gson.internal.c.t("Cannot complete navigation because this entry was not opened for a result");
                                                    return null;
                                                }
                                                v2 v2Var = eVar2.f33841d;
                                                Object obj2 = eVar2.f33839a;
                                                in.swiggy.android.compose.navigation.kit.b bVar4 = new in.swiggy.android.compose.navigation.kit.b(-1, intentPutExtra, str17);
                                                v2Var.getClass();
                                                obj2.getClass();
                                                w2 w2Var = v2Var.f35766e;
                                                w2Var.getClass();
                                                h3 h3Var = w2Var.f35821a;
                                                if (h3Var == null || (navigationCompletionOutcome = (NavigationCompletionOutcome) h3Var.f34996e.b(new u2(1, h3Var, obj2, bVar4))) == null) {
                                                    navigationCompletionOutcome = NavigationCompletionOutcome.Rejected;
                                                }
                                                if (navigationCompletionOutcome == NavigationCompletionOutcome.FinishActivity) {
                                                    v2Var.f35765d.f34619a.a(u1.f35670a);
                                                }
                                            } else if (this.f34795d) {
                                                a2Var2.f34619a.a(new v1(intentPutExtra));
                                            } else {
                                                eVar2.b();
                                            }
                                            in.swiggy.android.analytics.impl.a aVar6 = l6Var.f35196g;
                                            String strValueOf2 = String.valueOf(gVar != null ? gVar.getId() : null);
                                            String strN = ((in.swiggy.android.repositories.saveablecontexts.f) l6Var.f35197h).N();
                                            if (strN == null) {
                                                strN = "";
                                            }
                                            if (gVar == null || (duration = gVar.getDuration()) == null) {
                                                duration = "";
                                            }
                                            if (gVar != null && (priceComPerMonth = gVar.getPriceComPerMonth()) != null) {
                                                strU = priceComPerMonth;
                                            }
                                            aVar6.m(strValueOf2, strN, duration, strU);
                                        }
                                    }
                                } else if (a2Var instanceof in.swiggy.android.widget.compose.kit.u1) {
                                    Toast.makeText(context, ((in.swiggy.android.widget.compose.kit.u1) a2Var).f69971a, 0).show();
                                } else if (!z3 && !(a2Var instanceof in.swiggy.android.widget.compose.kit.v1) && !(a2Var instanceof in.swiggy.android.widget.compose.kit.y1) && !(a2Var instanceof in.swiggy.android.widget.compose.kit.x1) && !(a2Var instanceof in.swiggy.android.widget.compose.kit.z1) && !(a2Var instanceof in.swiggy.android.widget.compose.kit.m1) && !(a2Var instanceof in.swiggy.android.widget.compose.kit.l1)) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
