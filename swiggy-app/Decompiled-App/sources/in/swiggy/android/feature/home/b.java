package in.swiggy.android.feature.home;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.facebook.appevents.internal.e;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.discovery.models.d;
import in.swiggy.android.feature.collection.v;
import in.swiggy.android.feature.home.bookinghud.h;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.feature.landing.viewmodel.u;
import in.swiggy.android.feature.print.viewmodels.z;
import in.swiggy.android.feature.splash.SplashDataManager$getSplashCityConfiguration$communicationType$1;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.header_widget.analytics.PmmHeaderAnalyticsEvent$Interaction;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.imOverlay.ui.ImFullScreenPreviewFragment;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menupage.viewmodel.f;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.smart_filters.j;
import in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.LocationEventSource;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ItemData;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.SplashConfig;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.AddressSortingWeight;
import in.swiggy.android.tejas.feature.listing.collection.model.g;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.network.responses.e0;
import in.swiggy.dls.im.componentkit.items.AutoScrollRecyclerView;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.q;
import kotlin.text.x;
import kotlinx.serialization.json.r;
import okio.b0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48980a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48981c;

    public /* synthetic */ b(String str, in.swiggy.android.foodcart.service.b bVar, String str2) {
        this.f48980a = 20;
        this.b = str;
        this.f48981c = bVar;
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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map mapC;
        in.swiggy.android.feature.splash.models.a aVar;
        ViewStub viewStub;
        Address address;
        v0 v0Var;
        String itemId;
        boolean z;
        int i2 = 4;
        int iA = 0;
        String strC = null;
        SplashConfig splashConfig = null;
        switch (this.f48980a) {
            case 0:
                c cVar = (c) this.b;
                in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar2 = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) this.f48981c;
                MutableLiveData mutableLiveData = cVar.f49030f;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(new l(new in.swiggy.android.mndutils.navigation.c(aVar2)));
                }
                return Unit.f87273a;
            case 1:
                h hVar = (h) this.b;
                NBAWidgetV2ItemData nBAWidgetV2ItemData = (NBAWidgetV2ItemData) this.f48981c;
                CTA cta = nBAWidgetV2ItemData.getCta();
                hVar.f(cta != null ? cta.getAnalytics() : null);
                CTA cta2 = nBAWidgetV2ItemData.getCta();
                p.d(hVar.f49003d, cta2 != null ? cta2.getLink() : null, null, 6);
                return Unit.f87273a;
            case 2:
                v vVar = (v) this.b;
                PopupWindow popupWindow = (PopupWindow) this.f48981c;
                vVar.invoke();
                popupWindow.dismiss();
                return Unit.f87273a;
            case 3:
                ICartService iCartService = (ICartService) this.b;
                f fVar = (f) this.f48981c;
                if (iCartService.getCart() != null) {
                    in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
                    cart.getClass();
                    fVar.invoke(cart);
                }
                return Unit.f87273a;
            case 4:
                return new in.swiggy.android.discovery.helpers.c((d) this.b, ((in.swiggy.android.feature.landing.viewmodel.f) this.f48981c).Z);
            case 5:
                ((u) this.b).p5((g) this.f48981c);
                return Unit.f87273a;
            case 6:
                u uVar = (u) this.b;
                CTA ctaB = ((in.swiggy.android.tejas.feature.listing.cta.model.a) this.f48981c).a().b();
                String link = ctaB != null ? ctaB.getLink() : null;
                if (link != null) {
                    k.v(uVar.I(), "deeplink", link, null, 4);
                    uVar.b4().d(uVar.b4().f(9999, uVar.Y1, "click-landing-page-floating-CTA", "-", uVar.E4));
                    in.swiggy.android.analytics.impl.a aVarC4 = uVar.c4();
                    String str = uVar.s3;
                    String str2 = uVar.W3;
                    if (str2 == null) {
                        str2 = "";
                    }
                    try {
                        ((in.swiggy.android.analytics.thirdparty.a) aVarC4.b()).getClass();
                        ((in.swiggy.android.analytics.thirdparty.a) aVarC4.b()).g(str, str2);
                    } catch (Throwable th) {
                        in.swiggy.android.analytics.impl.a.i(th);
                    }
                    break;
                }
                return Unit.f87273a;
            case 7:
                ((k0) this.b).M(k0.B((List) this.f48981c));
                return Unit.f87273a;
            case 8:
                in.swiggy.android.feature.payment.services.a aVar3 = (in.swiggy.android.feature.payment.services.a) this.b;
                Order order = (Order) this.f48981c;
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.f49698h;
                aVar4.a(aVar4.t("payment", "order-confirmed", order != null ? order.mOrderId : null, (int) (order != null ? order.mTotalAmount : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)));
                return Unit.f87273a;
            case 9:
                z zVar = (z) this.b;
                in.swiggy.android.feature.print.b bVar = (in.swiggy.android.feature.print.b) this.f48981c;
                zVar.f49857d.a();
                bVar.getClass();
                in.swiggy.android.feature.print.b.d(bVar, EventType.CLICK, "store-menu-print-customize-instamart", "click-error-cta", p0.g(new Pair("errorType", "server error"), new Pair(EntityTileTextContainer.TITLE, zVar.V3().getString(in.swiggy.android.print.v.something_went_wrong_exclamation)), new Pair("action", zVar.V3().getString(n.go_back))), 8);
                return Unit.f87273a;
            case 10:
                in.swiggy.android.feature.search.facets.f fVar2 = (in.swiggy.android.feature.search.facets.f) this.b;
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) this.f48981c;
                fVar2.D = nVar.e();
                HashMap map = fVar2.c0;
                fVar2.F = false;
                boolean z2 = fVar2.Y;
                in.swiggy.android.facets.a aVar5 = fVar2.d2;
                if (z2) {
                    if (aVar5 != null) {
                        aVar5.R(map, nVar.e(), null, false);
                    }
                } else if (aVar5 != null) {
                    in.swiggy.android.facets.a.Y(aVar5, map, nVar.e(), null, false, 16);
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.feature.search.facets.f fVar3 = (in.swiggy.android.feature.search.facets.f) this.b;
                in.swiggy.android.tejas.feature.listing.facets.model.k kVar = (in.swiggy.android.tejas.feature.listing.facets.model.k) this.f48981c;
                j jVar = fVar3.o;
                if (jVar != null) {
                    jVar.c(new in.swiggy.android.feature.search.facets.a(fVar3, i2));
                }
                j jVar2 = fVar3.o;
                if (jVar2 != null) {
                    jVar2.f64476m.a();
                }
                in.swiggy.android.smart_filters.g gVar = fVar3.q;
                if (gVar != null) {
                    gVar.f(kVar.c());
                }
                return Unit.f87273a;
            case 12:
                in.swiggy.android.feature.splash.a aVar6 = (in.swiggy.android.feature.splash.a) this.b;
                Location location = (Location) this.f48981c;
                SharedPreferences sharedPreferences = aVar6.f50519a;
                String string = sharedPreferences.getString("current_city_id", "");
                Map mapA = aVar6.a();
                try {
                    String string2 = sharedPreferences.getString("es_awarness_comms_splash_config", "{\"textInfo\":{\"text\":{\"title\":\"Even more restaurants to choose from, anywhere upto 10 km!\",\"titleColor\":\"#3E4152\",\"subtitleColor\":\"#3E4152\"},\"action\":{\"link\":\"deeplink\",\"text\":\"Order Now\",\"type\":\"deeplink\",\"metaInfo\":{\"ctaBgColor\":\"#000000\",\"ctaTextColor\":\"#FFFFFF\"}}},\"screenHoldTime\":0,\"maxViews\":3}");
                    if (string2 == null) {
                        string2 = "";
                    }
                    splashConfig = (SplashConfig) m.t().a(string2, SplashConfig.class);
                } catch (Exception e2) {
                    w.l("SplashDataManager", e2);
                }
                if (string != null && string.length() != 0) {
                    try {
                        String string3 = sharedPreferences.getString("es_awarness_comms_splash_city_config", "{}");
                        if (string3 == null) {
                            string3 = "";
                        }
                        Type type = new SplashDataManager$getSplashCityConfiguration$communicationType$1().getType();
                        type.getClass();
                        Object objB = in.swiggy.android.tejas.commons.utils.a.a().b(string3, type);
                        objB.getClass();
                        mapC = (Map) objB;
                    } catch (Exception e3) {
                        w.l("SplashDataManager", e3);
                        mapC = p0.c();
                    }
                    if (mapC.containsKey(string)) {
                        if (mapA.containsKey(string) && (aVar = (in.swiggy.android.feature.splash.models.a) mapA.get(string)) != null) {
                            iA = aVar.getShownCount();
                        }
                        if (splashConfig != null) {
                            String str3 = (String) mapC.get(string);
                            mapA.put(string, new in.swiggy.android.feature.splash.models.a(new SplashConfig(str3 == null ? "" : str3, splashConfig.getWidgetInfo(), splashConfig.getScreenHoldTime(), splashConfig.getMaxViews(), null, splashConfig.getFrequencyCapping(), 16, null), in.swiggy.android.tejas.oldapi.models.h.b(location), iA));
                            e.P(sharedPreferences, "splash_config_map", m.t().c(mapA));
                        }
                    }
                    break;
                }
                return Unit.f87273a;
            case 13:
                List list = (List) this.b;
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) this.f48981c;
                in.swiggy.android.commonapp.navigator.e eVar = VoiceSearchHalfCardFragment.m2;
                Uri uri = Uri.parse("swiggy://imShoppingList?items=".concat(CollectionsKt.b0(list, ",", null, null, new in.swiggy.android.feature.menuv2.viewmodel.c(13), 30)));
                FragmentActivity activity = voiceSearchHalfCardFragment.getActivity();
                AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                if (appCompatActivity != null) {
                    if (voiceSearchHalfCardFragment.h2 == null) {
                        Intrinsics.l("activityAndFragmentKClassProviderImpl");
                        throw null;
                    }
                    Intent intent = new Intent(appCompatActivity, (Class<?>) ShoppingListActivity.class);
                    intent.setData(Uri.parse(uri.toString()));
                    Bundle arguments = voiceSearchHalfCardFragment.getArguments();
                    if (arguments == null) {
                        arguments = new Bundle();
                    }
                    intent.putExtras(arguments);
                    voiceSearchHalfCardFragment.startActivity(intent);
                }
                return Unit.f87273a;
            case 14:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                androidx.compose.runtime.internal.b bVar2 = (androidx.compose.runtime.internal.b) this.f48981c;
                int i3 = FoodDiscoveryFragment.m2;
                if (ref$ObjectRef.f87429a == null && (viewStub = (ViewStub) bVar2.f6552a) != null) {
                    ViewStub viewStub2 = viewStub.getParent() != null ? viewStub : null;
                    if (viewStub2 != null) {
                        viewStub2.inflate();
                    }
                }
                return (View) ref$ObjectRef.f87429a;
            case 15:
                FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) this.b;
                View view = (View) this.f48981c;
                View view2 = foodDiscoveryFragment.W1;
                if (view2 == null) {
                    return Unit.f87273a;
                }
                FrameLayout frameLayout = foodDiscoveryFragment.X1;
                if (frameLayout == null) {
                    return Unit.f87273a;
                }
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                ((in.swiggy.android.food.databinding.k) foodDiscoveryFragment.t1()).I.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i4 = iArr2[1] - iArr[1];
                int height = view.getHeight() + i4;
                view2.setTranslationY(i4 - view2.getLayoutParams().height);
                frameLayout.setTranslationY(height);
                view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view2.setVisibility(0);
                frameLayout.setVisibility(0);
                ((in.swiggy.android.food.databinding.k) foodDiscoveryFragment.t1()).A.setVisibility(0);
                view2.animate().alpha(1.0f).setDuration(300L).start();
                frameLayout.animate().alpha(1.0f).setDuration(300L).start();
                ImageView imageView = (ImageView) frameLayout.findViewById(in.swiggy.android.food.d.primary_widget_bottom_image);
                if (imageView != null) {
                    imageView.setTranslationY(foodDiscoveryFragment.getResources().getDisplayMetrics().density * 40.0f);
                    ((y) foodDiscoveryFragment.u1()).f50973l.getClass();
                    imageView.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
                }
                return Unit.f87273a;
            case 16:
                in.swiggy.android.food.services.a aVar7 = (in.swiggy.android.food.services.a) this.b;
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.f48981c;
                int iD = in.swiggy.android.dodineoutwidgets.di.a.D(aVar7.f51070a);
                return Boolean.valueOf(ref$IntRef.f87427a == iD && iD == 0);
            case 17:
                in.swiggy.android.foodcart.partialcart.a aVar8 = (in.swiggy.android.foodcart.partialcart.a) this.b;
                String strB = (String) this.f48981c;
                ImageView imageView2 = aVar8.b;
                int width = imageView2.getWidth();
                Integer numValueOf = Integer.valueOf(width);
                if (width <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : ((Number) aVar8.f51162i.invoke()).intValue();
                int height2 = imageView2.getHeight();
                Integer numValueOf2 = height2 > 0 ? Integer.valueOf(height2) : null;
                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : (int) (iIntValue * 0.3f);
                if (!x.x(strB, "http", false)) {
                    strB = in.swiggy.android.commonsui.utils.dls.j.b(aVar8.f51161h, false, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), false, false, 505).b(iIntValue2, iIntValue, strB);
                }
                i.c(aVar8.f51160g, 0, false, null, false, 31).a(strB, imageView2, new com.google.android.gms.dynamic.d(aVar8, 25));
                return Unit.f87273a;
            case 18:
                in.swiggy.android.foodcart.partialcart.j jVar3 = (in.swiggy.android.foodcart.partialcart.j) this.b;
                Function0 function0 = (Function0) this.f48981c;
                in.swiggy.android.foodcart.overlay.a aVar9 = jVar3.f51210h;
                if (aVar9 != null) {
                    jVar3.f51204a.post(new in.swiggy.android.commonsui.bindingadapters.b(27, jVar3, aVar9));
                }
                function0.invoke();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                com.swiggy.lynx.plugin.core.showheader.i iVar = (com.swiggy.lynx.plugin.core.showheader.i) this.b;
                in.swiggy.android.foodcart.service.b bVar3 = (in.swiggy.android.foodcart.service.b) this.f48981c;
                String str4 = iVar.b;
                if (str4 == null) {
                    return null;
                }
                com.swiggy.lynx.webinterface.b.a(bVar3.f51247a, str4, null, 246);
                return Unit.f87273a;
            case 20:
                String str5 = (String) this.b;
                in.swiggy.android.foodcart.service.b bVar4 = (in.swiggy.android.foodcart.service.b) this.f48981c;
                Order order2 = (Order) m.u().a(str5, Order.class);
                if (order2 != null) {
                    order2.mOrderId.getClass();
                    address = order2.mDeliveryAddress;
                } else {
                    address = null;
                }
                in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = bVar4.e().getCart();
                cart2.getClass();
                in.swiggy.android.repositories.cart.impl.a aVar10 = (in.swiggy.android.repositories.cart.impl.a) cart2;
                e0 e0Var = aVar10.f62754a.s;
                AddressSortingWeight addressSortingWeight = (e0Var == null || (v0Var = e0Var.mReviewedCart) == null) ? null : v0Var.addressSortingWeight;
                if (address != null) {
                    in.swiggy.koordinates.compass.core.b bVar5 = bVar4.f51258m;
                    if (bVar5 == null) {
                        Intrinsics.l("locationContext");
                        throw null;
                    }
                    in.swiggy.koordinates.compass.core.dataModels.j jVar4 = (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar5).f85010f.getValue();
                    in.swiggy.android.repositories.saveablecontexts.g gVar2 = bVar4.f51257l;
                    if (gVar2 == null) {
                        Intrinsics.l("userLocationManager");
                        throw null;
                    }
                    r rVar = in.swiggy.android.apputils.n.f30370a;
                    jVar4.getClass();
                    in.swiggy.koordinates.core.e eVar2 = jVar4.f84864a;
                    in.swiggy.koordinates.compass.analytics.c cVar2 = new in.swiggy.koordinates.compass.analytics.c(address.getId(), Double.valueOf(address.getLatitude()), Double.valueOf(address.getLongitude()), Double.valueOf(in.swiggy.android.repositories.saveablecontexts.g.a(address, eVar2, ((in.swiggy.android.repositories.saveablecontexts.f) gVar2.f62852a).o())), Integer.valueOf(in.swiggy.android.discovery.viewmodels.l.s(gVar2.b(eVar2, null, addressSortingWeight), address)), Boolean.valueOf(address.getAddressNudge() != null));
                    LocationEventSource locationEventSource = new LocationEventSource();
                    in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar11 = bVar4.n;
                    if (aVar11 == null) {
                        Intrinsics.l("locationEventManager");
                        throw null;
                    }
                    ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar11).f64825g = cVar2;
                    if (aVar11 == null) {
                        Intrinsics.l("locationEventManager");
                        throw null;
                    }
                    ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar11).f64828j = aVar10.K().getCartSourceFlowType();
                    in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar12 = bVar4.n;
                    if (aVar12 == null) {
                        Intrinsics.l("locationEventManager");
                        throw null;
                    }
                    in.swiggy.android.analytics.interfaces.a aVar13 = bVar4.b;
                    if (aVar13 == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    String strC2 = m.t().c(locationEventSource);
                    strC2.getClass();
                    r rVar2 = in.swiggy.android.apputils.n.f30370a;
                    aVar13.d(aVar13.f(9999, "payment", "order-placed", rVar2.d(b0.b(rVar2.b, q.a(in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a.class)), aVar12), strC2));
                }
                return Unit.f87273a;
            case 21:
                SearchFragment searchFragment = (SearchFragment) this.b;
                LocationChangeFragment locationChangeFragment = (LocationChangeFragment) this.f48981c;
                int i5 = SearchFragment.y2;
                if (((in.swiggy.android.feature.search.v) searchFragment.u1()).s5()) {
                    FragmentActivity activity2 = locationChangeFragment.getActivity();
                    if (activity2 != null) {
                        activity2.onBackPressed();
                    }
                } else {
                    in.swiggy.android.feature.search.v vVar2 = (in.swiggy.android.feature.search.v) searchFragment.u1();
                    o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(vVar2.c5().q2);
                    if (o0VarY == null || !com.google.android.play.core.appupdate.b.v0(o0VarY.N3)) {
                        vVar2.l5();
                    } else {
                        String str6 = o0VarY.N3;
                        str6.getClass();
                        in.swiggy.android.searchcommons.r rVarY4 = o0VarY.Y4(str6);
                        if (rVarY4 != null) {
                            o0VarY.s3 = str6;
                            o0VarY.F3 = rVarY4.f63515f;
                            o0VarY.f64090l.a();
                            in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = rVarY4.f63520k;
                            o0VarY.P3 = dVar != null ? dVar.a() : null;
                            o0VarY.r5(rVarY4, str6, false);
                        }
                    }
                }
                return Unit.f87273a;
            case 22:
                PopupWindow popupWindow2 = (PopupWindow) this.b;
                in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) this.f48981c;
                popupWindow2.dismiss();
                ((in.swiggy.android.mvvm.services.m) lVar.f12629a).getActivity().getWindow().setStatusBarColor(((in.swiggy.android.mvvm.services.m) lVar.f12629a).getActivity().getColor(in.swiggy.android.commonsui.ui.f.white100));
                return Unit.f87273a;
            case 23:
                in.swiggy.android.feature.search.y yVar = (in.swiggy.android.feature.search.y) this.b;
                PopupWindow popupWindow3 = (PopupWindow) this.f48981c;
                yVar.invoke();
                popupWindow3.dismiss();
                return Unit.f87273a;
            case 24:
                in.swiggy.android.commonapp_kit.feature.header.g gVar3 = (in.swiggy.android.commonapp_kit.feature.header.g) this.b;
                in.swiggy.android.header_widget.analytics.b bVar6 = (in.swiggy.android.header_widget.analytics.b) this.f48981c;
                PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction = PmmHeaderAnalyticsEvent$Interaction.CLICK;
                in.swiggy.android.commonapp_kit.feature.header.f fVar4 = gVar3 instanceof in.swiggy.android.commonapp_kit.feature.header.f ? (in.swiggy.android.commonapp_kit.feature.header.f) gVar3 : null;
                if (fVar4 != null) {
                    bVar6.g(new in.swiggy.android.header_widget.analytics.i(fVar4.f31842a, fVar4.f31846f, pmmHeaderAnalyticsEvent$Interaction));
                }
                return Unit.f87273a;
            case 25:
                AutoScrollRecyclerView autoScrollRecyclerView = (AutoScrollRecyclerView) this.b;
                in.swiggy.android.imPdp.viewmodels.u uVar2 = (in.swiggy.android.imPdp.viewmodels.u) this.f48981c;
                d1 layoutManager = autoScrollRecyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                int iB1 = linearLayoutManager != null ? linearLayoutManager.b1() : 0;
                in.swiggy.android.instamart_overlay_kit.data.a aVar14 = uVar2.X;
                if (aVar14 == null) {
                    Intrinsics.l("fullScreenInfo");
                    throw null;
                }
                aVar14.f54263e = (in.swiggy.android.dls.imageloading.e) ((ObservableField) uVar2.q4.getF87262a()).e();
                Iterable iterable = (List) ((ObservableField) uVar2.r4.getF87262a()).e();
                if (iterable == null) {
                    iterable = EmptyList.f87280a;
                }
                iterable.getClass();
                aVar14.f54262d = CollectionsKt.E0(iterable);
                aVar14.f54260a = false;
                aVar14.b = uVar2.p4();
                aVar14.f54261c = ((Boolean) uVar2.B4.getF87262a()).booleanValue();
                aVar14.f54265g = null;
                aVar14.f54264f = null;
                aVar14.f54266h = new in.swiggy.android.dls.compose.filterchip.c(uVar2, 24);
                try {
                    Context context = autoScrollRecyclerView.getContext();
                    context.getClass();
                    Activity activityC = androidx.work.impl.utils.a.c(context);
                    AppCompatActivity appCompatActivity2 = activityC instanceof AppCompatActivity ? (AppCompatActivity) activityC : null;
                    if (appCompatActivity2 != null) {
                        dagger.a aVar15 = uVar2.x1;
                        if (aVar15 == null) {
                            Intrinsics.l("instamartOverlayScreenNav");
                            throw null;
                        }
                        Object obj = aVar15.get();
                        obj.getClass();
                        ImFullScreenPreviewFragment imFullScreenPreviewFragment = new ImFullScreenPreviewFragment();
                        Bundle bundle = new Bundle();
                        bundle.putInt("position", iB1);
                        imFullScreenPreviewFragment.setArguments(bundle);
                        q1 q1VarBeginTransaction = appCompatActivity2.getSupportFragmentManager().beginTransaction();
                        q1VarBeginTransaction.g(R.id.content, imFullScreenPreviewFragment, "ImFullScreenPreviewFragment", 1);
                        q1VarBeginTransaction.d("ImFullScreenPreviewFragment");
                        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                    }
                } catch (Exception unused) {
                }
                Variation variationP4 = uVar2.p4();
                if (variationP4 == null || (itemId = variationP4.getItemId()) == null) {
                    itemId = "";
                }
                try {
                    Pair pair = new Pair("itemId", itemId);
                    in.swiggy.android.instamart.repository.k kVarR4 = uVar2.r4();
                    StoreType storeType = StoreType.PRIMARY;
                    String strF = kVarR4.f(storeType);
                    if (strF == null) {
                        strF = uVar2.q4(storeType);
                    }
                    Pair pair2 = new Pair("storeId", strF);
                    in.swiggy.android.instamart.repository.k kVarR5 = uVar2.r4();
                    StoreType storeType2 = StoreType.SECONDARY;
                    String strF2 = kVarR5.f(storeType2);
                    if (strF2 == null) {
                        strF2 = uVar2.q4(storeType2);
                    }
                    strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
                    break;
                } catch (Exception e4) {
                    w.g(e4.getMessage());
                }
                String str7 = strC;
                HashMap map2 = new HashMap();
                ArrayList arrayList = uVar2.Y1;
                if (arrayList != null) {
                    x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                }
                map2.put("bl", "IM");
                in.swiggy.android.analytics.gtm.c cVarS = uVar2.k().s("store-item-view-instamart", "click-item-image-full-screen", "-", 9999, str7, map2);
                if (cVarS != null) {
                    uVar2.k().d(cVarS);
                }
                return Unit.f87273a;
            case 26:
                in.swiggy.android.imPdp.viewmodels.c cVar3 = (in.swiggy.android.imPdp.viewmodels.c) this.b;
                return Integer.valueOf(cVar3.f52845l ? ((in.swiggy.android.commons.utils.contextservice.b) cVar3.f52844k).b.d() / 2 : ((in.swiggy.android.mvvm.services.k) this.f48981c).n(in.swiggy.android.commonsui.ui.g.dimen_64dp));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.imshoppinglist.shoppingListV2.popup.j jVar5 = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.j) this.b;
                jVar5.s.f((String) this.f48981c);
                jVar5.R3();
                return Unit.f87273a;
            case 28:
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar4 = (in.swiggy.android.widget.instamart.item.kit.interfaces.c) this.b;
                in.swiggy.android.instamart.crosssell.core.g gVar4 = (in.swiggy.android.instamart.crosssell.core.g) this.f48981c;
                synchronized (cVar4) {
                    z = cVar4.b;
                }
                if (z) {
                    return Unit.f87273a;
                }
                synchronized (cVar4) {
                    if (!cVar4.b) {
                        cVar4.f74434f = false;
                        cVar4.f74435g = true;
                    }
                    break;
                }
                in.swiggy.android.widget.im.cross.sell.compose.factory.g gVar5 = gVar4.f53514f;
                gVar5.getClass();
                if (Intrinsics.e(gVar5.f73487a != null ? "im_cross_sell_transient" : null, "im_cross_sell_transient")) {
                    gVar5.f73489d.a(new in.swiggy.android.instamart.crosssell.core.f(0L));
                }
                return Unit.f87273a;
            default:
                androidx.compose.ui.graphics.v0.g((RecyclerView) this.b, (in.swiggy.android.instamart_widgets.featuredproducts.l) this.f48981c);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f48980a = i2;
        this.b = obj;
        this.f48981c = obj2;
    }
}
