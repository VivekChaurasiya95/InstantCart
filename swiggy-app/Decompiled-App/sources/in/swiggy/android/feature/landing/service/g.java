package in.swiggy.android.feature.landing.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.v;
import androidx.compose.ui.text.font.w;
import androidx.compose.ui.text.h;
import androidx.compose.ui.text.s0;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.facebook.appevents.j;
import com.google.android.gms.ads.internal.client.b2;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.feature.calendar.CalendarBottomSheetFragment;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.n;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.feature.offerPopup.OfferPopup;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.outletselector.model.OutletSelectorBundle;
import in.swiggy.android.widget.rxcards.viewmodels.l;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f49310a;
    public final in.swiggy.android.feature.rating.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonapp_kit.feature.header.location.a f49311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f49312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fragment f49313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f49314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.feature.collection.service.g f49315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f49316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.b f49317i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f49318j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d0 f49319k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.menupage.d f49320l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.feature.payment.services.interfaces.a f49321m;
    public in.swiggy.android.commons.utils.contextservice.c n;
    public k o;
    public in.swiggy.android.analytics.interfaces.a p;
    public dagger.b q;
    public in.swiggy.android.deeplink.c r;
    public dagger.a s;
    public IFeatureFlags t;
    public final Lazy u;
    public in.swiggy.dls.componentkit.snackbar.helpers.e v;
    public in.swiggy.android.commonsui.swipeslider.e w;
    public in.swiggy.android.commonsui.bindingadapters.b x;
    public View y;
    public final in.swiggy.android.permission.e z;

    public g(Fragment fragment, c cVar, in.swiggy.android.feature.collection.service.g gVar, in.swiggy.android.commonapp_kit.feature.header.location.a aVar, in.swiggy.android.feature.rating.b bVar, in.swiggy.android.cartkit.interfaces.a aVar2) {
        fragment.getClass();
        aVar2.getClass();
        fragment.getClass();
        this.f49310a = fragment;
        this.b = bVar;
        this.f49311c = aVar;
        this.f49313e = fragment;
        this.f49314f = cVar;
        this.f49315g = gVar;
        this.f49316h = aVar2;
        this.u = LazyKt.lazy(new a(this, 1));
        this.z = new in.swiggy.android.permission.e(fragment, z.c("android.permission.RECORD_AUDIO"));
    }

    public final void a(in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar) {
        fVar.getClass();
        FragmentActivity activity = this.f49313e.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null && in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
            new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.commonsui.bindingadapters.b(this, fVar, appCompatActivity), 500L);
        }
    }

    public final void b(float f2) {
        c cVar = this.f49314f;
        if (cVar != null && (f2 <= 1.0f || f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            cVar.a().U.setAlpha(f2);
            cVar.a().V.setAlpha(1.0f - f2);
        }
        in.swiggy.android.feature.collection.service.g gVar = this.f49315g;
        if (gVar != null) {
            if (f2 <= 1.0f || f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                gVar.a().T1.setAlpha(1.0f - f2);
                gVar.a().U1.setAlpha(f2);
            }
        }
    }

    public final void c() {
        View view = this.y;
        in.swiggy.android.commonsui.swipeslider.e eVar = this.w;
        if (eVar != null && view != null) {
            view.removeCallbacks(eVar);
        }
        in.swiggy.android.commonsui.bindingadapters.b bVar = this.x;
        if (bVar != null && view != null) {
            view.removeCallbacks(bVar);
        }
        this.w = null;
        this.x = null;
        this.y = null;
    }

    public final void d() {
        this.f49316h.y();
    }

    public final void e() {
        c();
    }

    public final h f(String str) {
        str.getClass();
        in.swiggy.android.commonsui.view.fonts.d dVar = this.f49318j;
        if (dVar == null) {
            Intrinsics.l("fontService");
            throw null;
        }
        Typeface typefaceA = dVar.a(Font.DLSGilroyRegular);
        in.swiggy.android.commonsui.view.fonts.d dVar2 = this.f49318j;
        if (dVar2 == null) {
            Intrinsics.l("fontService");
            throw null;
        }
        Typeface typefaceA2 = dVar2.a(Font.DLSGilroyBold);
        typefaceA.getClass();
        typefaceA2.getClass();
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, str, "<b>", "</b>");
        androidx.compose.ui.text.d dVar3 = new androidx.compose.ui.text.d();
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar : arrayListC) {
            hVar.getClass();
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                dVar3.i(new s0(0L, 0L, null, null, null, new w(new i.c(typefaceA2, 14)), null, 0L, null, null, null, 0L, null, null, 65503));
                dVar3.c(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
            } else {
                dVar3.i(new s0(0L, 0L, null, null, null, new w(new i.c(typefaceA, 14)), null, 0L, null, null, null, 0L, null, null, 65503));
                dVar3.c(hVar.a());
            }
        }
        return dVar3.j();
    }

    public final void g(final in.swiggy.android.tejas.feature.listing.collection.model.g gVar, final Function0 function0) {
        gVar.getClass();
        final int i2 = 0;
        final int i3 = 1;
        in.swiggy.android.feature.collection.service.g gVar2 = this.f49315g;
        if (gVar2 != null) {
            gVar2.a().y.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.composer.feature.calendar.e(28, f(gVar.f()), gVar, new Function0(this) { // from class: in.swiggy.android.feature.landing.service.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i2;
                    Function0 function1 = function0;
                    in.swiggy.android.tejas.feature.listing.collection.model.g gVar3 = gVar;
                    switch (i4) {
                        case 0:
                            gVar3.getClass();
                            if (gVar3.g() != null) {
                                function1.invoke();
                            }
                            break;
                        default:
                            gVar3.getClass();
                            if (gVar3.g() != null) {
                                function1.invoke();
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            }), true, 1844532035));
        }
        c cVar = this.f49314f;
        if (cVar != null) {
            cVar.a().y.setContent(new androidx.compose.runtime.internal.f(new b(i2, f(gVar.f()), gVar, new Function0(this) { // from class: in.swiggy.android.feature.landing.service.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    Function0 function1 = function0;
                    in.swiggy.android.tejas.feature.listing.collection.model.g gVar3 = gVar;
                    switch (i4) {
                        case 0:
                            gVar3.getClass();
                            if (gVar3.g() != null) {
                                function1.invoke();
                            }
                            break;
                        default:
                            gVar3.getClass();
                            if (gVar3.g() != null) {
                                function1.invoke();
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            }), true, -1662422508));
        }
    }

    public final void h(long j2, String str, CalendarData calendarData) {
        str.getClass();
        Fragment fragment = this.f49313e;
        FragmentActivity activity = fragment.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null && in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
            CalendarBottomSheetFragment calendarBottomSheetFragment = new CalendarBottomSheetFragment();
            Bundle bundleU1 = CustomBottomSheetDialogFragment.u1(true, false, true);
            bundleU1.putSerializable("CALENDAR_DATA", calendarData);
            bundleU1.putBoolean("REFRESH_PAGE", fragment instanceof CollectionFragment);
            bundleU1.putLong("SELECTED_DATE", j2);
            bundleU1.putString("SCREEN_NAME", str);
            calendarBottomSheetFragment.setArguments(bundleU1);
            in.swiggy.android.dodineoutwidgets.di.a.M(calendarBottomSheetFragment, appCompatActivity.getSupportFragmentManager(), "CalendarBottomSheet", false);
        }
    }

    public final boolean i() {
        androidx.databinding.z zVar;
        View view;
        FragmentActivity activity = this.f49313e.getActivity();
        HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
        if (homeActivity != null) {
            if (((int) (((!homeActivity.w1().A.m() || (zVar = (androidx.databinding.z) homeActivity.w1().A.b) == null || (view = zVar.f10142e) == null) ? 0 : view.getHeight()) / (homeActivity.getResources().getDisplayMetrics().densityDpi / 160.0f))) > 0) {
                return true;
            }
        }
        return false;
    }

    public final void j(String str, ArrayList arrayList, HashMap map) {
        AppCompatActivity appCompatActivityO;
        str.getClass();
        if ((StringsKt.K(str, "http", false) || StringsKt.K(str, "swiggy://", false) || StringsKt.K(str, "swiggydiners://", false) || StringsKt.K(str, "swiggyirctc://", false) || StringsKt.K(str, "toing://", false)) && (appCompatActivityO = in.swiggy.android.widget.list.expandable.cta.di.a.O(this.f49313e)) != null) {
            Intent intent = new Intent(appCompatActivityO, (Class<?>) HomeActivity.class);
            intent.setAction("android.intent.action.VIEW");
            Uri uri = Uri.parse(str);
            intent.setData(uri != null ? in.swiggy.android.tejas.utils.e.b(uri, map) : null);
            if (arrayList != null) {
                intent.putExtra("parentData", arrayList);
            }
            intent.addFlags(603979776);
            in.swiggy.android.deeplink.c cVar = this.r;
            if (cVar != null) {
                cVar.a(intent, appCompatActivityO, true);
            } else {
                Intrinsics.l("deepLinkHandler");
                throw null;
            }
        }
    }

    public final void k(AddButtonConfiguration addButtonConfiguration, AnalyticsData analyticsData, MenuItem menuItem, Restaurant restaurant, Function0 function0) {
        restaurant.getClass();
        function0.getClass();
        FragmentManager parentFragmentManager = this.f49313e.getParentFragmentManager();
        int i2 = MenuItemDetailsBottomSheetV4Fragment.j2;
        in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, this.f49316h, false, null, null, function0, null, null, addButtonConfiguration, null, false, null, null, 191984), parentFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
    }

    public final void l(String str, String str2, long j2, FlowContext flowContext) {
        str2.getClass();
        in.swiggy.android.menupage.d dVar = this.f49320l;
        if (dVar == null) {
            Intrinsics.l("menuLaunchService");
            throw null;
        }
        FragmentActivity fragmentActivityRequireActivity = this.f49313e.requireActivity();
        fragmentActivityRequireActivity.getClass();
        in.swiggy.android.menupage.d.e(dVar, fragmentActivityRequireActivity, str, Boolean.FALSE, str2, null, null, null, null, j2, flowContext, null, Barcode.FORMAT_PDF417);
    }

    public final void m(RestaurantEntity restaurantEntity, Map map, in.swiggy.koordinates.core.e eVar, Map map2, l lVar) {
        restaurantEntity.getClass();
        eVar.getClass();
        Fragment fragment = this.f49313e;
        if (fragment.isRemoving()) {
            return;
        }
        Restaurant data = restaurantEntity.getData();
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("MenuOutletSelectorFragment");
        if ((fragmentFindFragmentByTag instanceof MenuOutletSelectorFragment ? (MenuOutletSelectorFragment) fragmentFindFragmentByTag : null) == null) {
            OutletSelectorBundle outletSelectorBundle = new OutletSelectorBundle(Double.valueOf(eVar.f85061a), Double.valueOf(eVar.b), data, "explore", map);
            MenuOutletSelectorFragment.d2.getClass();
            MenuOutletSelectorFragment menuOutletSelectorFragmentL = in.swiggy.android.commonapp.navigator.e.l(outletSelectorBundle);
            menuOutletSelectorFragmentL.Z1 = new org.jose4j.jwa.e(24, restaurantEntity, map2, lVar);
            menuOutletSelectorFragmentL.show(childFragmentManager, "MenuOutletSelectorFragment");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n() {
        Fragment fragment = this.f49313e;
        CollectionFragment collectionFragment = fragment instanceof CollectionFragment ? (CollectionFragment) fragment : null;
        if (collectionFragment != null) {
            ((in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d) collectionFragment.A0.getF87262a()).f50818f.observe(collectionFragment.getViewLifecycleOwner(), new m(new n(collectionFragment, 6)));
        }
    }

    public final void o(BusinessLine businessLine, String str) {
        str.getClass();
        businessLine.getClass();
        Fragment fragment = this.f49313e;
        FragmentActivity activity = fragment.getActivity();
        activity.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
        k kVar = this.o;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.p;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        SharedPreferences sharedPreferences = this.f49312d;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        b2 b2Var = new b2(appCompatActivity, kVar, aVar, str, sharedPreferences, AppType.Swiggy, (Function2) new LandingCollectionFragmentService$openVoiceSearchHalfCard$delegate$1(2, this, g.class, "handleVoiceSearchQuery", "handleVoiceSearchQuery(Ljava/lang/String;Ljava/lang/String;)V", 0), businessLine, (Function0) null, false, (j9) null, 3840);
        FragmentActivity activity2 = fragment.getActivity();
        AppCompatActivity appCompatActivity2 = activity2 instanceof AppCompatActivity ? (AppCompatActivity) activity2 : null;
        if (appCompatActivity2 != null) {
            com.airbnb.lottie.network.f fVar = new com.airbnb.lottie.network.f(appCompatActivity2, this.z);
            if (fVar.z()) {
                b2Var.d();
                return;
            }
            SharedPreferences sharedPreferences2 = this.f49312d;
            if (sharedPreferences2 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            if (Boolean.valueOf(sharedPreferences2.getBoolean("record_audio_permission_canbe_asked", true)).booleanValue()) {
                b2Var.b(fVar);
            } else {
                b2Var.c(fVar);
            }
        }
    }

    public final void p(int i2) {
        Context context = this.f49313e.getContext();
        if (context == null) {
            return;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(context, i2);
        ref$ObjectRef.f87429a = mediaPlayerCreate;
        if (mediaPlayerCreate != null) {
            mediaPlayerCreate.setOnCompletionListener(new in.swiggy.android.discovery.services.h(ref$ObjectRef, 1));
        }
        MediaPlayer mediaPlayer = (MediaPlayer) ref$ObjectRef.f87429a;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    public final void q(boolean z) {
        com.facebook.appevents.cloudbridge.c m2Var;
        boolean zC = j.C(Boolean.valueOf(z));
        FragmentActivity activity = this.f49310a.getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        View decorView = window != null ? window.getDecorView() : null;
        if (window == null || decorView == null) {
            return;
        }
        v vVar = new v(decorView);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            m2Var = new o2(window, vVar);
        } else if (i2 >= 30) {
            m2Var = new n2(window, vVar);
        } else {
            m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
        }
        m2Var.B();
        m2Var.Z(zC);
    }

    public final void r(PopupInfo popupInfo, String str, String str2) {
        FragmentActivity activity;
        str.getClass();
        popupInfo.getClass();
        Fragment fragment = this.f49313e;
        if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment) && (activity = fragment.getActivity()) != null && activity.getSupportFragmentManager().findFragmentByTag("OfferInfoPopupFragment") == null) {
            OfferPopup offerPopup = new OfferPopup(popupInfo, str, str2);
            OfferInfoPopupFragment offerInfoPopupFragment = new OfferInfoPopupFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("offer_popup_data", offerPopup);
            offerInfoPopupFragment.setArguments(bundle);
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.M(offerInfoPopupFragment, supportFragmentManager, "OfferInfoPopupFragment", true);
        }
    }

    public final void s(in.swiggy.matchhours_kit.state.f fVar) {
        MatchHourFloatyView matchHourFloatyViewB1;
        fVar.getClass();
        Fragment fragment = this.f49313e;
        if (fragment instanceof LandingCollectionFragment) {
            MatchHourFloatyView matchHourFloatyViewA1 = ((LandingCollectionFragment) fragment).A1();
            if (matchHourFloatyViewA1 != null) {
                matchHourFloatyViewA1.u(fVar);
                return;
            }
            return;
        }
        if (!(fragment instanceof CollectionFragment) || (matchHourFloatyViewB1 = ((CollectionFragment) fragment).B1()) == null) {
            return;
        }
        matchHourFloatyViewB1.u(fVar);
    }
}
