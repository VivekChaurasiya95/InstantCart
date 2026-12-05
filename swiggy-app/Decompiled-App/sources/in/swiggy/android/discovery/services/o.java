package in.swiggy.android.discovery.services;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.foundation.pager.h0;
import androidx.compose.runtime.b3;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import com.airbnb.lottie.d0;
import com.google.android.gms.ads.internal.client.b2;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.scenes.ScenesState;
import in.swiggy.android.categoryTab.TopNavigationTabBarV2;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.a2;
import in.swiggy.android.commonapp.databinding.c1;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commonapp.databinding.i3;
import in.swiggy.android.commonapp.databinding.j4;
import in.swiggy.android.commonapp.databinding.o0;
import in.swiggy.android.commonapp.databinding.r0;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.discovery.sheets.LiteModeHalfCardFragment;
import in.swiggy.android.discovery.usecases.i1;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.address.dormantNudges.DormantAddressNudgeFragment;
import in.swiggy.android.feature.address.smartNudges.SmartNudgeLoudFragment;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.feature.collection.HeaderAppearance;
import in.swiggy.android.feature.collection.n0;
import in.swiggy.android.feature.collection.s0;
import in.swiggy.android.feature.collection.x0;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment;
import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.feature.offerPopup.OfferPopup;
import in.swiggy.android.feature.offers.newsortfilter.FilterBottomSheetDiscoveryFragment;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.locationgps.LocationGPSHalfcardFragment;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListHalfCardFragment;
import in.swiggy.android.instamart.utils.VideoPopupState;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamartcommons.fragments.ItemPassInvalidHalfCardFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayBundle;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.mndutils.locationhalfcard.LocationGPSFragmentDataHolder;
import in.swiggy.android.mndutils.model.LiteModeConfig;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModePopupInfo;
import in.swiggy.android.view.SwiggyToolbar;
import in.swiggy.dls.componentkit.tabs.TabsComponent;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import okhttp3.HttpUrl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements in.swiggy.android.mndutils.interfaces.s {
    public final Lazy A;
    public in.swiggy.dls.componentkit.snackbar.helpers.e B;
    public dagger.a C;
    public dagger.a D;
    public final in.swiggy.android.mndutils.interfaces.t E;
    public String F;
    public final in.swiggy.android.permission.e G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f42409a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f42410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f42411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f42412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f42413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f42414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f42415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f42416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.apputils.c0 f42417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.a f42418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f42419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f42420m;
    public dagger.a n;
    public dagger.a o;
    public dagger.a p;
    public in.swiggy.android.commonapp.navigator.e q;
    public dagger.a r;
    public Optional s;
    public dagger.a t;
    public dagger.b u;
    public MutableLiveData v;
    public dagger.a w;
    public dagger.a x;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b y;
    public dagger.a z;

    public o(Fragment fragment, dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5, dagger.a aVar6, dagger.a aVar7, dagger.a aVar8, dagger.a aVar9, in.swiggy.android.apputils.c0 c0Var, dagger.a aVar10) {
        fragment.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        aVar7.getClass();
        aVar8.getClass();
        aVar9.getClass();
        c0Var.getClass();
        aVar10.getClass();
        this.f42409a = fragment;
        this.b = aVar;
        this.f42410c = aVar2;
        this.f42411d = aVar3;
        this.f42412e = aVar4;
        this.f42413f = aVar5;
        this.f42414g = aVar6;
        this.f42415h = aVar8;
        this.f42416i = aVar9;
        this.f42417j = c0Var;
        this.f42418k = aVar10;
        this.A = LazyKt.lazy(new f(this, 0));
        HomeActivity homeActivityQ = in.swiggy.android.widget.list.expandable.cta.di.a.Q(fragment);
        this.E = homeActivityQ != null ? (in.swiggy.android.mndutils.interfaces.t) homeActivityQ.u1().get() : null;
        this.F = "ux4-home-page";
        this.G = new in.swiggy.android.permission.e(fragment, kotlin.collections.z.c("android.permission.RECORD_AUDIO"));
    }

    public static String C(Nudge nudge) {
        String str = nudge.f60499e;
        if (str == null) {
            str = "";
        }
        return androidx.camera.camera2.internal.l.q("{\"target_address_id\":\"", str, "\",\"target_screen\":\"", nudge.f60501g.name(), "\"}");
    }

    public static void g1(MatchHourFloatyView matchHourFloatyView, boolean z) {
        if (matchHourFloatyView.getVisibility() == 0) {
            matchHourFloatyView.t(null);
            if (z) {
                return;
            }
            androidx.work.impl.utils.a.f(matchHourFloatyView, false);
        }
    }

    public final void A() {
        FragmentActivity activity;
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.discovery.interfaces.a aVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.a ? (in.swiggy.android.discovery.interfaces.a) parentFragment : null;
        if (aVar == null || (activity = ((CollectionViewPagerFragment) aVar).getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    public final void A0(boolean z) {
        com.facebook.appevents.cloudbridge.c m2Var;
        Fragment fragment = this.f42409a;
        DiscoveryFragment discoveryFragment = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
        if (discoveryFragment != null && in.swiggy.android.dish.dishviewmodels.s.H(discoveryFragment.B1())) {
            z = !in.swiggy.android.menu.header.s.w(((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).X4().c());
        }
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Window window = fragmentActivityRequireActivity != null ? fragmentActivityRequireActivity.getWindow() : null;
        View decorView = window != null ? window.getDecorView() : null;
        if (window != null && decorView != null) {
            androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(decorView);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i2 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.B();
            m2Var.Z(z);
        }
        HomeActivity homeActivityQ = in.swiggy.android.widget.list.expandable.cta.di.a.Q(fragment);
        if (homeActivityQ != null) {
            homeActivityQ.S1(Boolean.valueOf(z));
        }
    }

    public final void B(boolean z) {
        Fragment fragment = this.f42409a;
        fragment.getClass();
        LayoutInflater.Factory activity = fragment.getActivity();
        in.swiggy.android.commoninterfaces.g gVar = activity instanceof in.swiggy.android.commoninterfaces.g ? (in.swiggy.android.commoninterfaces.g) activity : null;
        if (gVar != null) {
            HomeActivity homeActivity = (HomeActivity) gVar;
            homeActivity.v1().B3.f(!z);
            homeActivity.v1().D5();
            homeActivity.v1().y5();
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x020c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(List list) throws Throwable {
        List arrayList;
        boolean zE;
        Throwable th;
        String str;
        ArrayList arrayList2;
        ObservableInt observableIntB1;
        i3 i3VarA1;
        TabsComponent tabsComponent;
        String string;
        int iIntValue;
        TextStyleV2 textStyleV2L0;
        TextStyleV2 textStyleV2L1;
        StrokeDetails selectedStrokeDetails;
        StrokeDetails unselectedStrokeDetails;
        StrokeDetails selectedStrokeDetails2;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        String string2;
        Uri uri;
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        Throwable th2 = null;
        in.swiggy.android.mndutils.interfaces.w wVar = parentFragment instanceof in.swiggy.android.mndutils.interfaces.w ? (in.swiggy.android.mndutils.interfaces.w) parentFragment : null;
        if (wVar != null) {
            CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) wVar;
            n0 n0VarS3 = ((s0) collectionViewPagerFragment.u1()).S3();
            boolean zV3 = ((s0) collectionViewPagerFragment.u1()).S3().V3();
            Pair pair = zV3 ? new Pair("headerAppearance", HeaderAppearance.HEADERLESS_DARK_ICONS.getValue()) : null;
            dagger.a aVar = collectionViewPagerFragment.C1;
            if (aVar == null) {
                Intrinsics.l("tabsUseCaseHandler");
                throw null;
            }
            x0 x0Var = (x0) aVar.get();
            x0Var.getClass();
            int i2 = 10;
            if (list == null) {
                arrayList = null;
            } else if (zV3) {
                List<BottomBarEntity> list2 = list;
                ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                for (BottomBarEntity bottomBarEntity : list2) {
                    String link = bottomBarEntity.getData().getCta().getLink();
                    if (link == null || link.length() == 0) {
                        zE = false;
                    } else {
                        try {
                            zE = Intrinsics.e(Uri.parse(link).getScheme(), "swiggydiners");
                        } catch (Exception unused) {
                            zE = false;
                        }
                    }
                    if (zE) {
                        link = link != null ? x0Var.f48271a.e(link) : null;
                    }
                    if (link != null && pair != null) {
                        link = Uri.parse(link).buildUpon().appendQueryParameter((String) pair.f87263a, (String) pair.b).build().toString();
                    }
                    arrayList3.add(BottomBarEntity.copy$default(bottomBarEntity, BottomBarInfo.copy$default(bottomBarEntity.getData(), null, null, null, null, null, null, null, CTA.copy$default(bottomBarEntity.getData().getCta(), link, null, null, null, null, null, null, null, null, null, null, null, 4094, null), null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -129, 3, null), null, null, null, null, 30, null));
                }
                arrayList = new ArrayList(arrayList3);
            } else {
                arrayList = list;
            }
            ObservableInt observableInt = n0VarS3.v;
            n0VarS3.f48088m.clear();
            n0VarS3.q = null;
            n0VarS3.p = null;
            n0VarS3.n = null;
            List list3 = arrayList;
            String str2 = "";
            if (list3 == null || list3.isEmpty()) {
                th = null;
                str = "";
                n0VarS3.Y3(false, false);
            } else {
                Bundle bundle = n0VarS3.f57508a;
                if (bundle != null && bundle.getBoolean("excludePageTabs")) {
                    n0VarS3.Y3(false, false);
                } else if (arrayList.size() < 2) {
                    n0VarS3.Y3(false, false);
                    if (n0VarS3.V3()) {
                        n0VarS3.n = arrayList;
                        n0VarS3.f48086k.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.discovery.pager.a(0)));
                        observableInt.f(3);
                    }
                } else {
                    n0VarS3.n = arrayList;
                    if (n0VarS3.V3()) {
                        try {
                            Bundle bundle2 = n0VarS3.f57508a;
                            if (bundle2 == null || (string2 = bundle2.getString("deeplink")) == null || (uri = Uri.parse(string2)) == null || (string = uri.getQueryParameter("selected")) == null) {
                                Bundle bundle3 = n0VarS3.f57508a;
                                string = bundle3 != null ? bundle3.getString("selected") : null;
                            }
                        } catch (Exception unused2) {
                        }
                        if (string != null) {
                            Iterator it = arrayList.iterator();
                            int i3 = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    i3 = -1;
                                    break;
                                }
                                String title = ((BottomBarEntity) it.next()).getData().getTitle();
                                if (title != null && title.equalsIgnoreCase(string)) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            Integer numValueOf = Integer.valueOf(i3);
                            if (i3 < 0) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = 0;
                            }
                        } else {
                            iIntValue = 0;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = n0VarS3.f48085j;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511);
                        in.swiggy.android.commonsui.utils.dls.i iVar = n0VarS3.f48084i;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVarB2 = in.swiggy.android.commonsui.utils.dls.i.b(iVar, null, null, 3);
                        List list4 = arrayList;
                        ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(list4, 10));
                        Iterator it2 = list4.iterator();
                        int i4 = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                Throwable th3 = th2;
                                kotlin.collections.a0.p();
                                throw th3;
                            }
                            BottomBarInfo data = ((BottomBarEntity) next).getData();
                            String title2 = data.getTitle();
                            Throwable th4 = th2;
                            String str3 = title2 == null ? str2 : title2;
                            LabelFont selectedTextStyle = data.getSelectedTextStyle();
                            if (selectedTextStyle == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(selectedTextStyle, DlsFontV2.V2Subheading1NeutralBlack)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                                textStyleV2L0 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                            }
                            LabelFont unselectedTextStyle = data.getUnselectedTextStyle();
                            if (unselectedTextStyle == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(unselectedTextStyle, DlsFontV2.V2Subheading1NeutralBlack)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                textStyleV2L1 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                            }
                            h0 h0Var = new h0(n0VarS3, i4, i2);
                            String selectedAssetId = data.getSelectedAssetId();
                            Iterator it3 = it2;
                            in.swiggy.dls.componentkit.tabs.e eVar = new in.swiggy.dls.componentkit.tabs.e(selectedAssetId == null ? str2 : selectedAssetId, new in.swiggy.android.dls.imageloading.a(aVarB, aVarB2), in.swiggy.android.commonapp.g.placeholder_snack);
                            String unSelectedAssetId = data.getUnSelectedAssetId();
                            if (unSelectedAssetId == null) {
                                unSelectedAssetId = str2;
                            }
                            in.swiggy.dls.componentkit.tabs.e eVar2 = new in.swiggy.dls.componentkit.tabs.e(unSelectedAssetId, new in.swiggy.android.dls.imageloading.a(aVarB, aVarB2), in.swiggy.android.commonapp.g.placeholder_snack);
                            com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b(TextColor.TEXT_COLOR_BUTTON_SECONDARY, TextColor.TEXT_COLOR_MED_EMPHASIS);
                            TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                            in.swiggy.dls.componentkit.tabs.o oVar = new in.swiggy.dls.componentkit.tabs.o(str2, bVar, new com.google.net.cronet.okhttptransport.b(textStyleV2, textStyleV2));
                            int iF = in.swiggy.android.dlsutils.e.f(data.getSelectedTextColor(), "button_background_primary");
                            String str4 = str2;
                            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                            in.swiggy.android.commonsui.utils.dls.a aVar2 = aVarB;
                            in.swiggy.dls.componentkit.tabs.o oVar2 = new in.swiggy.dls.componentkit.tabs.o(str3, new com.google.net.cronet.okhttptransport.b(in.swiggy.android.dlsutils.e.g(iF, textColor), in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(data.getUnSelectedTextColor(), "button_background_primary"), textColor)), new com.google.net.cronet.okhttptransport.b(textStyleV2L0, textStyleV2L1));
                            TextColor textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(data.getSelectedBackgroundColor(), "button_background_primary"), textColor);
                            TextColor textColorG2 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(data.getUnselectedBackgroundColor(), "button_background_primary"), textColor);
                            BottomBarItemThemeConfig lightThemeConfigs = data.getLightThemeConfigs();
                            String hexColor = (lightThemeConfigs == null || (selectedStrokeDetails2 = lightThemeConfigs.getSelectedStrokeDetails()) == null) ? th4 : selectedStrokeDetails2.getHexColor();
                            CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
                            CardThemeColor cardThemeColorA = in.swiggy.android.dlsutils.a.a(hexColor, cardThemeColor);
                            BottomBarItemThemeConfig lightThemeConfigs2 = data.getLightThemeConfigs();
                            in.swiggy.dls.componentkit.tabs.l lVar = new in.swiggy.dls.componentkit.tabs.l(textColorG, null, textColorG2, null, cardThemeColorA, in.swiggy.android.dlsutils.a.a((lightThemeConfigs2 == null || (unselectedStrokeDetails = lightThemeConfigs2.getUnselectedStrokeDetails()) == null) ? th4 : unselectedStrokeDetails.getHexColor(), cardThemeColor), null, 74);
                            boolean z = i4 == iIntValue;
                            BottomBarItemThemeConfig lightThemeConfigs3 = data.getLightThemeConfigs();
                            arrayList4.add(new in.swiggy.dls.componentkit.tabs.j(oVar, oVar2, lVar, eVar, eVar2, z, h0Var, h0Var, new in.swiggy.dls.componentkit.tabs.p((lightThemeConfigs3 == null || (selectedStrokeDetails = lightThemeConfigs3.getSelectedStrokeDetails()) == null) ? th4 : Integer.valueOf((int) (selectedStrokeDetails.getWidth() * Resources.getSystem().getDisplayMetrics().density)))));
                            i2 = 10;
                            th2 = th4;
                            i4 = i5;
                            it2 = it3;
                            str2 = str4;
                            aVarB = aVar2;
                        }
                        th = th2;
                        str = str2;
                        TextColor textColor2 = TextColor.COLOR_BACKGROUND_SECONDARY;
                        in.swiggy.android.mvvm.services.k kVar = n0VarS3.f48083h;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw th;
                        }
                        n0VarS3.u = new in.swiggy.dls.componentkit.tabs.h(arrayList4, textColor2, Integer.valueOf(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_4dp)), null, 8);
                        n0VarS3.X3(iIntValue);
                        n0VarS3.Y3(false, true);
                        observableInt.f(3);
                    } else {
                        th = null;
                        str = "";
                        n0VarS3.W3(arrayList);
                        n0VarS3.Y3(true, false);
                    }
                }
                th = null;
                str = "";
            }
            in.swiggy.dls.componentkit.tabs.h hVar = ((s0) collectionViewPagerFragment.u1()).S3().u;
            if (hVar != null && ((s0) collectionViewPagerFragment.u1()).S3().t.b && (i3VarA1 = collectionViewPagerFragment.A1()) != null && (tabsComponent = i3VarA1.w) != null) {
                tabsComponent.setDataModel(hVar);
            }
            in.swiggy.android.discovery.reorder.n nVar = ((s0) collectionViewPagerFragment.u1()).f48155f;
            String str5 = ((s0) collectionViewPagerFragment.u1()).f48154e.b;
            nVar.b(str5 == null ? str : str5);
            if (!collectionViewPagerFragment.T1 && (observableIntB1 = collectionViewPagerFragment.B1()) != null) {
                observableIntB1.f(((s0) collectionViewPagerFragment.u1()).R3());
            }
            in.swiggy.android.analytics.interfaces.a aVarC1 = collectionViewPagerFragment.C1();
            String strJ = ((s0) collectionViewPagerFragment.u1()).j();
            if (list != null) {
                List list5 = list;
                arrayList2 = new ArrayList(kotlin.collections.b0.q(list5, 10));
                Iterator it4 = list5.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(String.valueOf(((BottomBarEntity) it4.next()).getData().getTitle()));
                }
            } else {
                arrayList2 = th;
            }
            in.swiggy.android.analytics.gtm.c cVarS = aVarC1.s(strJ, "impression-page-tab", "-", 9999, JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("page_tab", String.valueOf(arrayList2)))), p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, ((s0) collectionViewPagerFragment.u1()).S3().R3()), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, String.valueOf(((s0) collectionViewPagerFragment.u1()).o)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "null")));
            if (cVarS != null) {
                collectionViewPagerFragment.C1().a(cVarS);
            }
        }
    }

    public final void C0(final in.swiggy.android.mndutils.model.m mVar) {
        SwiggyToolbar swiggyToolbar;
        ViewStub viewStub;
        z0 z0Var;
        androidx.compose.runtime.internal.b bVar;
        mVar.getClass();
        if (D0()) {
            return;
        }
        Fragment fragment = this.f42409a;
        DiscoveryFragment discoveryFragment = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
        androidx.databinding.z zVar = (discoveryFragment == null || (z0Var = (z0) discoveryFragment.t1()) == null || (bVar = z0Var.A) == null) ? null : (androidx.databinding.z) bVar.b;
        a1 a1Var = zVar instanceof a1 ? (a1) zVar : null;
        androidx.compose.runtime.internal.b bVar2 = a1Var != null ? a1Var.x : null;
        if (bVar2 != null && (viewStub = (ViewStub) bVar2.f6552a) != null) {
            viewStub.inflate();
        }
        androidx.databinding.z zVar2 = bVar2 != null ? (androidx.databinding.z) bVar2.b : null;
        j4 j4Var = zVar2 instanceof j4 ? (j4) zVar2 : null;
        if (j4Var == null || (swiggyToolbar = j4Var.w) == null) {
            return;
        }
        swiggyToolbar.setTitle(mVar.f57221a);
        swiggyToolbar.W.y.setVisibility(8);
        swiggyToolbar.setSearchNavigationClickListener(new io.reactivex.functions.a() { // from class: in.swiggy.android.discovery.services.l
            @Override // io.reactivex.functions.a
            public final void run() {
                ArrayList arrayList;
                o oVar = this.f42406a;
                Fragment fragment2 = oVar.f42409a;
                DiscoveryFragment discoveryFragment2 = fragment2 instanceof DiscoveryFragment ? (DiscoveryFragment) fragment2 : null;
                if (discoveryFragment2 != null) {
                    if (discoveryFragment2.B1().c() == BusinessLine.Instamart) {
                        HashMap map = new HashMap();
                        String strS = discoveryFragment2.B1().s();
                        dagger.a aVar = oVar.f42414g;
                        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.get();
                        Object obj = oVar.f42415h.get();
                        obj.getClass();
                        String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
                        if (strF == null) {
                            strF = "";
                        }
                        ((in.swiggy.android.analytics.interfaces.a) aVar.get()).d(aVar2.v(9999, strS, "click-search", "-", p0.g(new Pair("storeId", strF), new Pair("bl", "IM"))));
                        map.put("screenName", discoveryFragment2.B1().s());
                        arrayList = new ArrayList();
                        arrayList.add(map);
                    } else {
                        arrayList = null;
                    }
                    dagger.a aVar3 = discoveryFragment2.y1;
                    if (aVar3 == null) {
                        Intrinsics.l("clickNavigatorService");
                        throw null;
                    }
                    a aVar4 = (a) aVar3.get();
                    if (aVar4 != null) {
                        mVar.getClass();
                        aVar4.c("swiggy://stores/instamart/search", arrayList, null);
                    }
                }
            }
        });
        String str = mVar.b;
        if (str == null) {
            swiggyToolbar.W.D.setVisibility(8);
            swiggyToolbar.setSubtitle("");
            return;
        }
        swiggyToolbar.setSubtitle(str);
        Integer num = mVar.f57222c;
        if (num != null) {
            swiggyToolbar.setSubtitleIcon(num.intValue());
        } else {
            swiggyToolbar.W.D.setVisibility(8);
        }
    }

    public final void D(String str) {
        in.swiggy.android.permission.e eVar;
        in.swiggy.android.permission.c cVar;
        str.getClass();
        dagger.a aVar = this.f42419l;
        if (aVar == null) {
            Intrinsics.l("locationComponentService");
            throw null;
        }
        in.swiggy.android.fragmentservices.impl.e eVar2 = (in.swiggy.android.fragmentservices.impl.e) aVar.get();
        f fVar = new f(this, 4);
        eVar2.getClass();
        eVar2.f51558f = true;
        eVar2.f51557e = fVar;
        eVar2.f51559g = str;
        in.swiggy.android.analytics.interfaces.a aVar2 = eVar2.b;
        aVar2.a(aVar2.t("onboarding-screen", "impression-location-permission-dialog", "-", 9999));
        WeakReference weakReference = eVar2.f51560h;
        if (weakReference == null || (eVar = (in.swiggy.android.permission.e) weakReference.get()) == null || (cVar = eVar.f62154d) == null) {
            return;
        }
        cVar.invoke();
    }

    public final boolean D0() {
        dagger.a aVar = this.p;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).a())) {
            return false;
        }
        Fragment fragment = this.f42409a;
        DiscoveryFragment discoveryFragment = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
        if (discoveryFragment == null) {
            return false;
        }
        return in.swiggy.android.dish.dishviewmodels.s.O(discoveryFragment.B1());
    }

    public final in.swiggy.android.commonapp.navigator.c E() {
        Optional optional = this.s;
        if (optional == null) {
            Intrinsics.l("discoveryFragmentNavigator");
            throw null;
        }
        if (!optional.isPresent()) {
            return null;
        }
        Optional optional2 = this.s;
        if (optional2 != null) {
            return (in.swiggy.android.commonapp.navigator.c) optional2.get();
        }
        Intrinsics.l("discoveryFragmentNavigator");
        throw null;
    }

    public final void E0(String str) {
        q0(new i(0, this, str));
    }

    public final String F() {
        in.swiggy.android.mvvm.home.services.j jVar;
        HomeActivity homeActivityQ = in.swiggy.android.widget.list.expandable.cta.di.a.Q(this.f42409a);
        return (homeActivityQ == null || (jVar = (in.swiggy.android.mvvm.home.services.j) homeActivityQ.t1().get()) == null) ? "" : jVar.d();
    }

    public final void F0() throws JSONException {
        LifecycleOwner lifecycleOwner = this.f42409a;
        in.swiggy.android.discovery.interfaces.d dVar = lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.d ? (in.swiggy.android.discovery.interfaces.d) lifecycleOwner : null;
        if (dVar != null) {
            FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) dVar;
            if (in.swiggy.android.blpathways.e.G) {
                return;
            }
            FoodPmmOrchestrator$PmmType foodPmmOrchestrator$PmmType = FoodPmmOrchestrator$PmmType.PATHWAYS;
            in.swiggy.android.discovery.pmm.a aVar = in.swiggy.android.discovery.pmm.a.f42307a;
            if (aVar.a(foodPmmOrchestrator$PmmType)) {
                androidx.databinding.z zVar = (androidx.databinding.z) ((in.swiggy.android.food.databinding.k) foodDiscoveryFragment.t1()).G.b;
                in.swiggy.android.food.databinding.a aVar2 = zVar instanceof in.swiggy.android.food.databinding.a ? (in.swiggy.android.food.databinding.a) zVar : null;
                if (aVar2 == null) {
                    aVar.e(foodPmmOrchestrator$PmmType);
                    return;
                }
                in.swiggy.android.mndutils.interfaces.t tVar = foodDiscoveryFragment.U1;
                if (tVar == null) {
                    aVar.e(foodPmmOrchestrator$PmmType);
                    return;
                }
                Context context = aVar2.x.getContext();
                context.getClass();
                in.swiggy.android.blpathways.tutorial.g gVar = new in.swiggy.android.blpathways.tutorial.g(context);
                gVar.setTag("bl_pathways_ftue_overlay");
                gVar.setClickable(true);
                gVar.setFocusable(true);
                foodDiscoveryFragment.l2 = gVar;
                in.swiggy.android.blpathways.tutorial.a aVar3 = (in.swiggy.android.blpathways.tutorial.a) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).q4().D.getF87262a();
                Object obj = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).N4().get();
                obj.getClass();
                in.swiggy.android.clusterwidget.masthead.b bVar = (in.swiggy.android.clusterwidget.masthead.b) obj;
                int iA = bVar.a();
                in.swiggy.android.clusterwidget.masthead.d dVar2 = bVar.f31242k;
                int iB = (iA - (dVar2 != null ? dVar2.b() : 0)) - ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).f50966e.n(in.swiggy.android.commonsui.ui.g.dimen_13dp);
                in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) tVar;
                oVar.x0(gVar);
                if (gVar.getParent() == null || !in.swiggy.android.discovery.pmm.a.f(foodPmmOrchestrator$PmmType)) {
                    oVar.r0(gVar);
                    foodDiscoveryFragment.l2 = null;
                    aVar.e(foodPmmOrchestrator$PmmType);
                    return;
                }
                in.swiggy.android.blpathways.e.G = true;
                in.swiggy.android.food.pathways.e eVar = foodDiscoveryFragment.Z1;
                if (eVar != null) {
                    eVar.d();
                }
                foodDiscoveryFragment.Z1 = null;
                ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).e6(true);
                aVar3.getClass();
                com.airbnb.lottie.n.k(gVar.getContext(), aVar3.f30615c.f30649a);
                in.swiggy.android.blpathways.e eVarQ4 = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).q4();
                Lazy lazy = eVarQ4.E;
                in.swiggy.android.tejas.feature.blpathways.model.a aVar4 = eVarQ4.y;
                if (aVar4 != null) {
                    ((in.swiggy.android.blpathways.viewmodel.h) lazy.getF87262a()).h4(aVar4, eVarQ4.z);
                }
                in.swiggy.android.blpathways.viewmodel.h hVar = (in.swiggy.android.blpathways.viewmodel.h) lazy.getF87262a();
                View view = aVar2.w.f10142e;
                view.getClass();
                gVar.n(hVar, view, aVar3, iB, new in.swiggy.android.feature.collection.compose.b(12, tVar, gVar, foodDiscoveryFragment));
                in.swiggy.android.blpathways.e eVarQ5 = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).q4();
                SharedPreferences sharedPreferences = eVarQ5.n;
                Lazy lazy2 = eVarQ5.E;
                ObservableArrayList observableArrayList = ((in.swiggy.android.blpathways.viewmodel.h) lazy2.getF87262a()).v;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : observableArrayList) {
                    if (obj2 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                        arrayList.add(obj2);
                    }
                }
                int size = arrayList.size();
                int i2 = sharedPreferences.getInt("bl_pathways_ftue_frequency_key", 0);
                in.swiggy.android.blpathways.viewmodel.h hVar2 = (in.swiggy.android.blpathways.viewmodel.h) lazy2.getF87262a();
                in.swiggy.android.blpathways.analytics.a aVar5 = hVar2.q;
                String str = hVar2.B;
                aVar5.getClass();
                str.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("total_tabs_count", size);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                Map mapG = p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, aVar5.b), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str));
                in.swiggy.android.analytics.interfaces.a aVar6 = aVar5.f30520a;
                if (aVar6 != null) {
                    aVar6.a(aVar6.s("food-page", "pathways_onboarding", "pmm_takeover", 0, string, mapG));
                }
                sharedPreferences.edit().putInt("bl_pathways_ftue_frequency_key", i2 + 1).apply();
            }
        }
    }

    public final dagger.a G() {
        dagger.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void G0(int i2, String str, long j2) {
        str.getClass();
        LifecycleOwner lifecycleOwner = this.f42409a;
        in.swiggy.android.discovery.interfaces.d dVar = lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.d ? (in.swiggy.android.discovery.interfaces.d) lifecycleOwner : null;
        if (dVar != null) {
            FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) dVar;
            androidx.databinding.z zVar = (androidx.databinding.z) ((in.swiggy.android.food.databinding.k) foodDiscoveryFragment.t1()).G.b;
            in.swiggy.android.food.databinding.a aVar = zVar instanceof in.swiggy.android.food.databinding.a ? (in.swiggy.android.food.databinding.a) zVar : null;
            if (aVar == null) {
                return;
            }
            in.swiggy.android.food.pathways.e eVar = foodDiscoveryFragment.Z1;
            if (eVar != null) {
                eVar.d();
            }
            FrameLayout frameLayout = aVar.E;
            frameLayout.getClass();
            View view = aVar.w.f10142e;
            view.getClass();
            ObservableBoolean observableBoolean = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).q4().e().w;
            ObservableField observableField = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).U5;
            in.swiggy.android.food.pathways.e eVar2 = new in.swiggy.android.food.pathways.e(frameLayout, view, observableBoolean, observableField, str, j2, i2, new in.swiggy.android.food.fragment.b(foodDiscoveryFragment, 1));
            androidx.databinding.b bVar = eVar2.q;
            observableBoolean.z(bVar);
            observableField.z(bVar);
            if (!eVar2.f50993m) {
                in.swiggy.android.food.pathways.d dVar2 = eVar2.s;
                frameLayout.removeCallbacks(dVar2);
                frameLayout.post(dVar2);
            }
            foodDiscoveryFragment.Z1 = eVar2;
        }
    }

    public final dagger.a H() {
        dagger.a aVar = this.t;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final void H0(in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar) {
        aVar.getClass();
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) tVar;
            in.swiggy.android.mvvm.home.services.j jVar = oVar.b;
            if (((in.swiggy.android.crosspollination.feature.bottommediasheet.g) jVar.t.getF87262a()).f39147f) {
                return;
            }
            ((in.swiggy.android.feature.dbbpopup.provider.g) jVar.s.getF87262a()).b(aVar, oVar.s());
        }
    }

    public final dagger.a I() {
        dagger.a aVar = this.o;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final void I0(String str) {
        str.getClass();
        View view = this.f42409a.getView();
        if (view == null) {
            return;
        }
        new androidx.compose.foundation.lazy.staggeredgrid.j(view, new in.swiggy.dls.common_component_kit.model.l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(str);
    }

    public final void J(int i2, int i3, boolean z) {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4;
        View viewFindViewById;
        in.swiggy.android.mvvm.home.viewmodel.w wVarV2;
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT5;
        boolean z2 = this.f42409a instanceof in.swiggy.android.discovery.interfaces.b;
        Integer numValueOf = null;
        numValueOf = null;
        numValueOf = null;
        numValueOf = null;
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (z2) {
            if (tVar != null) {
                AppCompatActivity appCompatActivity = ((in.swiggy.android.mvvm.home.services.o) tVar).f57674a;
                HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
                if (homeActivity == null || (wVarV2 = homeActivity.v1()) == null || (c0VarT5 = wVarV2.T4()) == null) {
                    return;
                }
                c0VarT5.p.f(i2);
                c0VarT5.s.f(1.0f - kotlin.ranges.r.c((-i2) / Math.max(1, i3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
                return;
            }
            return;
        }
        if (tVar != null) {
            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) tVar;
            AppCompatActivity appCompatActivity2 = oVar.f57674a;
            HomeActivity homeActivity2 = appCompatActivity2 instanceof HomeActivity ? (HomeActivity) appCompatActivity2 : null;
            if (homeActivity2 == null || (wVarV1 = homeActivity2.v1()) == null || (c0VarT4 = wVarV1.T4()) == null) {
                return;
            }
            if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar.r().get())).D()) {
                HomeActivity homeActivity3 = (HomeActivity) appCompatActivity2;
                int identifier = homeActivity3.getResources().getIdentifier("top_navigation_tab_bar_v2", "id", homeActivity3.getPackageName());
                if (identifier != 0 && (viewFindViewById = homeActivity3.w1().J.getRootView().findViewById(identifier)) != null) {
                    TopNavigationTabBarV2 topNavigationTabBarV2 = viewFindViewById instanceof TopNavigationTabBarV2 ? (TopNavigationTabBarV2) viewFindViewById : null;
                    if (topNavigationTabBarV2 != null) {
                        numValueOf = Integer.valueOf(topNavigationTabBarV2.getPrimarySelectionColor());
                    }
                }
            }
            boolean zI = oVar.I();
            ObservableInt observableInt = c0VarT4.u;
            ObservableFloat observableFloat = c0VarT4.r;
            ObservableFloat observableFloat2 = c0VarT4.s;
            c0VarT4.p.f(i2);
            c0VarT4.o = z;
            c0VarT4.f57829m = Math.max(1, i3);
            if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) c0VarT4.Y3().get())).D()) {
                c0VarT4.e4(i2, c0VarT4.f57829m, numValueOf, zI);
                return;
            }
            boolean z3 = c0VarT4.x.b;
            int i4 = c0VarT4.f57829m;
            if (!z3) {
                observableFloat.f(1.0f);
                observableFloat2.f(1.0f);
                if ((i2 * (-1.0f)) / i4 <= 0.1f) {
                    observableInt.f(0);
                } else {
                    observableInt.f(1);
                }
                c0VarT4.b4().f(c0VarT4.h4());
                c0VarT4.c4().f(0);
                return;
            }
            if (i2 == 0) {
                observableFloat.f(1.0f);
                observableFloat2.f(1.0f);
            } else {
                float f2 = 1.0f - ((i2 * (-1.0f)) / i4);
                observableFloat.f(f2 / 5.0f);
                observableFloat2.f(f2 / 3.0f);
            }
            observableInt.f(0);
            c0VarT4.b4().f(c0VarT4.h4());
            c0VarT4.c4().f(0);
        }
    }

    public final void J0(BusinessLine businessLine) {
        businessLine.getClass();
        in.swiggy.android.commonapp.navigator.c cVarE = E();
        if (cVarE != null) {
            Fragment fragment = this.f42409a;
            fragment.getClass();
            if (fragment.isVisible() && in.swiggy.android.dodineoutwidgets.di.a.z(fragment)) {
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                childFragmentManager.getClass();
                Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("DormantAddressNudge");
                if ((fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) && fragmentFindFragmentByTag == null) {
                    DormantAddressNudgeFragment dormantAddressNudgeFragment = new DormantAddressNudgeFragment();
                    Object obj = cVarE.f31350a.get();
                    obj.getClass();
                    dormantAddressNudgeFragment.d2 = businessLine;
                    ((in.swiggy.android.feature.address.dormantNudges.a) obj).f47634e = true;
                    in.swiggy.android.dodineoutwidgets.di.a.M(dormantAddressNudgeFragment, childFragmentManager, "DormantAddressNudge", true);
                    childFragmentManager.executePendingTransactions();
                }
            }
        }
    }

    public final void K() {
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).E();
        }
    }

    public final void K0() {
        q0(new f(this, 1));
    }

    public final void L() {
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) tVar;
            oVar.n();
            AppCompatActivity appCompatActivity = oVar.f57674a;
            appCompatActivity.getClass();
            Fragment fragmentFindFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag("DynamicWidgetFragment");
            if (fragmentFindFragmentByTag instanceof DynamicWidgetFragment) {
                DynamicWidgetFragment dynamicWidgetFragment = (DynamicWidgetFragment) fragmentFindFragmentByTag;
                dynamicWidgetFragment.w2 = false;
                dynamicWidgetFragment.dismiss();
            }
        }
    }

    public final void L0(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        Fragment parentFragment;
        View view;
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar;
        in.swiggy.android.imCart.databinding.c cVar;
        InstamartCartCroutonV2 instamartCartCroutonV2;
        gVar.getClass();
        Fragment fragment = this.f42409a;
        LinearLayout linearLayout = null;
        DiscoveryFragment discoveryFragment = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
        if (discoveryFragment != null && discoveryFragment.isVisible() && (parentFragment = discoveryFragment.getParentFragment()) != null && parentFragment.isVisible()) {
            LifecycleOwner parentFragment2 = discoveryFragment.getParentFragment();
            in.swiggy.android.discovery.interfaces.j jVar = parentFragment2 instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment2 : null;
            in.swiggy.android.commonapp_kit.databinding.b bVar = jVar != null ? ((DiscoveryWrapperFragment) jVar).H1().f42438h : null;
            if (bVar == null || (cVar = bVar.w) == null || (instamartCartCroutonV2 = cVar.w) == null) {
                LifecycleOwner parentFragment3 = discoveryFragment.getParentFragment();
                in.swiggy.android.discovery.interfaces.j jVar2 = parentFragment3 instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment3 : null;
                if (jVar2 != null) {
                    linearLayout = ((s1) ((DiscoveryWrapperFragment) jVar2).t1()).x;
                    linearLayout.getClass();
                }
                view = linearLayout;
            } else {
                view = instamartCartCroutonV2;
            }
            z0 z0Var = (z0) discoveryFragment.t1();
            if (discoveryFragment.getView() == null || !z0Var.A.m()) {
                return;
            }
            androidx.databinding.z zVar = (androidx.databinding.z) z0Var.A.b;
            if (zVar instanceof a1) {
                FrameLayout frameLayout = ((a1) zVar).K;
                frameLayout.getClass();
                this.B = in.swiggy.dls.componentkit.snackbar.helpers.c.e(frameLayout, gVar, view, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 24);
                if (((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).Z1 && (eVar = this.B) != null) {
                    eVar.c();
                }
            }
        }
    }

    public final void M(boolean z) {
        MatchHourFloatyView matchHourFloatyViewF1;
        LifecycleOwner lifecycleOwner = this.f42409a;
        if (lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.e) {
            MatchHourFloatyView matchHourFloatyViewC1 = ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) lifecycleOwner)).C1();
            if (matchHourFloatyViewC1 != null) {
                g1(matchHourFloatyViewC1, z);
                return;
            }
            return;
        }
        if (lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.d) {
            MatchHourFloatyView matchHourFloatyViewD1 = ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwner)).D1();
            if (matchHourFloatyViewD1 != null) {
                g1(matchHourFloatyViewD1, z);
                return;
            }
            return;
        }
        if (lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.i) {
            MatchHourFloatyView matchHourFloatyViewE1 = ((SearchFragment) ((in.swiggy.android.discovery.interfaces.i) lifecycleOwner)).E1();
            if (matchHourFloatyViewE1 != null) {
                g1(matchHourFloatyViewE1, z);
                return;
            }
            return;
        }
        if (!(lifecycleOwner instanceof DiscoveryFragment) || (matchHourFloatyViewF1 = ((DiscoveryFragment) lifecycleOwner).F1()) == null) {
            return;
        }
        g1(matchHourFloatyViewF1, z);
    }

    public final void M0() {
        q0(new f(this, 5));
    }

    public final void N() {
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.B;
        if (eVar != null) {
            eVar.b();
        }
    }

    public final void N0(String str) {
        Drawable drawable;
        View viewZ;
        str.getClass();
        Context context = this.f42409a.getF30397e();
        if (context == null || (drawable = context.getDrawable(in.swiggy.dls.componentkit.f.ic_warning_circular_filled)) == null) {
            return;
        }
        View viewE = null;
        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 1500L, false, (in.swiggy.android.dls.a) null, 80);
        in.swiggy.android.mndutils.interfaces.r rVar = (in.swiggy.android.mndutils.interfaces.r) this.b.get();
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null && (viewZ = in.swiggy.android.foodcartcommons.services.c.z((in.swiggy.android.mvvm.home.services.o) tVar)) != null) {
            viewE = viewZ;
        } else if (tVar != null) {
            viewE = ((in.swiggy.android.mvvm.home.services.o) tVar).b.e();
        }
        rVar.j(gVar, viewE);
    }

    public final void O(boolean z) {
        y yVarB1;
        View view;
        Fragment fragment = this.f42409a;
        LifecycleOwner parentFragment = fragment.getParentFragment();
        in.swiggy.android.mndutils.interfaces.w wVar = parentFragment instanceof in.swiggy.android.mndutils.interfaces.w ? (in.swiggy.android.mndutils.interfaces.w) parentFragment : null;
        if (wVar != null) {
            CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) wVar;
            ((a2) collectionViewPagerFragment.t1()).z.setVisibility(0);
            ((a2) collectionViewPagerFragment.t1()).F.f10142e.setVisibility(8);
            if (((s0) collectionViewPagerFragment.u1()).S3().V3() && ((a2) collectionViewPagerFragment.t1()).G.m() && (view = (View) ((a2) collectionViewPagerFragment.t1()).G.f6553c) != null) {
                view.setVisibility(8);
            }
            if (z) {
                LinearLayout linearLayout = ((a2) collectionViewPagerFragment.t1()).J.y;
                linearLayout.getClass();
                linearLayout.setVisibility(8);
                collectionViewPagerFragment.D1();
            } else {
                LinearLayout linearLayout2 = ((a2) collectionViewPagerFragment.t1()).J.y;
                linearLayout2.getClass();
                linearLayout2.setVisibility(((s0) collectionViewPagerFragment.u1()).S3().f48080e.b ? 0 : 8);
                if (((a2) collectionViewPagerFragment.t1()).I.m()) {
                    View view2 = (View) ((a2) collectionViewPagerFragment.t1()).I.f6553c;
                    if (view2 != null) {
                        view2.setVisibility(((s0) collectionViewPagerFragment.u1()).S3().U3().b ? 0 : 8);
                    }
                } else if (((s0) collectionViewPagerFragment.u1()).S3().U3().b) {
                    collectionViewPagerFragment.A1();
                }
            }
        }
        DiscoveryFragment discoveryFragment = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
        if (discoveryFragment == null || !in.swiggy.android.dish.dishviewmodels.s.R(discoveryFragment.B1())) {
            return;
        }
        LifecycleOwner parentFragment2 = ((DiscoveryFragment) fragment).getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment2 instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment2 : null;
        if (jVar == null || (yVarB1 = ((DiscoveryWrapperFragment) jVar).B1()) == null) {
            return;
        }
        yVarB1.y(true);
    }

    public final void O0() {
        Fragment fragment = this.f42409a;
        DiscoveryFragment discoveryFragment = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
        if (discoveryFragment == null || !discoveryFragment.isAdded() || discoveryFragment.getView() == null) {
            return;
        }
        if (this.q == null) {
            Intrinsics.l("discoveryLandingFullScreenLoader");
            throw null;
        }
        if (coil3.svg.internal.a.Q(discoveryFragment)) {
            Iterator it = coil3.svg.internal.a.q(discoveryFragment).iterator();
            while (it.hasNext()) {
                coil3.svg.internal.a.E(discoveryFragment, (ViewGroup) it.next());
            }
        }
    }

    public final void P(Function1 function1) {
        Fragment fragment = this.f42409a;
        FragmentActivity activity = fragment.getActivity();
        if (com.facebook.appevents.j.C(activity != null ? Boolean.valueOf(activity.isFinishing()) : null)) {
            FragmentActivity activity2 = fragment.getActivity();
            if (com.facebook.appevents.j.C(activity2 != null ? Boolean.valueOf(activity2.isDestroyed()) : null)) {
                fragment.getChildFragmentManager().executePendingTransactions();
                function1.invoke(Boolean.valueOf((fragment.getChildFragmentManager().findFragmentByTag("LocationAddressHalfFragment") != null) || (fragment.getChildFragmentManager().findFragmentByTag("LocationGPSHalfcardFragment") != null)));
            }
        }
    }

    public final void P0() {
        y yVarB1;
        Fragment fragment = this.f42409a;
        DiscoveryFragment discoveryFragment = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
        if (discoveryFragment != null) {
            if (this.q == null) {
                Intrinsics.l("discoveryLandingFullScreenLoader");
                throw null;
            }
            in.swiggy.android.commonapp.navigator.e.Q(discoveryFragment);
            if (in.swiggy.android.dish.dishviewmodels.s.R(discoveryFragment.B1())) {
                LifecycleOwner parentFragment = discoveryFragment.getParentFragment();
                in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
                if (jVar == null || (yVarB1 = ((DiscoveryWrapperFragment) jVar).B1()) == null) {
                    return;
                }
                yVarB1.y(false);
            }
        }
    }

    public final void Q(String str, ArrayList arrayList, HashMap map) {
        AppCompatActivity appCompatActivityO;
        str.getClass();
        if ((StringsKt.K(str, "http", false) || StringsKt.K(str, "swiggy://", false) || StringsKt.K(str, "swiggydiners://", false) || StringsKt.K(str, "swiggyirctc://", false) || StringsKt.K(str, "toing://", false)) && (appCompatActivityO = in.swiggy.android.widget.list.expandable.cta.di.a.O(this.f42409a)) != null) {
            Intent intent = new Intent(appCompatActivityO, (Class<?>) HomeActivity.class);
            intent.setAction("android.intent.action.VIEW");
            Uri uri = Uri.parse(str);
            intent.setData(uri != null ? in.swiggy.android.tejas.utils.e.b(uri, map) : null);
            if (arrayList != null) {
                intent.putExtra("parentData", arrayList);
            }
            intent.addFlags(603979776);
            dagger.a aVar = this.f42420m;
            if (aVar == null) {
                Intrinsics.l("deepLinkHandler");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            ((in.swiggy.android.deeplink.c) obj).a(intent, appCompatActivityO, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar) {
        CTA ctaE;
        in.swiggy.android.discovery.permissions.pushnotification.c cVarZ4 = null;
        if (com.google.android.play.core.appupdate.b.x0((aVar == null || (ctaE = aVar.e()) == null) ? null : ctaE.getLink())) {
            Fragment fragment = this.f42409a;
            if (fragment instanceof in.swiggy.android.discovery.interfaces.e) {
                cVarZ4 = ((in.swiggy.android.discovery.pageviewmodels.c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) fragment)).u1()).w4();
            } else if (fragment instanceof in.swiggy.android.discovery.interfaces.d) {
                cVarZ4 = ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) fragment)).u1()).Z4();
            }
            if (cVarZ4 != null) {
                cVarZ4.d(fragment, aVar);
            }
        }
    }

    public final void R(BusinessLine businessLine, String str, String str2) {
        businessLine.getClass();
        str.getClass();
        if (E() != null) {
            Fragment fragment = this.f42409a;
            fragment.getClass();
            Context context = fragment.getF30397e();
            if (context != null) {
                int i2 = FiltersActivityV3.E;
                fragment.startActivityForResult(in.swiggy.android.commonapp.navigator.d.t(context, businessLine, str, str2), 257);
            }
        }
    }

    public final void R0(PopupInfo popupInfo, String str, String str2) {
        FragmentActivity activity;
        str.getClass();
        str2.getClass();
        popupInfo.getClass();
        Fragment fragment = this.f42409a;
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

    public final void S(BusinessLine businessLine, ThemeType themeType, AnalyticsData analyticsData, in.swiggy.android.tejas.feature.listing.facets.model.e eVar, String str, String str2, HashMap map, kotlin.jvm.functions.c cVar) {
        eVar.getClass();
        map.getClass();
        cVar.getClass();
        themeType.getClass();
        if (E() != null) {
            Fragment fragment = this.f42409a;
            fragment.getClass();
            if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment)) {
                int i2 = FilterBottomSheetDiscoveryFragment.y1;
                in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.e.h(businessLine, themeType, analyticsData, eVar, str, str2, map, cVar), fragment.getChildFragmentManager(), "sortFilterBottomSheet", false);
            }
        }
    }

    public final void S0() {
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.mndutils.interfaces.w wVar = parentFragment instanceof in.swiggy.android.mndutils.interfaces.w ? (in.swiggy.android.mndutils.interfaces.w) parentFragment : null;
        if (wVar != null) {
            CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) wVar;
            if (((s0) collectionViewPagerFragment.u1()).x) {
                return;
            }
            ((a2) collectionViewPagerFragment.t1()).z.setVisibility(8);
            LinearLayout linearLayout = ((a2) collectionViewPagerFragment.t1()).J.y;
            linearLayout.getClass();
            linearLayout.setVisibility(8);
            ((a2) collectionViewPagerFragment.t1()).F.f10142e.setVisibility(0);
            ((s0) collectionViewPagerFragment.u1()).f48155f.f42341e.f(false);
            collectionViewPagerFragment.D1();
        }
    }

    public final void T(boolean z) {
        y yVarB1;
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
        if (jVar == null || (yVarB1 = ((DiscoveryWrapperFragment) jVar).B1()) == null) {
            return;
        }
        yVarB1.p(z, false);
    }

    public final void T0(Nudge nudge) {
        nudge.getClass();
        int i2 = n.f42408a[nudge.f60500f.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return;
            }
            j jVar = new j(this, nudge, i3);
            if (nudge.f60499e == null) {
                return;
            }
            q0(new in.swiggy.android.composer.feature.referral.ui.t(22, this, nudge, jVar));
            return;
        }
        in.swiggy.android.commonapp.navigator.c cVarE = E();
        if (cVarE != null) {
            dagger.a aVar = cVarE.b;
            Fragment fragment = this.f42409a;
            fragment.getClass();
            if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment)) {
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                childFragmentManager.getClass();
                if (childFragmentManager.findFragmentByTag("SmartAddressLoudNudge") == null && com.facebook.appevents.j.C(Boolean.valueOf(((in.swiggy.android.nudgeFramework.d) aVar.get()).f60514c))) {
                    ((in.swiggy.android.nudgeFramework.d) aVar.get()).f60514c = true;
                    SmartNudgeLoudFragment.f2.getClass();
                    SmartNudgeLoudFragment smartNudgeLoudFragment = new SmartNudgeLoudFragment();
                    smartNudgeLoudFragment.d2.O(smartNudgeLoudFragment, SmartNudgeLoudFragment.g2[1], nudge);
                    in.swiggy.android.dodineoutwidgets.di.a.M(smartNudgeLoudFragment, childFragmentManager, "SmartAddressLoudNudge", false);
                }
            }
        }
    }

    public final void U(boolean z) {
        y yVarB1;
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
        if (jVar == null || (yVarB1 = ((DiscoveryWrapperFragment) jVar).B1()) == null || !((s1) yVarB1.f42432a.t1()).H.m()) {
            return;
        }
        yVarB1.A(z);
    }

    public final void U0(List list, View view, HashMap map, AnalyticsData analyticsData, Function2 function2) {
        list.getClass();
        view.getClass();
        map.getClass();
        function2.getClass();
        ((in.swiggy.android.mndutils.interfaces.r) this.b.get()).l(list, view, map, analyticsData, function2);
    }

    public final void V(LiteModeConfig liteModeConfig, String str) {
        String name;
        liteModeConfig.getClass();
        str.getClass();
        if (E() != null) {
            Fragment fragment = this.f42409a;
            fragment.getClass();
            if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment)) {
                LiteModeHalfCardFragment.b2.getClass();
                LiteModeHalfCardFragment liteModeHalfCardFragment = new LiteModeHalfCardFragment();
                kotlin.reflect.k[] kVarArr = LiteModeHalfCardFragment.c2;
                liteModeHalfCardFragment.Z1.O(liteModeHalfCardFragment, kVarArr[0], liteModeConfig);
                liteModeHalfCardFragment.a2.O(liteModeHalfCardFragment, kVarArr[1], str);
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                childFragmentManager.getClass();
                if (in.swiggy.android.discovery.sheets.a.class.isAnonymousClass()) {
                    name = in.swiggy.android.discovery.sheets.a.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = in.swiggy.android.discovery.sheets.a.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.dodineoutwidgets.di.a.M(liteModeHalfCardFragment, childFragmentManager, name, true);
            }
        }
    }

    public final void V0(String str, String str2, String str3, String str4, String str5, String str6, String str7, ArrayList arrayList) {
        int id;
        String name;
        str.getClass();
        str2.getClass();
        Fragment parentFragment = this.f42409a;
        if (!(parentFragment instanceof in.swiggy.android.commonapp.interfaces.a) && (parentFragment.getParentFragment() instanceof in.swiggy.android.discovery.interfaces.j)) {
            parentFragment = parentFragment.getParentFragment();
            parentFragment.getClass();
        }
        try {
            if (parentFragment instanceof in.swiggy.android.discovery.interfaces.j) {
                in.swiggy.android.mndutils.interfaces.t tVar = this.E;
                if (tVar != null) {
                    in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) tVar;
                    oVar.n();
                    AppCompatActivity appCompatActivity = oVar.f57674a;
                    appCompatActivity.getClass();
                    if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
                        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                        SplitPageOverlayFragment.W1.getClass();
                        String str8 = SplitPageOverlayFragment.Y1;
                        if (supportFragmentManager.findFragmentByTag(str8) == null) {
                            SplitPageOverlayFragment splitPageOverlayFragmentI = in.swiggy.android.commonapp.navigator.e.i(new SplitPageOverlayBundle(str, str3, str4, str5, str6, str7, arrayList, str2, "HomeActUICompService", null, 512));
                            FragmentManager supportFragmentManager2 = appCompatActivity.getSupportFragmentManager();
                            supportFragmentManager2.getClass();
                            if (in.swiggy.android.dodineoutwidgets.di.a.h(supportFragmentManager2)) {
                                q1 q1VarBeginTransaction = supportFragmentManager2.beginTransaction();
                                q1VarBeginTransaction.getClass();
                                q1VarBeginTransaction.g(in.swiggy.android.commonapp.h.homeSplitCardContainer, splitPageOverlayFragmentI, str8, 1);
                                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                id = ((s1) ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) parentFragment)).t1()).I.getId();
            } else if (parentFragment instanceof SearchFragment) {
                id = ((c2) ((SearchFragment) parentFragment).t1()).m2.getId();
            } else if (!(parentFragment instanceof in.swiggy.android.commonapp.interfaces.a)) {
                return;
            } else {
                id = ((in.swiggy.android.instamartcommons.databinding.c) ((SplitPageOverlayFragment) ((in.swiggy.android.commonapp.interfaces.a) parentFragment)).t1()).B.getId();
            }
            if (E() != null) {
                parentFragment.getClass();
                if (in.swiggy.android.dodineoutwidgets.di.a.z(parentFragment)) {
                    FragmentManager childFragmentManager = parentFragment.getChildFragmentManager();
                    SplitPageOverlayFragment.W1.getClass();
                    String str9 = SplitPageOverlayFragment.Y1;
                    if (childFragmentManager.findFragmentByTag(str9) == null) {
                        if (in.swiggy.android.commonapp.navigator.c.class.isAnonymousClass()) {
                            name = in.swiggy.android.commonapp.navigator.c.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        } else {
                            name = in.swiggy.android.commonapp.navigator.c.class.getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        }
                        SplitPageOverlayFragment splitPageOverlayFragmentI2 = in.swiggy.android.commonapp.navigator.e.i(new SplitPageOverlayBundle(str, str3, str4, str5, str6, str7, arrayList, str2, name, null, 512));
                        FragmentManager childFragmentManager2 = parentFragment.getChildFragmentManager();
                        childFragmentManager2.getClass();
                        if (in.swiggy.android.dodineoutwidgets.di.a.h(childFragmentManager2)) {
                            q1 q1VarBeginTransaction2 = childFragmentManager2.beginTransaction();
                            q1VarBeginTransaction2.getClass();
                            q1VarBeginTransaction2.g(id, splitPageOverlayFragmentI2, str9, 1);
                            ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                        }
                    }
                }
            }
        } catch (IllegalStateException unused) {
        }
    }

    public final void W(LocationGPSFragmentDataHolder locationGPSFragmentDataHolder, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        locationGPSFragmentDataHolder.getClass();
        Fragment fragment = this.f42409a;
        if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment)) {
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("LocationGPSHalfcardFragment");
            if ((fragmentFindFragmentByTag instanceof LocationGPSHalfcardFragment ? (LocationGPSHalfcardFragment) fragmentFindFragmentByTag : null) == null) {
                LocationGPSHalfcardFragment locationGPSHalfcardFragmentA = in.swiggy.android.commonapp.navigator.e.A(LocationGPSHalfcardFragment.c2, locationGPSFragmentDataHolder, "LOCATION_TOOLTIP_HALF_CARD", 4);
                childFragmentManager.setFragmentResultListener("LocationGPSHalfcardFragment", fragment, new g(locationGPSFragmentDataHolder, function0, function1, function2, 1));
                in.swiggy.android.dodineoutwidgets.di.a.M(locationGPSHalfcardFragmentA, childFragmentManager, "LocationGPSHalfcardFragment", false);
                if (function3 != null) {
                    function3.invoke();
                }
            }
        }
    }

    public final void W0(boolean z) {
        ViewPropertyAnimator duration;
        androidx.compose.runtime.internal.b bVar;
        if (z && D0()) {
            return;
        }
        Fragment fragment = this.f42409a;
        if ((fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null) != null) {
            androidx.databinding.z zVar = (androidx.databinding.z) ((z0) ((DiscoveryFragment) fragment).t1()).A.b;
            a1 a1Var = zVar instanceof a1 ? (a1) zVar : null;
            androidx.databinding.z zVar2 = (a1Var == null || (bVar = a1Var.x) == null) ? null : (androidx.databinding.z) bVar.b;
            j4 j4Var = zVar2 instanceof j4 ? (j4) zVar2 : null;
            if (j4Var != null) {
                SwiggyToolbar swiggyToolbar = j4Var.w;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = swiggyToolbar.animate();
                if (viewPropertyAnimatorAnimate != null) {
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : -swiggyToolbar.getHeight());
                    if (viewPropertyAnimatorTranslationY != null && (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) != null) {
                        duration.start();
                    }
                }
                if (z) {
                    swiggyToolbar.setVisibility(0);
                } else {
                    swiggyToolbar.postDelayed(new in.swiggy.android.commonsui.swipeslider.e(j4Var, 6), 300L);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X(in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar) {
        if (E() != null) {
            Fragment fragment = this.f42409a;
            fragment.getClass();
            if (cVar != null && in.swiggy.android.dodineoutwidgets.di.a.z(fragment)) {
                in.swiggy.android.discovery.interfaces.d dVar = fragment instanceof in.swiggy.android.discovery.interfaces.d ? (in.swiggy.android.discovery.interfaces.d) fragment : null;
                if (dVar != null) {
                    in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d dVar2 = (in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d) ((FoodDiscoveryFragment) dVar).d2.getF87262a();
                    dVar2.getClass();
                    dVar2.f50817e = cVar;
                }
                PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet = new PCFilterSeeAllBottomSheet();
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                childFragmentManager.getClass();
                in.swiggy.android.dodineoutwidgets.di.a.O(pCFilterSeeAllBottomSheet, childFragmentManager, "PCFilterSeeAllBottomShe");
            }
        }
    }

    public final void X0() {
        Context context = this.f42409a.getF30397e();
        if (context != null) {
            dagger.a aVar = this.n;
            if (aVar == null) {
                Intrinsics.l("workerService");
                throw null;
            }
            in.swiggy.android.commonapp.worker.a aVar2 = (in.swiggy.android.commonapp.worker.a) aVar.get();
            dagger.a aVar3 = this.w;
            if (aVar3 == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            Object obj = aVar3.get();
            obj.getClass();
            aVar2.a(context, (IFeatureFlags) obj);
        }
    }

    public final void Y(in.swiggy.android.dishkit.model.a aVar) {
        aVar.getClass();
        Fragment fragment = this.f42409a;
        if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment)) {
            FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
            int i2 = MenuItemDetailsBottomSheetV4Fragment.j2;
            MenuItem menuItem = aVar.f43885a;
            Restaurant restaurant = aVar.b;
            AnalyticsData analyticsData = aVar.f43886c;
            Object obj = this.f42416i.get();
            obj.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, (in.swiggy.android.commonsFeature.interfaces.a) obj, false, null, null, aVar.f43887d, null, null, aVar.f43888e, null, false, null, null, 257520), parentFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
        }
    }

    public final void Y0(boolean z) {
        ((in.swiggy.android.mndutils.interfaces.r) this.b.get()).p(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z(String str) {
        in.swiggy.android.discovery.permissions.pushnotification.c cVarZ4;
        String strT;
        List<String> listPathSegments;
        Fragment fragment = this.f42409a;
        if (fragment instanceof in.swiggy.android.discovery.interfaces.e) {
            cVarZ4 = ((in.swiggy.android.discovery.pageviewmodels.c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) fragment)).u1()).w4();
        } else if (!(fragment instanceof in.swiggy.android.discovery.interfaces.d)) {
            return;
        } else {
            cVarZ4 = ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) fragment)).u1()).Z4();
        }
        if (str != null) {
            if (kotlin.text.x.x(str, "swiggy://", false)) {
                strT = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (kotlin.text.x.x(str, "toing://", false)) {
                strT = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = kotlin.text.x.x(str, "instamart://", false) ? kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
            }
            HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
            if (kotlin.text.x.x(str, "swiggy://", false) || kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str, "instamart://", false) || kotlin.text.x.x(str, "swiggydiners://", false) || kotlin.text.x.x(str, "toing://", false)) {
                try {
                    int length = str.length();
                    int iQ = StringsKt.Q(str, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = str.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        str.substring(i3, i4);
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrlV != null) {
                httpUrlV.getHost();
            }
            if (httpUrlV != null) {
                httpUrlV.query();
            }
            if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("bannerId") : null;
            fragment.getClass();
            cVarZ4.c(fragment);
            in.swiggy.android.discovery.permissions.pushnotification.d dVar = cVarZ4.f42292f;
            if (dVar != null) {
                dVar.a(strQueryParameter, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0(boolean z) {
        androidx.compose.runtime.internal.b bVar;
        ViewStub viewStub;
        Fragment fragment = this.f42409a;
        in.swiggy.android.discovery.interfaces.d dVar = fragment instanceof in.swiggy.android.discovery.interfaces.d ? (in.swiggy.android.discovery.interfaces.d) fragment : null;
        if (dVar != null) {
            FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) dVar;
            if (!z) {
                if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).p5().b != ThemeCategories.THEME_GOURMET) {
                    return;
                }
                ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).p5().f(ThemeCategories.THEME_DEFAULT);
                ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).S4().F(-1);
                ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).U5.f(Boolean.FALSE);
                ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).S4().t(ThemeType.LIGHT);
                FragmentActivity activity = foodDiscoveryFragment.getActivity();
                in.swiggy.android.discovery.interfaces.h hVar = activity instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity : null;
                if (hVar != null) {
                    ((in.swiggy.android.mvvm.home.viewmodel.w) ((HomeActivity) hVar).D0()).X5();
                }
                FragmentActivity activity2 = foodDiscoveryFragment.getActivity();
                in.swiggy.android.discovery.interfaces.h hVar2 = activity2 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity2 : null;
                if (hVar2 != null) {
                    ((HomeActivity) hVar2).P1(false);
                }
                ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).X3(false);
                return;
            }
            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).p5().f(ThemeCategories.THEME_GOURMET);
            FragmentActivity activity3 = foodDiscoveryFragment.getActivity();
            in.swiggy.android.discovery.interfaces.h hVar3 = activity3 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity3 : null;
            if (hVar3 != null) {
                ((HomeActivity) hVar3).P1(true);
            }
            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).X3(true);
            androidx.databinding.z zVar = (androidx.databinding.z) ((in.swiggy.android.food.databinding.k) foodDiscoveryFragment.t1()).G.b;
            in.swiggy.android.food.databinding.a aVar = zVar instanceof in.swiggy.android.food.databinding.a ? (in.swiggy.android.food.databinding.a) zVar : null;
            if (aVar == null || (bVar = aVar.A) == null) {
                return;
            }
            androidx.compose.runtime.internal.b bVar2 = ((View) bVar.f6553c) == null ? bVar : null;
            if (bVar2 == null || (viewStub = (ViewStub) bVar2.f6552a) == null) {
                return;
            }
            viewStub.inflate();
        }
    }

    public final void a0(RestaurantEntity restaurantEntity, Map map, String str, in.swiggy.koordinates.core.e eVar, Map map2, Function1 function1) {
        restaurantEntity.getClass();
        str.getClass();
        eVar.getClass();
        function1.getClass();
        ((in.swiggy.android.mndutils.interfaces.r) this.b.get()).n(restaurantEntity, map, str, eVar, map2, function1);
    }

    public final void a1(String str, boolean z, boolean z2) {
        in.swiggy.android.mndutils.interfaces.t tVar;
        y yVarB1;
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        in.swiggy.android.discovery.usecases.q qVar;
        str.getClass();
        Fragment fragment = this.f42409a;
        if (fragment.getActivity() != null) {
            FragmentActivity activity = fragment.getActivity();
            if (activity == null || !activity.isFinishing()) {
                DiscoveryFragment discoveryFragment = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
                if (discoveryFragment == null || (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()) == null || (qVar = kVar.f42242d) == null || !in.swiggy.android.dish.dishviewmodels.s.R(qVar) || in.swiggy.android.dish.dishviewmodels.s.O(qVar) || kVar.t4().w4().B.b || kVar.t4().b4().f42822h.b || z2) {
                    LifecycleOwner parentFragment = fragment.getParentFragment();
                    in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
                    if (jVar != null && (yVarB1 = ((DiscoveryWrapperFragment) jVar).B1()) != null) {
                        yVarB1.x(str, z);
                        return;
                    }
                    FragmentActivity activity2 = fragment.getActivity();
                    HomeActivity homeActivity = activity2 instanceof HomeActivity ? (HomeActivity) activity2 : null;
                    if (homeActivity == null || (tVar = (in.swiggy.android.mndutils.interfaces.t) homeActivity.u1().get()) == null) {
                        return;
                    }
                    ((in.swiggy.android.mvvm.home.services.o) tVar).R(str, z);
                }
            }
        }
    }

    public final void b0() {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        MutableLiveData mutableLiveData;
        Fragment fragment = this.f42409a;
        HomeActivity homeActivityQ = in.swiggy.android.widget.list.expandable.cta.di.a.Q(fragment);
        if (homeActivityQ == null || (wVarV1 = homeActivityQ.v1()) == null || (mutableLiveData = wVarV1.Z3) == null) {
            return;
        }
        mutableLiveData.observe(fragment, new in.swiggy.android.activities.l(10, new in.swiggy.android.dinersone.ui.scenes.a(this, 7)));
    }

    public final void b1() {
        Fragment fragment = this.f42409a;
        DiscoveryFragment discoveryFragment = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
        if (discoveryFragment != null) {
            VideoPopupState videoPopupState = VideoPopupState.TOGGLE;
            videoPopupState.getClass();
            ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).J5(videoPopupState);
        }
    }

    public final void c0(in.swiggy.android.mndutils.model.h hVar) {
        y yVarB1;
        hVar.getClass();
        dagger.a aVar = this.f42418k;
        i1 i1Var = (i1) aVar.get();
        i1Var.getClass();
        i1Var.c();
        i1Var.f42847c = hVar;
        i1Var.f42848d = hVar.f57202d;
        String str = hVar.f57203e;
        if (str.length() == 0) {
            str = "Lock the price";
        }
        i1Var.f42849e = str;
        q0 q0Var = i1Var.f42854j;
        q0Var.l(null, in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) q0Var.getValue(), i1Var.f42849e, null, null, null, null, 131070));
        int i2 = 1;
        ((i1) aVar.get()).f42856l = new k(this, hVar, i2);
        int i3 = 0;
        ((i1) aVar.get()).f42857m = new k(this, hVar, i3);
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
        if (jVar == null || (yVarB1 = ((DiscoveryWrapperFragment) jVar).B1()) == null) {
            return;
        }
        Object obj = aVar.get();
        obj.getClass();
        i1 i1Var2 = (i1) obj;
        if (yVarB1.f42442l == i1Var2 && yVarB1.f42441k != null) {
            i3 = 1;
        }
        if (i3 == 0) {
            yVarB1.w();
            yVarB1.f42442l = i1Var2;
        }
        if (i1Var2 instanceof i1) {
            i1Var2.f42855k = new i(i2, yVarB1, i1Var2);
        }
        if (i3 != 0) {
            return;
        }
        in.swiggy.android.composer.common.m mVar = new in.swiggy.android.composer.common.m(3, yVarB1, i1Var2);
        yVarB1.f42441k = mVar;
        i1Var2.f42853i.z(mVar);
        yVarB1.k(i1Var2);
        ((View) ((s1) yVarB1.f42432a.t1()).A.f6553c).setVisibility(8);
    }

    public final void c1() {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4;
        in.swiggy.android.discovery.category.c cVarS3;
        ObservableArrayList<in.swiggy.android.bottombar.j> observableArrayList;
        Fragment fragment = this.f42409a;
        if (fragment instanceof DiscoveryFragment) {
            final DiscoveryFragment discoveryFragment = (DiscoveryFragment) fragment;
            FragmentActivity activity = discoveryFragment.getActivity();
            HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
            if (homeActivity == null || (wVarV1 = homeActivity.v1()) == null || (c0VarT4 = wVarV1.T4()) == null || (cVarS3 = c0VarT4.S3()) == null || (observableArrayList = cVarS3.v) == null) {
                return;
            }
            for (in.swiggy.android.bottombar.j jVar : observableArrayList) {
                String str = jVar.t;
                if (str == null) {
                    str = "";
                }
                String strI = discoveryFragment.B1().i();
                String str2 = strI != null ? strI : "";
                dagger.a aVar = this.w;
                if (aVar == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) obj;
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.y;
                if (bVar == null) {
                    Intrinsics.l("pageSkeletonDataManager");
                    throw null;
                }
                if (in.swiggy.android.widget.grid.meals.view.di.a.r(str, str2, iFeatureFlags, bVar, new dagger.a() { // from class: in.swiggy.android.discovery.services.m
                    @Override // dagger.a
                    public final Object get() {
                        return discoveryFragment.v1();
                    }
                })) {
                    String str3 = jVar.z;
                    if (str3 == null || StringsKt.T(str3)) {
                        return;
                    }
                    Object obj2 = I().get();
                    obj2.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj2;
                    String str4 = jVar.f30804a;
                    str4.getClass();
                    in.swiggy.android.analytics.gtm.c cVarG = aVar2.g(str4, "bu-visited", str3, "-");
                    cVarG.getClass();
                    aVar2.a(cVarG);
                    return;
                }
            }
        }
    }

    public final void d(in.swiggy.android.tejas.feature.home.model.pageconfig.m mVar) {
        mVar.getClass();
        MutableLiveData mutableLiveData = this.v;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(mVar);
        } else {
            Intrinsics.l("themeDropActivation");
            throw null;
        }
    }

    public final void d0() {
        FragmentActivity activity = this.f42409a.getActivity();
        CollectionActivity collectionActivity = activity instanceof CollectionActivity ? (CollectionActivity) activity : null;
        if (collectionActivity != null) {
            collectionActivity.O0().e();
        }
    }

    public final void d1() {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        in.swiggy.android.feature.featureFlags.v2.usecase.b bVar;
        FragmentActivity activity = this.f42409a.getActivity();
        HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
        if (homeActivity == null || (wVarV1 = homeActivity.v1()) == null || (bVar = (in.swiggy.android.feature.featureFlags.v2.usecase.b) wVarV1.y2.getF87262a()) == null) {
            return;
        }
        bVar.R3();
    }

    public final void e(Context context, ConstraintLayout constraintLayout, int i2, int i3, boolean z, String str, in.swiggy.android.discovery.fragment.c cVar) {
        int i4;
        int iN;
        if (z) {
            int[] iArr = new int[2];
            constraintLayout.getLocationInWindow(iArr);
            int iN2 = (i2 - iArr[0]) + ((in.swiggy.android.mvvm.services.k) G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
            iN = (i3 - iArr[1]) + ((in.swiggy.android.mvvm.services.k) G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
            i4 = iN2;
        } else {
            i4 = i2;
            iN = i3;
        }
        View viewFindViewWithTag = constraintLayout.findViewWithTag("address_defaulting_nudge");
        if (viewFindViewWithTag != null) {
            constraintLayout.removeView(viewFindViewWithTag);
        }
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setTag("address_defaulting_nudge");
        composeView.setViewCompositionStrategy(androidx.compose.ui.platform.n2.f8101a);
        composeView.setContent(new androidx.compose.runtime.internal.f(new y0(i4, iN, constraintLayout, composeView, cVar), true, -1400140235));
        constraintLayout.addView(composeView);
        r0(str);
    }

    public final void e0() {
        Context context = this.f42409a.getF30397e();
        if (context != null) {
            int i2 = AccountContainerActivity.C;
            in.swiggy.android.widget.instamart.grid.di.a.q(context);
        }
    }

    public final void e1() {
        y yVarB1;
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
        if (jVar == null || (yVarB1 = ((DiscoveryWrapperFragment) jVar).B1()) == null) {
            return;
        }
        yVarB1.f();
    }

    public final void f(in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar) {
        aVar.getClass();
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            ((in.swiggy.android.crosspollination.feature.bottommediasheet.g) ((in.swiggy.android.mvvm.home.services.o) tVar).b.t.getF87262a()).d(aVar);
        }
    }

    public final void f0(IMProductWithAnalytics iMProductWithAnalytics) {
        String strS;
        Fragment fragment = this.f42409a;
        if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment)) {
            if (iMProductWithAnalytics.getAnalyticsData() != null) {
                AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
                if (analyticsData == null || (strS = analyticsData.getScreenName()) == null) {
                    strS = "-";
                }
            } else {
                strS = fragment instanceof DiscoveryFragment ? ((DiscoveryFragment) fragment).B1().s() : "gifting-hp";
            }
            List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
            fragments.getClass();
            Fragment fragmentFindFragmentByTag = fragment.getChildFragmentManager().findFragmentByTag("GiftingIMVariantSelectionFragment");
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(fragment), null, null, new DiscoveryFragmentService$openGiftingVariantSelection$1(this, null), 3);
            if (fragmentFindFragmentByTag == null) {
                int i2 = GiftingIMVariantSelectionFragment.b2;
                Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
                GiftingIMVariantSelectionFragment giftingIMVariantSelectionFragmentB = in.swiggy.android.widget.list.expandable.cta.di.a.B(iMProductWithAnalytics, strS, variation != null ? variation.getStoreId() : null);
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                childFragmentManager.getClass();
                in.swiggy.android.dodineoutwidgets.di.a.O(giftingIMVariantSelectionFragmentB, childFragmentManager, "GiftingIMVariantSelectionFragment");
            }
        }
    }

    public final void f1(boolean z, boolean z2) {
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).B0(z, z2);
        }
    }

    public final void g(in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar, BusinessLine businessLine, boolean z) {
        in.swiggy.android.mndutils.interfaces.t tVar;
        businessLine.getClass();
        if (!in.swiggy.android.foodcartcommons.services.c.G((SharedPreferences) H().get(), "android_page_load_external_widget_popup_enabled", "true") || fVar == null || (tVar = this.E) == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new androidx.fragment.app.e((in.swiggy.android.mvvm.home.services.o) tVar, fVar, businessLine, z, 3), 500L);
    }

    public final void g0(String str, BusinessLine businessLine, Bundle bundle) {
        str.getClass();
        businessLine.getClass();
        if (E() != null) {
            DiscoveryFragmentService$openIMShoppingListHalfCard$1 discoveryFragmentService$openIMShoppingListHalfCard$1 = new DiscoveryFragmentService$openIMShoppingListHalfCard$1(3, this, o.class, "openVoiceSearchHalfCard", "openVoiceSearchHalfCard(Ljava/lang/String;Lin/swiggy/android/commons/utils/imageutil/BusinessLine;Z)V", 0);
            Fragment fragment = this.f42409a;
            fragment.getClass();
            if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment) && fragment.getChildFragmentManager().findFragmentByTag("ShoppingListHalfCardFragment") == null) {
                in.swiggy.android.accounts.components.ui.header.m mVar = new in.swiggy.android.accounts.components.ui.header.m(7, discoveryFragmentService$openIMShoppingListHalfCard$1, str, businessLine);
                ShoppingListHalfCardFragment shoppingListHalfCardFragment = new ShoppingListHalfCardFragment();
                shoppingListHalfCardFragment.O = mVar;
                Bundle bundle2 = new Bundle();
                if (bundle != null) {
                    bundle2.putAll(bundle);
                }
                shoppingListHalfCardFragment.setArguments(bundle2);
                in.swiggy.android.dodineoutwidgets.di.a.M(shoppingListHalfCardFragment, fragment.getChildFragmentManager(), "ShoppingListHalfCardFragment", false);
            }
        }
    }

    public final void h(Context context, Nudge nudge, int i2, int i3, Function0 function0) {
        ViewGroup viewGroup;
        dagger.a aVar = this.f42414g;
        ((in.swiggy.android.analytics.interfaces.a) aVar.get()).a(((in.swiggy.android.analytics.interfaces.a) aVar.get()).f(9999, "smart-nudges-hc", "impression-smart-nudge-subtle", nudge.f60502h, C(nudge)));
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(androidx.compose.ui.platform.n2.f8101a);
        composeView.setContent(new androidx.compose.runtime.internal.f(new y0(nudge, i2, i3, function0, this), true, 634483954));
        composeView.setTag("IncorrectLatLngDsNudge");
        ((in.swiggy.android.nudgeFramework.d) this.f42411d.get()).f60514c = true;
        Fragment fragment = this.f42409a;
        if (fragment instanceof in.swiggy.android.discovery.interfaces.e) {
            View view = fragment.getView();
            viewGroup = view instanceof FrameLayout ? (FrameLayout) view : null;
            if (viewGroup != null) {
                viewGroup.addView(composeView);
                return;
            }
            return;
        }
        if (fragment instanceof in.swiggy.android.discovery.interfaces.d) {
            View view2 = fragment.getView();
            viewGroup = view2 instanceof ConstraintLayout ? (ConstraintLayout) view2 : null;
            if (viewGroup != null) {
                viewGroup.addView(composeView);
            }
        }
    }

    public final void h0(IMProductWithAnalytics iMProductWithAnalytics, Boolean bool, String str, ArrayList arrayList, HashMap map) {
        String strS;
        Fragment fragment = this.f42409a;
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(fragment), null, null, new DiscoveryFragmentService$openImMultiVariantSelection$1(this, null), 3);
        if (E() != null) {
            fragment.getClass();
            if (iMProductWithAnalytics.getAnalyticsData() != null) {
                AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
                if (analyticsData == null || (strS = analyticsData.getScreenName()) == null) {
                    strS = "-";
                }
            } else {
                strS = fragment instanceof DiscoveryFragment ? ((DiscoveryFragment) fragment).B1().s() : "store-menu-instamart";
            }
            Bundle bundle = new Bundle();
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_ITEM", iMProductWithAnalytics);
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "product_id", iMProductWithAnalytics.getItem().getProductId());
            String parentProductId = iMProductWithAnalytics.getItem().getParentProductId();
            if (parentProductId == null) {
                parentProductId = "";
            }
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentProductId", parentProductId);
            if (str == null) {
                str = "";
            }
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "spinId", str);
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "screen_name", strS);
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "pageId", "variants");
            if (arrayList != null) {
                in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentData", arrayList);
            }
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentWidgetData", map);
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "SHOW_CROSS_SELL", bool);
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                int i2 = MiniOverlayWrapperActivity.y;
                in.swiggy.android.feature.home.bookinghud.f.J(activity, bundle);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x010f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void h1(in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType, in.swiggy.android.commonsui.model.b bVar, BottomBarItemThemeConfig bottomBarItemThemeConfig, boolean z) {
        boolean z2;
        Boolean boolB;
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        Fragment fragment = this.f42409a;
        boolean zBooleanValue = true;
        if (fragment.getActivity() instanceof HomeActivity) {
            boolean z3 = fragment instanceof DiscoveryFragment;
            in.swiggy.android.mndutils.interfaces.t tVar = this.E;
            if (z3) {
                DiscoveryFragment discoveryFragment = (DiscoveryFragment) fragment;
                boolean zO = in.swiggy.android.dish.dishviewmodels.s.O(discoveryFragment.B1()) | in.swiggy.android.dish.dishviewmodels.s.H(discoveryFragment.B1());
                String strI = discoveryFragment.B1().i();
                if ((zO | Intrinsics.e(strI != null ? Boolean.valueOf(com.bumptech.glide.e.E(strI)) : null, Boolean.TRUE) | (in.swiggy.android.dish.dishviewmodels.s.J(discoveryFragment.B1()) & (!discoveryFragment.B1().E()))) && ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).Z1 && tVar != null) {
                    ((in.swiggy.android.mvvm.home.services.o) tVar).D0(themeType, bottomBarItemThemeConfig, z);
                }
            } else if (fragment instanceof in.swiggy.android.discovery.interfaces.d) {
                if (((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) fragment)).u1()).z4 && tVar != null) {
                    ((in.swiggy.android.mvvm.home.services.o) tVar).D0(themeType, bottomBarItemThemeConfig, z);
                }
            } else if ((fragment instanceof in.swiggy.android.discovery.interfaces.b) && ((in.swiggy.android.dinersone.viewmodel.scenes.i) ((DineoutScenesFragment) ((in.swiggy.android.discovery.interfaces.b) fragment)).u1()).o && tVar != null) {
                ((in.swiggy.android.mvvm.home.services.o) tVar).D0(themeType, bottomBarItemThemeConfig, false);
            }
        }
        if (fragment instanceof in.swiggy.android.discovery.interfaces.b) {
            LayoutInflater.Factory activity = fragment.getActivity();
            in.swiggy.android.discovery.interfaces.h hVar = activity instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity : null;
            if (hVar != null) {
                ((HomeActivity) hVar).R1(((in.swiggy.android.dinersone.viewmodel.scenes.i) ((DineoutScenesFragment) ((in.swiggy.android.discovery.interfaces.b) fragment)).u1()).f41621f, themeType == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK, null);
            }
        } else {
            ((in.swiggy.android.mndutils.interfaces.r) this.b.get()).b(bVar, bottomBarItemThemeConfig, themeType);
        }
        DiscoveryFragment discoveryFragment2 = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
        if (discoveryFragment2 == null || (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment2.u1()) == null) {
            z2 = false;
        } else {
            in.swiggy.android.discovery.usecases.q qVar = kVar.f42242d;
            if (qVar.c() != BusinessLine.Dineout) {
                z2 = false;
            } else if (in.swiggy.android.menu.header.s.w(kVar.X4().e(qVar.c(), null, qVar.s()))) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        in.swiggy.android.discovery.interfaces.d dVar = fragment instanceof in.swiggy.android.discovery.interfaces.d ? (in.swiggy.android.discovery.interfaces.d) fragment : null;
        if (dVar != null && (boolB = ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) dVar).u1()).S4().B()) != null) {
            zBooleanValue = boolB.booleanValue();
        } else if (themeType == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK || z2) {
            zBooleanValue = false;
        }
        A0(zBooleanValue);
    }

    public final void i(in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar, BusinessLine businessLine, String str) {
        in.swiggy.android.mndutils.interfaces.t tVar;
        businessLine.getClass();
        str.getClass();
        if (hVar == null || (tVar = this.E) == null) {
            return;
        }
        in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) tVar;
        hVar.getClass();
        businessLine.getClass();
        str.getClass();
        oVar.n();
        AppCompatActivity appCompatActivity = oVar.f57674a;
        in.swiggy.android.mvvm.home.services.l lVar = new in.swiggy.android.mvvm.home.services.l(oVar, 0);
        appCompatActivity.getClass();
        if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
            in.swiggy.android.apputils.x.f30430f.add(hVar.toString());
            if (appCompatActivity.getSupportFragmentManager().findFragmentByTag("FloatingVideoFragment") == null) {
                FloatingVideoFragment floatingVideoFragmentQ = in.swiggy.android.swiggylynx.utils.f.q(hVar, businessLine, str);
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (in.swiggy.android.dodineoutwidgets.di.a.h(supportFragmentManager)) {
                    try {
                        q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
                        q1VarBeginTransaction.getClass();
                        q1VarBeginTransaction.g(in.swiggy.android.commonapp.h.video_fragment_container, floatingVideoFragmentQ, "FloatingVideoFragment", 1);
                        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                    } catch (IllegalStateException unused) {
                    }
                }
                lVar.invoke();
            }
        }
    }

    public final void i0(IMProductWithAnalytics iMProductWithAnalytics, Boolean bool, ArrayList arrayList, HashMap map) {
        String strS;
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        Fragment fragment = this.f42409a;
        if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment)) {
            if (iMProductWithAnalytics.getAnalyticsData() != null) {
                AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
                if (analyticsData == null || (strS = analyticsData.getScreenName()) == null) {
                    strS = "-";
                }
            } else {
                strS = fragment instanceof DiscoveryFragment ? ((DiscoveryFragment) fragment).B1().s() : "store-menu-instamart";
            }
            String str = strS;
            List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
            fragments.getClass();
            Fragment fragmentFindFragmentByTag = fragment.getChildFragmentManager().findFragmentByTag("InstamartVariantSelectionFragment");
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(fragment), null, null, new DiscoveryFragmentService$openImVariantSelection$1(this, null), 3);
            if (fragmentFindFragmentByTag != null || (activity = fragment.getActivity()) == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
                return;
            }
            int i2 = InstamartVariantSelectionFragment.c2;
            Object obj = this.f42415h.get();
            obj.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.accounts.utils.b.p(iMProductWithAnalytics, bool, str, ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY), arrayList, map), supportFragmentManager, "InstamartVariantSelectionFragment", false);
        }
    }

    public final void i1(in.swiggy.android.mndutils.model.i iVar) {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        List list;
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            AppCompatActivity appCompatActivity = ((in.swiggy.android.mvvm.home.services.o) tVar).f57674a;
            HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
            if (homeActivity == null || (wVarV1 = homeActivity.v1()) == null) {
                return;
            }
            ObservableField observableField = wVarV1.G5;
            if (iVar != null && (list = iVar.f57211d) != null) {
                ObservableField observableField2 = wVarV1.H5;
                in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(null, "", wVarV1.k5(), list, null, null, new in.swiggy.android.mvvm.home.viewmodel.i(wVarV1, 1), 97);
                dVar.c();
                observableField2.f(dVar);
            }
            observableField.f(iVar);
            observableField.b();
        }
    }

    public final void j(ScenesState scenesState, boolean z, boolean z2, int i2) {
        scenesState.getClass();
        LifecycleOwner lifecycleOwner = this.f42409a;
        in.swiggy.android.discovery.interfaces.b bVar = lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.b ? (in.swiggy.android.discovery.interfaces.b) lifecycleOwner : null;
        if (bVar != null) {
            scenesState.getClass();
            in.swiggy.android.mvvm.services.i iVar = ((DineoutScenesFragment) bVar).c0;
            if (iVar != null) {
                iVar.a(scenesState, z, z2, i2);
            } else {
                Intrinsics.l("toolbarService");
                throw null;
            }
        }
    }

    public final void j0(String str, String str2, Function0 function0) {
        str.getClass();
        function0.getClass();
        if (E() != null) {
            Fragment fragment = this.f42409a;
            fragment.getClass();
            if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment) && fragment.getChildFragmentManager().findFragmentByTag("ItemPassInvalidHalfCardFragment") == null) {
                ItemPassInvalidHalfCardFragment itemPassInvalidHalfCardFragment = new ItemPassInvalidHalfCardFragment();
                itemPassInvalidHalfCardFragment.Q = str;
                itemPassInvalidHalfCardFragment.R = str2;
                itemPassInvalidHalfCardFragment.S = function0;
                in.swiggy.android.dodineoutwidgets.di.a.M(itemPassInvalidHalfCardFragment, fragment.getChildFragmentManager(), "ItemPassInvalidHalfCardFragment", false);
            }
        }
    }

    public final void j1(in.swiggy.matchhours_kit.state.f fVar) {
        MatchHourFloatyView matchHourFloatyViewF1;
        fVar.getClass();
        LifecycleOwner lifecycleOwner = this.f42409a;
        if (lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.e) {
            MatchHourFloatyView matchHourFloatyViewC1 = ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) lifecycleOwner)).C1();
            if (matchHourFloatyViewC1 != null) {
                matchHourFloatyViewC1.u(fVar);
                return;
            }
            return;
        }
        if (lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.d) {
            MatchHourFloatyView matchHourFloatyViewD1 = ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwner)).D1();
            if (matchHourFloatyViewD1 != null) {
                matchHourFloatyViewD1.u(fVar);
                return;
            }
            return;
        }
        if (lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.i) {
            MatchHourFloatyView matchHourFloatyViewE1 = ((SearchFragment) ((in.swiggy.android.discovery.interfaces.i) lifecycleOwner)).E1();
            if (matchHourFloatyViewE1 != null) {
                matchHourFloatyViewE1.u(fVar);
                return;
            }
            return;
        }
        if (!(lifecycleOwner instanceof DiscoveryFragment) || (matchHourFloatyViewF1 = ((DiscoveryFragment) lifecycleOwner).F1()) == null) {
            return;
        }
        matchHourFloatyViewF1.u(fVar);
    }

    public final void k() {
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).d();
        }
    }

    public final void k0(VegModePopupInfo vegModePopupInfo, Function1 function1, boolean z) {
        vegModePopupInfo.getClass();
        function1.getClass();
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) tVar;
            oVar.n();
            AppCompatActivity appCompatActivity = oVar.f57674a;
            appCompatActivity.getClass();
            if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("VegPopupSelectionFragment");
                VegPopupSelectionFragment vegPopupSelectionFragment = fragmentFindFragmentByTag instanceof VegPopupSelectionFragment ? (VegPopupSelectionFragment) fragmentFindFragmentByTag : null;
                if (vegPopupSelectionFragment == null) {
                    vegPopupSelectionFragment = new VegPopupSelectionFragment();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("popup_data", vegModePopupInfo);
                    bundle.putBoolean("is_gourmet_dark", z);
                    bundle.putString("veg_selection_result_key", "veg_selection_result");
                    vegPopupSelectionFragment.setArguments(bundle);
                }
                if (!vegPopupSelectionFragment.isAdded()) {
                    in.swiggy.android.dodineoutwidgets.di.a.M(vegPopupSelectionFragment, supportFragmentManager, "VegPopupSelectionFragment", true);
                }
                in.swiggy.android.widget.multisizemxn.item.n.H(vegPopupSelectionFragment, "veg_selection_result", new b3(3, function1));
            }
        }
    }

    public final void k1(String str, String str2) {
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4;
        in.swiggy.android.discovery.category.h hVarX3;
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT5;
        in.swiggy.android.discovery.category.c cVarS3;
        str.getClass();
        str2.getClass();
        FragmentActivity fragmentActivityRequireActivity = this.f42409a.requireActivity();
        HomeActivity homeActivity = fragmentActivityRequireActivity instanceof HomeActivity ? (HomeActivity) fragmentActivityRequireActivity : null;
        if (homeActivity == null) {
            return;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = homeActivity.v1();
        if (wVarV1 != null && (c0VarT5 = wVarV1.T4()) != null && (cVarS3 = c0VarT5.S3()) != null) {
            cVarS3.X3(str, str2);
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVarV2 = homeActivity.v1();
        if (wVarV2 == null || (c0VarT4 = wVarV2.T4()) == null || (hVarX3 = c0VarT4.X3()) == null) {
            return;
        }
        hVarX3.X3(str, str2);
    }

    public final boolean l() {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        in.swiggy.android.mvvm.home.services.j jVar;
        in.swiggy.android.crosspollination.feature.bottommediasheet.g gVar;
        Fragment fragment = this.f42409a;
        FragmentActivity activity = fragment.getActivity();
        HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
        if (homeActivity != null && (jVar = (in.swiggy.android.mvvm.home.services.j) homeActivity.t1().get()) != null && (gVar = (in.swiggy.android.crosspollination.feature.bottommediasheet.g) jVar.t.getF87262a()) != null && gVar.f39147f) {
            return false;
        }
        FragmentActivity activity2 = fragment.getActivity();
        HomeActivity homeActivity2 = activity2 instanceof HomeActivity ? (HomeActivity) activity2 : null;
        if (homeActivity2 != null && (wVarV1 = homeActivity2.v1()) != null) {
            BusinessLine businessLine = BusinessLine.Instamart;
            businessLine.getClass();
            if (((Boolean) wVarV1.C5.getOrDefault(businessLine.name(), Boolean.FALSE)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public final void l0(String str, BusinessLine businessLine, boolean z) {
        str.getClass();
        businessLine.getClass();
        this.F = str;
        dagger.a aVar = this.z;
        if (aVar == null) {
            Intrinsics.l("commonAppUtil");
            throw null;
        }
        in.swiggy.android.discovery.usecases.g gVar = (in.swiggy.android.discovery.usecases.g) aVar.get();
        Fragment fragment = this.f42409a;
        FragmentActivity activity = fragment.getActivity();
        activity.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
        Object obj = G().get();
        obj.getClass();
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) obj;
        Object obj2 = I().get();
        obj2.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj2;
        Object obj3 = H().get();
        obj3.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj3;
        dagger.a aVar3 = this.p;
        if (aVar3 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        b2 b2VarA = gVar.a(appCompatActivity, kVar, aVar2, str, sharedPreferences, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).a(), new DiscoveryFragmentService$openVoiceSearchHalfCard$delegate$1(2, this, o.class, "handleVoiceSearchQuery", "handleVoiceSearchQuery(Ljava/lang/String;Ljava/lang/String;)V", 0), businessLine, z);
        FragmentActivity activity2 = fragment.getActivity();
        activity2.getClass();
        com.airbnb.lottie.network.f fVar = new com.airbnb.lottie.network.f(activity2, this.G);
        if (fVar.z()) {
            b2VarA.d();
            return;
        }
        Object obj4 = H().get();
        obj4.getClass();
        if (Boolean.valueOf(((SharedPreferences) obj4).getBoolean("record_audio_permission_canbe_asked", true)).booleanValue()) {
            b2VarA.b(fVar);
        } else {
            b2VarA.c(fVar);
        }
    }

    public final void l1(Function1 function1) {
        function1.getClass();
        Context context = this.f42409a.getF30397e();
        if (context != null) {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 33 && androidx.compose.ui.graphics.b.a(context, "android.permission.POST_NOTIFICATIONS") != 0) {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
        }
    }

    public final boolean m() {
        View view;
        LifecycleOwner value;
        Lifecycle lifecycle;
        Fragment fragment = this.f42409a;
        if (!fragment.isAdded() || (view = fragment.getView()) == null || !view.isAttachedToWindow() || view.getWindowToken() == null || (value = fragment.getViewLifecycleOwnerLiveData().getValue()) == null || (lifecycle = value.getLifecycle()) == null) {
            return false;
        }
        return lifecycle.getState().isAtLeast(Lifecycle.State.STARTED);
    }

    public final void m0(boolean z, in.swiggy.android.tejas.feature.instamart.pathways.model.b bVar, Function1 function1) {
        y yVarB1;
        View view;
        bVar.getClass();
        function1.getClass();
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
        if (jVar == null || (yVarB1 = ((DiscoveryWrapperFragment) jVar).B1()) == null) {
            return;
        }
        androidx.compose.runtime.internal.b bVar2 = ((s1) yVarB1.f42432a.t1()).G;
        bVar2.getClass();
        if (bVar2.m()) {
            androidx.databinding.z zVar = (androidx.databinding.z) bVar2.b;
            if (zVar instanceof in.swiggy.android.mxn.databinding.c2) {
                in.swiggy.android.mxn.databinding.c2 c2Var = (in.swiggy.android.mxn.databinding.c2) zVar;
                if (x.f42431a[bVar.d().ordinal()] == 1) {
                    d0 d0VarK = com.airbnb.lottie.n.k(c2Var.x.getContext(), bVar.c());
                    d0VarK.b(new in.swiggy.android.commonsui.bindingadapters.j(d0VarK, function1, c2Var, bVar2, 1));
                }
                androidx.databinding.z zVar2 = (androidx.databinding.z) bVar2.b;
                if (zVar2 == null || (view = zVar2.f10142e) == null) {
                    return;
                }
                view.setVisibility(z ? 0 : 8);
                return;
            }
        }
        bVar2.o(new in.swiggy.android.discovery.fragment.f(4, bVar2, yVarB1, bVar));
        ViewStub viewStub = (ViewStub) bVar2.f6552a;
        if (viewStub != null) {
            viewStub.setVisibility(z ? 0 : 8);
        }
    }

    public final void n(boolean z, BusinessLine businessLine) {
        businessLine.getClass();
        Object obj = this.f42412e.get();
        obj.getClass();
        in.swiggy.android.commonapp_kit.feature.header.location.a.a((in.swiggy.android.commonapp_kit.feature.header.location.a) obj, z, businessLine, 4);
    }

    public final void n0(int i2) {
        Context context = this.f42409a.getF30397e();
        if (context == null) {
            return;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(context, i2);
        ref$ObjectRef.f87429a = mediaPlayerCreate;
        if (mediaPlayerCreate != null) {
            mediaPlayerCreate.setOnCompletionListener(new h(ref$ObjectRef, 0));
        }
        MediaPlayer mediaPlayer = (MediaPlayer) ref$ObjectRef.f87429a;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    public final void o(boolean z) {
        LifecycleOwner lifecycleOwner = this.f42409a;
        in.swiggy.android.discovery.interfaces.d dVar = lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.d ? (in.swiggy.android.discovery.interfaces.d) lifecycleOwner : null;
        if (dVar != null) {
            LayoutInflater.Factory activity = ((FoodDiscoveryFragment) dVar).getActivity();
            in.swiggy.android.discovery.interfaces.h hVar = activity instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity : null;
            if (hVar != null) {
                in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4 = ((HomeActivity) hVar).v1().T4();
                boolean zBooleanValue = ((Boolean) c0VarT4.f57828l.invoke()).booleanValue();
                c0VarT4.h2 = z;
                if (zBooleanValue) {
                    c0VarT4.c4().f(c0VarT4.Z3().a(z ? in.swiggy.android.commonapp.e.black : in.swiggy.android.commonapp.e.gourmet_dark_bg_primary));
                } else {
                    c0VarT4.c4().f(-1);
                }
            }
        }
    }

    public final void o0(List list, String str, BusinessLine businessLine) {
        in.swiggy.android.feature.bottombar.l1bottombar.a aVarE1;
        str.getClass();
        businessLine.getClass();
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
        if (jVar == null || (aVarE1 = ((DiscoveryWrapperFragment) jVar).E1()) == null) {
            return;
        }
        ((in.swiggy.android.feature.bottombar.l1bottombar.e) aVarE1).e(list, str, businessLine);
    }

    public final void p(Function1 function1, BusinessLine businessLine) {
        String strA1;
        Pair pair;
        in.swiggy.android.permission.d dVar;
        in.swiggy.android.permission.c cVar;
        function1.getClass();
        businessLine.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 33) {
            function1.invoke(Boolean.TRUE);
            return;
        }
        Fragment fragment = this.f42409a;
        if (fragment instanceof DiscoveryFragment) {
            DiscoveryFragment discoveryFragment = (DiscoveryFragment) fragment;
            strA1 = discoveryFragment.B1().s();
            dagger.a aVar = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).J2;
            if (aVar == null) {
                Intrinsics.l("pnPermissionHelper");
                throw null;
            }
            pair = new Pair(aVar.get(), discoveryFragment.o2);
        } else {
            if (!(fragment instanceof SearchFragment)) {
                return;
            }
            SearchFragment searchFragment = (SearchFragment) fragment;
            strA1 = searchFragment.a1();
            dagger.a aVar2 = ((in.swiggy.android.feature.search.v) searchFragment.u1()).i2;
            if (aVar2 == null) {
                Intrinsics.l("pnPermissionHelper");
                throw null;
            }
            pair = new Pair(aVar2.get(), searchFragment.o2);
        }
        Object obj = pair.f87263a;
        obj.getClass();
        in.swiggy.android.discovery.permissions.pushnotification.c cVar2 = (in.swiggy.android.discovery.permissions.pushnotification.c) obj;
        in.swiggy.android.permission.e eVar = (in.swiggy.android.permission.e) pair.b;
        fragment.getClass();
        strA1.getClass();
        eVar.getClass();
        Context context = fragment.getF30397e();
        if (context != null && (i2 < 33 || androidx.compose.ui.graphics.b.a(context, "android.permission.POST_NOTIFICATIONS") == 0)) {
            function1.invoke(Boolean.TRUE);
            return;
        }
        if (cVar2.f42292f == null) {
            FragmentActivity activity = fragment.getActivity();
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            in.swiggy.android.composer.common.t tVar = new in.swiggy.android.composer.common.t(1, function1);
            in.swiggy.android.discovery.permissions.pushnotification.b bVar = new in.swiggy.android.discovery.permissions.pushnotification.b(cVar2, 1);
            in.swiggy.android.commons.utils.a aVar3 = cVar2.f42290d;
            if (aVar3 == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            in.swiggy.android.discovery.permissions.pushnotification.d dVar2 = new in.swiggy.android.discovery.permissions.pushnotification.d(eVar, appCompatActivity, tVar, bVar, businessLine, ((in.swiggy.android.dependencyconfig.d) aVar3).a());
            in.swiggy.android.analytics.interfaces.a aVar4 = cVar2.f42289c;
            if (aVar4 == null) {
                Intrinsics.l("mSwiggyEventHandler");
                throw null;
            }
            dVar2.f42304j = strA1;
            dVar2.f42303i = aVar4;
            in.swiggy.android.mvvm.services.k kVarB = cVar2.b();
            in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.b;
            if (cVar3 == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            dVar2.f42301g = kVarB;
            dVar2.f42302h = cVar3;
            cVar2.f42292f = dVar2;
        }
        in.swiggy.android.discovery.permissions.pushnotification.d dVar3 = cVar2.f42292f;
        if (dVar3 == null || (dVar = dVar3.f42296a) == null || (cVar = dVar.f62154d) == null) {
            return;
        }
        cVar.invoke();
    }

    public final void p0() {
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            AppCompatActivity appCompatActivity = ((in.swiggy.android.mvvm.home.services.o) tVar).f57674a;
            HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
            if (homeActivity != null) {
                homeActivity.w = true;
                in.swiggy.android.feature.dineout.loyalty.g gVar = homeActivity.v;
                if (gVar == null || !gVar.e()) {
                    in.swiggy.android.feature.dineout.loyalty.g gVar2 = homeActivity.v;
                    if (gVar2 != null) {
                        gVar2.f();
                    }
                    homeActivity.v = null;
                }
            }
        }
    }

    public final void q() {
        ((in.swiggy.android.mndutils.interfaces.r) this.b.get()).c();
    }

    public final void q0(Function0 function0) {
        View viewG = ((in.swiggy.android.mndutils.interfaces.r) this.b.get()).g();
        if (viewG == null) {
            return;
        }
        if (viewG.getVisibility() == 0) {
            viewG.getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(5, this, viewG, function0));
        } else if (m()) {
            function0.invoke();
        }
    }

    public final void r() {
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).b.x = null;
        }
    }

    public final void r0(String str) {
        String strS;
        Fragment fragment = this.f42409a;
        if (fragment instanceof in.swiggy.android.discovery.interfaces.e) {
            strS = "Home-page";
        } else if (fragment instanceof in.swiggy.android.discovery.interfaces.d) {
            strS = "food-page";
        } else {
            strS = fragment instanceof DiscoveryFragment ? ((in.swiggy.android.discovery.pageviewmodels.k) ((DiscoveryFragment) fragment).u1()).f42242d.s() : null;
        }
        if (strS != null) {
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) I().get();
            in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) I().get();
            if (str == null) {
                str = "-";
            }
            aVar.a(aVar2.t(strS, "defaulting_tooltip_address_changed", str, 9999));
        }
    }

    public final void s() {
        in.swiggy.android.feature.bottombar.l1bottombar.a aVarE1;
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
        if (jVar == null || (aVarE1 = ((DiscoveryWrapperFragment) jVar).E1()) == null) {
            return;
        }
        ((in.swiggy.android.feature.bottombar.l1bottombar.e) aVarE1).b();
    }

    public final void s0(Function1 function1) {
        function1.getClass();
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).t0(function1);
        }
    }

    public final void t() {
        y yVarB1;
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
        if (jVar == null || (yVarB1 = ((DiscoveryWrapperFragment) jVar).B1()) == null) {
            return;
        }
        yVarB1.s();
    }

    public final void t0(in.swiggy.android.discovery.fragment.d dVar) {
        dVar.getClass();
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).u0(dVar);
        }
    }

    public final void u() {
        String name;
        if (E() != null) {
            Fragment fragment = this.f42409a;
            fragment.getClass();
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            childFragmentManager.getClass();
            if (LiteModeHalfCardFragment.b2.getClass().isAnonymousClass()) {
                name = in.swiggy.android.discovery.sheets.a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = in.swiggy.android.discovery.sheets.a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(name);
            LiteModeHalfCardFragment liteModeHalfCardFragment = fragmentFindFragmentByTag instanceof LiteModeHalfCardFragment ? (LiteModeHalfCardFragment) fragmentFindFragmentByTag : null;
            if (liteModeHalfCardFragment != null) {
                liteModeHalfCardFragment.dismiss();
            }
        }
    }

    public final void u0(in.swiggy.android.mndutils.model.g gVar) {
        gVar.getClass();
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.mndutils.interfaces.w wVar = parentFragment instanceof in.swiggy.android.mndutils.interfaces.w ? (in.swiggy.android.mndutils.interfaces.w) parentFragment : null;
        if (wVar != null) {
            gVar.getClass();
            ((s0) ((CollectionViewPagerFragment) wVar).u1()).a4().S3(gVar);
        }
    }

    public final void v() {
        ((in.swiggy.android.mndutils.interfaces.r) this.b.get()).k();
    }

    public final void v0(in.swiggy.android.mndutils.model.i iVar) {
        iVar.getClass();
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.mndutils.interfaces.w wVar = parentFragment instanceof in.swiggy.android.mndutils.interfaces.w ? (in.swiggy.android.mndutils.interfaces.w) parentFragment : null;
        if (wVar != null) {
            CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) wVar;
            ((s0) collectionViewPagerFragment.u1()).A.f(false);
            ((s0) collectionViewPagerFragment.u1()).w.f(iVar);
            ((s0) collectionViewPagerFragment.u1()).a4().R3(true);
            ((s0) collectionViewPagerFragment.u1()).a4().f43287l.f(true);
            ((s0) collectionViewPagerFragment.u1()).x = true;
            in.swiggy.android.analytics.gtm.c cVarS = collectionViewPagerFragment.C1().s(((s0) collectionViewPagerFragment.u1()).j(), "impression-image-card-item", iVar.f57217j, 9999, "-", p0.c());
            if (cVarS != null) {
                collectionViewPagerFragment.C1().a(cVarS);
            }
        }
    }

    public final void w(boolean z) {
        ((in.swiggy.android.mndutils.interfaces.r) this.b.get()).d(z);
    }

    public final void w0(int i2) {
        in.swiggy.android.widget.grid.rxcards.view.di.b.d0(i2, in.swiggy.android.widget.list.expandable.cta.di.a.Q(this.f42409a));
    }

    public final void x(String str, List list) {
        list.getClass();
        str.getClass();
        ((in.swiggy.android.clusterwidget.masthead.k) this.A.getF87262a()).b(str, list);
    }

    public final void x0(boolean z) {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4;
        in.swiggy.android.mndutils.interfaces.t tVar = this.E;
        if (tVar != null) {
            AppCompatActivity appCompatActivity = ((in.swiggy.android.mvvm.home.services.o) tVar).f57674a;
            HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
            if (homeActivity == null || (wVarV1 = homeActivity.v1()) == null || (c0VarT4 = wVarV1.T4()) == null) {
                return;
            }
            c0VarT4.n = z;
            if (z) {
                c0VarT4.u.f(0);
            }
        }
    }

    public final void y(List list) {
        list.getClass();
        dagger.a aVar = this.C;
        if (aVar != null) {
            ((in.swiggy.android.clusterwidget.themedCluster.a) aVar.get()).a(list);
        } else {
            Intrinsics.l("themedClusterAssetPrefetchingHandler");
            throw null;
        }
    }

    public final void y0(String str) {
        LifecycleOwner parentFragment = this.f42409a.getParentFragment();
        in.swiggy.android.mndutils.interfaces.w wVar = parentFragment instanceof in.swiggy.android.mndutils.interfaces.w ? (in.swiggy.android.mndutils.interfaces.w) parentFragment : null;
        if (wVar != null) {
            CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) wVar;
            ((s0) collectionViewPagerFragment.u1()).o = str;
            in.swiggy.android.discovery.viewmodels.o oVarA4 = ((s0) collectionViewPagerFragment.u1()).a4();
            if (str == null) {
                oVarA4.getClass();
            } else {
                oVarA4.f43283h = str;
            }
        }
    }

    public final void z(Function1 function1) {
        c1 c1Var;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView;
        c1 c1Var2;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView2;
        androidx.compose.runtime.internal.b bVar;
        androidx.compose.runtime.internal.b bVar2;
        c1 c1Var3;
        function1.getClass();
        Fragment fragment = this.f42409a;
        if (fragment instanceof DiscoveryFragment) {
            if (((DiscoveryFragment) fragment).B1().k() == DiscoveryType.COLLECTION) {
                androidx.databinding.z zVar = (androidx.databinding.z) ((z0) ((DiscoveryFragment) fragment).t1()).y.b;
                o0 o0Var = zVar instanceof o0 ? (o0) zVar : null;
                SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = (o0Var == null || (c1Var3 = o0Var.L) == null) ? null : c1Var3.w;
                if (swiggyCommonRecyclerView3 != null) {
                    d1 layoutManager = swiggyCommonRecyclerView3.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    function1.invoke(linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.d1()) : null);
                    return;
                }
                return;
            }
            androidx.databinding.z zVar2 = (androidx.databinding.z) ((z0) ((DiscoveryFragment) fragment).t1()).A.b;
            a1 a1Var = zVar2 instanceof a1 ? (a1) zVar2 : null;
            androidx.databinding.z zVar3 = (a1Var == null || (bVar2 = a1Var.z) == null) ? null : (androidx.databinding.z) bVar2.b;
            in.swiggy.android.commonapp.databinding.q0 q0Var = zVar3 instanceof in.swiggy.android.commonapp.databinding.q0 ? (in.swiggy.android.commonapp.databinding.q0) zVar3 : null;
            androidx.databinding.z zVar4 = (a1Var == null || (bVar = a1Var.A) == null) ? null : (androidx.databinding.z) bVar.b;
            r0 r0Var = zVar4 instanceof r0 ? (r0) zVar4 : null;
            if (q0Var != null && (c1Var2 = q0Var.D) != null && (swiggyCommonRecyclerView2 = c1Var2.w) != null) {
                d1 layoutManager2 = swiggyCommonRecyclerView2.getLayoutManager();
                LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                function1.invoke(linearLayoutManager2 != null ? Integer.valueOf(linearLayoutManager2.d1()) : null);
            }
            if (r0Var == null || (c1Var = r0Var.A) == null || (swiggyCommonRecyclerView = c1Var.w) == null) {
                return;
            }
            d1 layoutManager3 = swiggyCommonRecyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager3 = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
            function1.invoke(linearLayoutManager3 != null ? Integer.valueOf(linearLayoutManager3.d1()) : null);
        }
    }

    public final void z0() {
        in.swiggy.android.widget.grid.rxcards.view.di.b.A(Color.parseColor("#00000000"), this.f42409a.requireActivity());
    }
}
