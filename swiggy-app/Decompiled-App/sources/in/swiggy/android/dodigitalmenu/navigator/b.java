package in.swiggy.android.dodigitalmenu.navigator;

import android.content.Intent;
import android.net.Uri;
import androidx.activity.d0;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.gestures.v;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.impl.model.p;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.l;
import com.google.android.material.tabs.m;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dash.timeline.list.viewModel.component.n;
import in.swiggy.android.dochatbot.viewmodels.f;
import in.swiggy.android.dodigitalmenu.view.ParentCategoryView;
import in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.q;
import in.swiggy.android.dogallery.databinding.g;
import in.swiggy.android.dogallery.ui.DineoutGalleryFragment;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.feature.appUpdate.AppUpdateFragment;
import in.swiggy.android.feature.chatbubble.v2.ui.MultiChatV2BottomSheetFragment;
import in.swiggy.android.feature.kycDownloader.KycDownloaderBottomSheetFragment;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.floatingcta.ui.i;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.viewmodel.s;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.interfaces.j;
import in.swiggy.android.mndutils.interfaces.o;
import in.swiggy.android.mvvm.viewmodels.k;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSectionItem;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.NavSection;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AnalyticsDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46039a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f46039a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.dogallery.ui.gallery.tab.b bVar;
        FragmentActivity activity;
        k kVar;
        int i2 = this.f46039a;
        int i3 = 1;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.dish.impl.b bVar2 = (in.swiggy.android.dish.impl.b) obj2;
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof MenuItemV2Entity) {
                    MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                    ((in.swiggy.android.menu.impl.a) bVar2.b).e("DoDigitalMenuFragment", menuItemV2Entity.getData().getMenuItem(), menuItemV2Entity.getData().getRestaurant(), menuItemV2Entity.getAnalyticsData(), new f(6), false);
                }
                return Unit.f87273a;
            case 1:
                ParentCategoryView parentCategoryView = (ParentCategoryView) obj2;
                in.swiggy.dls.common_component_kit.util.htmlparser.c cVar = (in.swiggy.dls.common_component_kit.util.htmlparser.c) obj;
                int i4 = ParentCategoryView.f46268j;
                cVar.getClass();
                if (cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.b) {
                    return ((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a;
                }
                if (cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a) {
                    return CollectionsKt.b0(((in.swiggy.dls.common_component_kit.util.htmlparser.a) cVar).b, "", null, null, new b(parentCategoryView, i3), 30);
                }
                p.j();
                return null;
            case 2:
                in.swiggy.android.dodineoutwidgets.viewmodels.a aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.a) obj2;
                aVar.f46683j = ((Boolean) obj).booleanValue();
                aVar.M0();
                return Unit.f87273a;
            case 3:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                jSONObject.put("default_tab", ((in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) obj2).f46810i);
                return Unit.f87273a;
            case 4:
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                toolTipTargetData.getClass();
                in.swiggy.android.mndutils.interfaces.p pVar = ((in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) obj2).p;
                if (pVar != null) {
                    pVar.D(toolTipTargetData);
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionNavigationService");
                throw null;
            case 5:
                NavSection navSection = (NavSection) obj;
                navSection.getClass();
                return Boolean.valueOf(((LinkedHashMap) obj2).containsKey(navSection.getTabEntity().getData().getId()));
            case 6:
                e eVar = (e) obj2;
                AdditionalInfo additionalInfo = (AdditionalInfo) obj;
                if (additionalInfo != null) {
                    AnalyticsDataModel analyticsDataModel = additionalInfo.f81587f;
                    in.swiggy.android.discovery.services.d dVar = eVar.f46885l;
                    if (dVar == null) {
                        Intrinsics.l("clickNavigatorService");
                        throw null;
                    }
                    dVar.a(additionalInfo, eVar.f46878e, eVar.f46877d);
                    String str = analyticsDataModel != null ? analyticsDataModel.f81590a : null;
                    if (str != null && !StringsKt.T(str)) {
                        String str2 = analyticsDataModel != null ? analyticsDataModel.f81592d : null;
                        if (str2 != null && !StringsKt.T(str2)) {
                            eVar.K0().d(eVar.K0().f(eVar.f46876c, analyticsDataModel != null ? analyticsDataModel.f81590a : null, "location_details_see_more", analyticsDataModel != null ? analyticsDataModel.f81592d : null, ""));
                        }
                    }
                } else {
                    eVar.getClass();
                }
                return Unit.f87273a;
            case 7:
                q qVar = (q) obj2;
                DineoutRestaurantSectionItem.Restaurant restaurant = (DineoutRestaurantSectionItem.Restaurant) obj;
                restaurant.getClass();
                Media media = (Media) CollectionsKt.firstOrNull(restaurant.getEntity().getData().getMediaFiles());
                if (media == null) {
                    return null;
                }
                int iC = new in.swiggy.android.listingkit.utils.c(qVar.f46980e, media.getWidth(), media.getHeight(), new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112).c();
                Integer numValueOf = Integer.valueOf(iC);
                if (iC > 0) {
                    return numValueOf;
                }
                return null;
            case 8:
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) obj2;
                FragmentActivity fragmentActivity = (FragmentActivity) aVar2.f73384d;
                o oVar = (o) obj;
                oVar.getClass();
                if (oVar instanceof in.swiggy.android.mndutils.interfaces.k) {
                    if (fragmentActivity != null) {
                        Intent intent = new Intent(fragmentActivity, (Class<?>) DineoutMenuActivity.class);
                        in.swiggy.android.mndutils.interfaces.k kVar2 = (in.swiggy.android.mndutils.interfaces.k) oVar;
                        intent.putParcelableArrayListExtra("menu_images", new ArrayList<>(kVar2.f57145c));
                        intent.putExtra("business_line", kVar2.f57144a);
                        intent.putExtra("theme_type", kVar2.b);
                        intent.putExtra("start_index", kVar2.f57146d);
                        intent.putExtra("skip_preview_page", true);
                        intent.putExtra("focusSearch", kVar2.f57147e);
                        intent.putExtra("enableMenuSearch", kVar2.f57148f);
                        fragmentActivity.startActivity(intent);
                    }
                } else if ((oVar instanceof j) && fragmentActivity != null) {
                    j jVar = (j) oVar;
                    in.swiggy.android.navigation.a.g((in.swiggy.android.navigation.a) aVar2.f73383c, fragmentActivity, jVar.f57142a, jVar.b, jVar.f57143c);
                }
                return Unit.f87273a;
            case 9:
                DineoutGalleryFragment dineoutGalleryFragment = (DineoutGalleryFragment) obj2;
                int i5 = DineoutGalleryFragment.c1;
                List list = (List) ((in.swiggy.android.dogallery.viewmodel.c) dineoutGalleryFragment.u1()).x.getValue();
                if (list == null || (activity = dineoutGalleryFragment.getActivity()) == null) {
                    bVar = null;
                } else {
                    BusinessLine businessLineR3 = ((in.swiggy.android.dogallery.viewmodel.c) dineoutGalleryFragment.u1()).R3();
                    v vVar = new v(dineoutGalleryFragment, 29);
                    businessLineR3.getClass();
                    bVar = new in.swiggy.android.dogallery.ui.gallery.tab.b(activity);
                    bVar.f47121l = EmptyList.f87280a;
                    BusinessLine businessLine = BusinessLine.HOME;
                    bVar.f47121l = list;
                    bVar.n = businessLineR3;
                    bVar.f47122m = vVar;
                }
                ((g) dineoutGalleryFragment.t1()).F.setAdapter(bVar);
                TabLayout tabLayout = ((g) dineoutGalleryFragment.t1()).D;
                ViewPager2 viewPager2 = ((g) dineoutGalleryFragment.t1()).F;
                androidx.browser.customtabs.d dVar2 = new androidx.browser.customtabs.d(tabLayout, viewPager2, new n(dineoutGalleryFragment, 26));
                if (dVar2.b) {
                    defpackage.e.f("TabLayoutMediator is already attached");
                    return null;
                }
                v0 adapter = viewPager2.getAdapter();
                dVar2.f899f = adapter;
                if (adapter == null) {
                    defpackage.e.f("TabLayoutMediator attached before ViewPager2 has an adapter");
                    return null;
                }
                dVar2.b = true;
                viewPager2.f(new m(tabLayout));
                tabLayout.a(new l(i3, viewPager2));
                ((v0) dVar2.f899f).v(new androidx.viewpager2.adapter.f(dVar2, i3));
                dVar2.k();
                tabLayout.q(viewPager2.getCurrentItem(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, true);
                return Unit.f87273a;
            case 10:
                Contact contact = (Contact) obj;
                contact.getClass();
                return Boolean.valueOf(Intrinsics.e(contact.f47278a, ((Contact) obj2).f47278a));
            case 11:
                Map map = (Map) obj;
                map.getClass();
                ((in.swiggy.android.dynamicwidget.common.theme.d) obj2).b.h("dynamic_widget_color_resolution_failure", map);
                return Unit.f87273a;
            case 12:
                AppUpdateFragment appUpdateFragment = (AppUpdateFragment) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (appUpdateFragment.T) {
                    appUpdateFragment.w1().N3("click-app-update-pop-up", zBooleanValue ? "Maybe Later" : "close", true);
                    appUpdateFragment.dismiss();
                }
                return Unit.f87273a;
            case 13:
                ((in.swiggy.android.feature.calendar.d) obj2).f47814c = ((Long) obj).longValue();
                return Unit.f87273a;
            case 14:
                MultiChatV2BottomSheetFragment multiChatV2BottomSheetFragment = (MultiChatV2BottomSheetFragment) obj2;
                in.swiggy.android.tejas.feature.chathead.models.v2.f fVar = (in.swiggy.android.tejas.feature.chathead.models.v2.f) obj;
                int i6 = MultiChatV2BottomSheetFragment.a2;
                if (fVar != null) {
                    String strD = fVar.d();
                    if (strD != null) {
                        in.swiggy.android.deeplink.c cVar2 = multiChatV2BottomSheetFragment.Z1;
                        if (cVar2 == null) {
                            Intrinsics.l("deepLinkHandler");
                            throw null;
                        }
                        Intent intent2 = new Intent();
                        intent2.setData(Uri.parse(strD));
                        FragmentActivity activity2 = multiChatV2BottomSheetFragment.getActivity();
                        activity2.getClass();
                        cVar2.a(intent2, (AppCompatActivity) activity2, true);
                        FragmentActivity activity3 = multiChatV2BottomSheetFragment.getActivity();
                        if (activity3 != null) {
                            activity3.finish();
                        }
                    }
                    in.swiggy.android.feature.chatbubble.v2.viewmodel.b bVar3 = (in.swiggy.android.feature.chatbubble.v2.viewmodel.b) multiChatV2BottomSheetFragment.E1();
                    bVar3.getClass();
                    String strC = fVar.c();
                    if (strC == null) {
                        strC = "";
                    }
                    Integer numJ = fVar.j();
                    int iIntValue = numJ != null ? numJ.intValue() : -1;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("ConversationID", strC);
                    jSONObject2.put("unread_message_count", iIntValue);
                    String string = JSONObjectInstrumentation.toString(jSONObject2);
                    string.getClass();
                    dagger.a aVar3 = bVar3.f47967e;
                    if (aVar3 == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    in.swiggy.android.analytics.gtm.c cVarF = ((in.swiggy.android.analytics.interfaces.a) aVar3.get()).f(9999, "floating-chat", "floating-chat-conversation", "-", string);
                    dagger.a aVar4 = bVar3.f47967e;
                    if (aVar4 == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    ((in.swiggy.android.analytics.interfaces.a) aVar4.get()).d(cVarF);
                    in.swiggy.android.feature.chatbubble.v2.viewmodel.b bVar4 = (in.swiggy.android.feature.chatbubble.v2.viewmodel.b) multiChatV2BottomSheetFragment.E1();
                    String strC2 = fVar.c();
                    if (strC2 == null) {
                        bVar4.getClass();
                    } else {
                        dagger.a aVar5 = bVar4.f47966d;
                        if (aVar5 == null) {
                            Intrinsics.l("chatConversationsManager");
                            throw null;
                        }
                        in.swiggy.android.feature.chatbubble.v2.manager.f fVar2 = (in.swiggy.android.feature.chatbubble.v2.manager.f) aVar5.get();
                        fVar2.getClass();
                        q0 q0Var = fVar2.f47924e;
                        Iterable<in.swiggy.android.tejas.feature.chathead.models.v2.f> iterable = (Iterable) q0Var.getValue();
                        ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
                        for (in.swiggy.android.tejas.feature.chathead.models.v2.f fVarA : iterable) {
                            if (Intrinsics.e(fVarA.c(), strC2)) {
                                fVarA = in.swiggy.android.tejas.feature.chathead.models.v2.f.a(fVarA);
                            }
                            arrayList.add(fVarA);
                        }
                        q0Var.l(null, arrayList);
                    }
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.feature.collection.compose.f fVar3 = (in.swiggy.android.feature.collection.compose.f) obj2;
                fVar3.f48028c = false;
                fVar3.f48029d = false;
                fVar3.f48027a.f62804e = false;
                fVar3.b.e();
                return Unit.f87273a;
            case 16:
                in.swiggy.android.feature.diagnostics.filestorage.a aVar6 = (in.swiggy.android.feature.diagnostics.filestorage.a) obj2;
                in.swiggy.android.feature.diagnostics.filestorage.items.b bVar5 = (in.swiggy.android.feature.diagnostics.filestorage.items.b) obj;
                aVar6.G.add(bVar5);
                bVar5.m4();
                aVar6.H.f(false);
                return Unit.f87273a;
            case 17:
                in.swiggy.android.feature.egregiouscart.c cVar3 = (in.swiggy.android.feature.egregiouscart.c) obj2;
                in.swiggy.android.feature.egregiouscart.b bVar6 = (in.swiggy.android.feature.egregiouscart.b) obj;
                bVar6.getClass();
                if (!bVar6.equals(in.swiggy.android.feature.egregiouscart.b.f48645a)) {
                    p.j();
                    return null;
                }
                MenuV2Activity menuV2Activity = (MenuV2Activity) ((in.swiggy.android.feature.egregiouscart.a) cVar3.b.getValue(cVar3, in.swiggy.android.feature.egregiouscart.c.f48646c[0]));
                Fragment fragmentFindFragmentById = menuV2Activity.getSupportFragmentManager().findFragmentById(((in.swiggy.android.menupage.databinding.a) menuV2Activity.C0()).w.getId());
                if (fragmentFindFragmentById != null && (fragmentFindFragmentById instanceof MenuFragmentV4) && (kVar = ((s) ((MenuFragmentV4) fragmentFindFragmentById).u1()).D) != null) {
                    kVar.K4();
                }
                return Unit.f87273a;
            case 18:
                in.swiggy.android.widget.rxcards.kit.contracts.g gVar = (in.swiggy.android.widget.rxcards.kit.contracts.g) obj2;
                in.swiggy.android.mvvm.base.a aVar7 = (in.swiggy.android.mvvm.base.a) obj;
                aVar7.getClass();
                return Boolean.valueOf(aVar7 == gVar);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.feature.filters.viewmodel.a aVar8 = (in.swiggy.android.feature.filters.viewmodel.a) obj2;
                List list2 = (List) obj;
                list2.getClass();
                if (list2.size() >= 2) {
                    float fFloatValue = ((Number) list2.get(0)).floatValue();
                    float fFloatValue2 = ((Number) list2.get(1)).floatValue();
                    aVar8.M.f(Float.valueOf(fFloatValue));
                    aVar8.N.f(Float.valueOf(fFloatValue2));
                    Function1 function1 = aVar8.A;
                    if (function1 != null) {
                        function1.invoke(aVar8);
                    }
                }
                return Unit.f87273a;
            case 20:
                in.swiggy.android.tejas.oldapi.models.listing.b bVar7 = (in.swiggy.android.tejas.oldapi.models.listing.b) obj;
                bVar7.getClass();
                return Boolean.valueOf(Intrinsics.e(bVar7.getKey(), ((in.swiggy.android.feature.filters.viewmodel.d) obj2).z));
            case 21:
                androidx.constraintlayout.core.motion.utils.f fVar4 = (androidx.constraintlayout.core.motion.utils.f) obj2;
                List list3 = (List) obj;
                list3.getClass();
                if (!list3.isEmpty()) {
                    HashMap map2 = new HashMap();
                    map2.put("suspicious_libs", list3.toString());
                    ((in.swiggy.android.analytics.newrelic.b) fVar4.f9034g).a("found_suspicious_libs_event", map2);
                }
                return Unit.f87273a;
            case 22:
                Integer num = (Integer) obj;
                in.swiggy.android.feature.kycDownloader.l lVarV1 = ((KycDownloaderBottomSheetFragment) obj2).v1();
                num.getClass();
                lVarV1.f49231c = num.intValue();
                return Unit.f87273a;
            case 23:
                return LandingCollectionListingActivity.K0((LandingCollectionListingActivity) obj2, (d0) obj);
            case 24:
                in.swiggy.android.feature.rating.viewmodel.f fVar5 = (in.swiggy.android.feature.rating.viewmodel.f) obj2;
                if (((Boolean) obj).booleanValue() && ((in.swiggy.android.commons.utils.contextservice.b) fVar5.f50019h).J()) {
                    fVar5.T3();
                }
                return Unit.f87273a;
            case 25:
                in.swiggy.android.feature.search.searchbar.a aVar9 = (in.swiggy.android.feature.search.searchbar.a) obj2;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (bool.booleanValue() && aVar9.f50496i) {
                    aVar9.f50498k.f(aVar9.f50497j - 1);
                    aVar9.f50496i = false;
                } else if (aVar9.f50496i) {
                    aVar9.f50498k.f(aVar9.f50497j);
                }
                return Unit.f87273a;
            case 26:
                return WebviewActivity.N0((WebviewActivity) obj2, (d0) obj);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.feature.web.viewmodel.c cVar4 = (in.swiggy.android.feature.web.viewmodel.c) obj2;
                cVar4.B4();
                cVar4.C4();
                in.swiggy.android.feature.web.service.a aVar10 = cVar4.D;
                in.swiggy.android.commoninterfaces.l lVar = cVar4.R;
                if (lVar != null) {
                    ((in.swiggy.android.feature.web.service.e) aVar10).I(((in.swiggy.android.feature.web.a) lVar).f50660g, cVar4.C0);
                    return Unit.f87273a;
                }
                Intrinsics.l("webConstants");
                throw null;
            case 28:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new androidx.activity.compose.e((i) obj2, 13);
            default:
                ((in.swiggy.android.food.behaviour.b) obj2).f50777f.f(((Integer) obj).intValue());
                return Unit.f87273a;
        }
    }
}
