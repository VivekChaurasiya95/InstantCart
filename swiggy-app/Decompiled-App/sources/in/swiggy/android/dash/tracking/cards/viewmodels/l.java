package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.Barrier;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.maps.model.LatLng;
import com.google.mlkit.genai.common.GenAiException;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dash.tracking.TrackingFragment;
import in.swiggy.android.dash.tracking.map.MapViewModel;
import in.swiggy.android.deeplinks.processor.ReelsLinkProcessor;
import in.swiggy.android.deeplinks.processor.WebLinkProcessorV2;
import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.dish.dishviewmodels.d0;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.compose.tooltip.DismissType;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dls.titleBar.DlsTitleBar;
import in.swiggy.android.dls.titleBar.state.t;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.dodigitalmenu.viewmodel.y;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.dovoucher.viewmodels.p;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.mndutils.interfaces.o;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaVideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.utils.s;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41257a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41258c;

    public /* synthetic */ l(int i2, Object obj, Object obj2) {
        this.f41257a = i2;
        this.b = obj;
        this.f41258c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0179 A[PHI: r11
  0x0179: PHI (r11v90 int) = (r11v89 int), (r11v94 int), (r11v95 int), (r11v96 int), (r11v97 int), (r11v98 int), (r11v99 int), (r11v100 int) binds: [B:36:0x010b, B:38:0x0117, B:40:0x0126, B:42:0x0131, B:44:0x013c, B:46:0x0146, B:48:0x014e, B:50:0x015d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context;
        FragmentManager supportFragmentManager;
        q1 q1VarBeginTransaction;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        int iJ0;
        in.swiggy.android.dls.databinding.m mVar;
        View viewU;
        AnalyticsData analyticsData;
        int i2 = this.f41257a;
        String str = "";
        Map<String, String> extraData = null;
        Object obj = this.f41258c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                MediaVideoCard mediaVideoCard = ((m) obj).f41259j;
                String creativeId = mediaVideoCard.getCreativeId();
                String thumbnailId = mediaVideoCard.getThumbnailId();
                TrackingFragment trackingFragment = ((in.swiggy.android.dash.tracking.cards.a) obj2).f41214a;
                if (creativeId != null && (context = trackingFragment.getContext()) != null) {
                    Intent intent = new Intent();
                    intent.setAction("in.swiggy.android.ACTION_FULLSCREEN_VIDEO");
                    intent.setPackage(context.getPackageName());
                    intent.putExtra("videoId", creativeId);
                    intent.putExtra("thumbnailId", thumbnailId);
                    trackingFragment.startActivity(intent);
                }
                return Unit.f87273a;
            case 1:
                Function0 function0 = (Function0) obj;
                ((MapViewModel) obj2).t.onNext(in.swiggy.android.dash.tracking.map.e.f41324a);
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 2:
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj2;
                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, appCompatActivity.getPackageName(), null));
                appCompatActivity.startActivity(intent2);
                ((in.swiggy.android.swiggylynx.plugin.addressplugin.a) obj).invoke();
                return Unit.f87273a;
            case 3:
                in.swiggy.android.commonapp.navigator.a aVar = DineoutHalfCardDialogFragment.e2;
                in.swiggy.android.mndutils.interfaces.h hVar = (in.swiggy.android.mndutils.interfaces.h) ((o) obj2);
                AdditionalInfo additionalInfo = hVar.f57138a;
                String str2 = hVar.b;
                BusinessLine businessLine = hVar.f57139c;
                aVar.getClass();
                additionalInfo.getClass();
                str2.getClass();
                businessLine.getClass();
                DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment = new DineoutHalfCardDialogFragment();
                kotlin.reflect.k[] kVarArr = DineoutHalfCardDialogFragment.f2;
                dineoutHalfCardDialogFragment.a2.O(dineoutHalfCardDialogFragment, kVarArr[0], additionalInfo);
                dineoutHalfCardDialogFragment.b2.O(dineoutHalfCardDialogFragment, kVarArr[1], str2);
                dineoutHalfCardDialogFragment.c2.O(dineoutHalfCardDialogFragment, kVarArr[2], businessLine);
                FragmentActivity fragmentActivity = ((in.swiggy.android.dinersone.navigation.d) obj).f41568d;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (q1VarBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                    q1VarBeginTransaction.g(0, dineoutHalfCardDialogFragment, DineoutHalfCardDialogFragment.g2, 1);
                    q1VarBeginTransaction.f();
                }
                return Unit.f87273a;
            case 4:
                String str3 = (String) obj2;
                in.swiggy.android.discovery.dynamicbottombar.mapper.b bVar = (in.swiggy.android.discovery.dynamicbottombar.mapper.b) obj;
                Uri uri = Uri.parse(str3);
                if (uri == null || (queryParameter = uri.getQueryParameter("screen_type")) == null) {
                    queryParameter = "";
                }
                if (uri != null && (queryParameter2 = uri.getQueryParameter("tags")) != null) {
                    str = queryParameter2;
                }
                boolean zO = com.facebook.appevents.j.O(uri != null ? uri.getQueryParameter("excludePageTabs") : null, false);
                if (queryParameter.equals(DiscoveryType.COLLECTION.getValue()) && str.equals(CollectionType.QUICKS.getValue()) && zO) {
                    DiscoveryFragment discoveryFragment = new DiscoveryFragment();
                    discoveryFragment.setArguments(bVar.b(str3));
                    return discoveryFragment;
                }
                CollectionViewPagerFragment collectionViewPagerFragment = new CollectionViewPagerFragment();
                collectionViewPagerFragment.setArguments(bVar.b(str3));
                return collectionViewPagerFragment;
            case 5:
                int i3 = LandingCollectionFragment.X1;
                return in.swiggy.android.widget.list.expandable.cta.di.a.J(((in.swiggy.android.discovery.dynamicbottombar.mapper.a) obj2).b((String) obj));
            case 6:
                Bundle extras = ((in.swiggy.android.discovery.dynamicbottombar.mapper.g) obj2).f41821a.process((Intent) obj).getExtras();
                extras.getClass();
                LynxFragment lynxFragment = new LynxFragment();
                lynxFragment.setArguments(extras);
                return lynxFragment;
            case 7:
                String str4 = (String) obj2;
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.b bVar2 = (in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.b) obj;
                Uri uri2 = Uri.parse(str4);
                if (uri2 == null || (queryParameter3 = uri2.getQueryParameter("screen_type")) == null) {
                    queryParameter3 = "";
                }
                if (uri2 != null && (queryParameter4 = uri2.getQueryParameter("tags")) != null) {
                    str = queryParameter4;
                }
                boolean zO2 = com.facebook.appevents.j.O(uri2 != null ? uri2.getQueryParameter("excludePageTabs") : null, false);
                if (queryParameter3.equals(DiscoveryType.COLLECTION.getValue()) && str.equals(CollectionType.QUICKS.getValue()) && zO2) {
                    DiscoveryFragment discoveryFragment2 = new DiscoveryFragment();
                    discoveryFragment2.setArguments(bVar2.b(str4));
                    return discoveryFragment2;
                }
                CollectionViewPagerFragment collectionViewPagerFragment2 = new CollectionViewPagerFragment();
                collectionViewPagerFragment2.setArguments(bVar2.b(str4));
                return collectionViewPagerFragment2;
            case 8:
                Uri uri3 = Uri.parse((String) obj2);
                ReelsLinkProcessor reelsLinkProcessor = ((in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.d) obj).f41825a;
                Intent intent3 = new Intent();
                intent3.setData(uri3);
                Intent intentProcess = reelsLinkProcessor.process(intent3);
                String strB = in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE);
                String queryParameter5 = uri3.getQueryParameter("business_line");
                if (queryParameter5 == null) {
                    queryParameter5 = strB;
                }
                String str5 = Intrinsics.e(queryParameter5, strB) ? "DO-Reels" : "swiggy-bites-video";
                in.swiggy.android.perfmetrics.b bVar3 = in.swiggy.android.perfmetrics.h.f62120a;
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("", str5));
                ReelsFragment reelsFragment = new ReelsFragment();
                reelsFragment.setArguments(intentProcess.getExtras());
                Bundle arguments = reelsFragment.getArguments();
                if (arguments != null) {
                    arguments.putBoolean("is_shown_with_bottom_bar", true);
                }
                Bundle arguments2 = reelsFragment.getArguments();
                if (arguments2 != null) {
                    arguments2.putBoolean("is_launched_from_business_line_bottom_bar", true);
                }
                return reelsFragment;
            case 9:
                Bundle extras2 = ((WebLinkProcessorV2) ((in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c) obj2).b).process((Intent) obj).getExtras();
                extras2.getClass();
                LynxFragment lynxFragment2 = new LynxFragment();
                lynxFragment2.setArguments(extras2);
                return lynxFragment2;
            case 10:
                DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) obj2;
                LocationChangeFragment locationChangeFragment = (LocationChangeFragment) obj;
                int i4 = DiscoveryWrapperFragment.g2;
                s sVar = discoveryWrapperFragment.a2;
                if (sVar == null) {
                    Intrinsics.l("launcherIconsUtility");
                    throw null;
                }
                if (sVar.d() && discoveryWrapperFragment.L1()) {
                    discoveryWrapperFragment.H1().p(false, true);
                }
                FragmentActivity activity = locationChangeFragment.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar = (in.swiggy.android.tejas.feature.listing.splitcard.model.f) obj;
                in.swiggy.android.commons.utils.contextservice.c cVar = ((in.swiggy.android.discovery.splitpage.j) obj2).f42547i;
                if (cVar != null) {
                    return ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), fVar.b().getImageId());
                }
                Intrinsics.l("contextService");
                throw null;
            case 12:
                in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar2 = (in.swiggy.android.tejas.feature.listing.splitcard.model.f) obj;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = ((in.swiggy.android.discovery.splitpage.l) obj2).r;
                if (cVar2 != null) {
                    return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), fVar2.b().getImageId());
                }
                Intrinsics.l("contextService");
                throw null;
            case 13:
                in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar3 = (in.swiggy.android.tejas.feature.listing.splitcard.model.f) obj;
                in.swiggy.android.commons.utils.contextservice.c cVar3 = ((in.swiggy.android.discovery.splitpage.m) obj2).f42567i;
                if (cVar3 != null) {
                    return ((in.swiggy.android.commons.utils.contextservice.b) cVar3).A(((in.swiggy.android.commons.utils.contextservice.b) cVar3).r(), fVar3.b().getImageId());
                }
                Intrinsics.l("contextService");
                throw null;
            case 14:
                in.swiggy.android.discovery.splitpage.s sVar2 = (in.swiggy.android.discovery.splitpage.s) obj2;
                String str6 = (String) obj;
                in.swiggy.android.discovery.services.a aVar2 = sVar2.D;
                if (aVar2 == null) {
                    Intrinsics.l("clickActionNavigatorService");
                    throw null;
                }
                aVar2.e(str6, false);
                io.reactivex.disposables.a aVar3 = sVar2.L;
                if (aVar3 != null) {
                    aVar3.dispose();
                }
                io.reactivex.disposables.a aVar4 = new io.reactivex.disposables.a();
                sVar2.L = aVar4;
                aVar4.b(((in.swiggy.android.repositories.saveablecontexts.f) sVar2.c4()).O.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).k(new in.swiggy.android.discovery.splitpage.e(2, new in.swiggy.android.discovery.splitpage.c(sVar2, 2))));
                return Unit.f87273a;
            case 15:
                int i5 = CollectionFragment.w2;
                return in.swiggy.android.instamart_widgets.di.a.x(((in.swiggy.android.discovery.tabs.mapper.a) obj2).b((String) obj));
            case 16:
                DiscoveryFragment discoveryFragment3 = new DiscoveryFragment();
                discoveryFragment3.setArguments(((in.swiggy.android.discovery.tabs.mapper.b) obj2).b((String) obj));
                return discoveryFragment3;
            case 17:
                Bundle bundleB = ((in.swiggy.android.discovery.tabs.mapper.c) obj2).b((String) obj);
                bundleB.getClass();
                LynxFragment lynxFragment3 = new LynxFragment();
                lynxFragment3.setArguments(bundleB);
                return lynxFragment3;
            case 18:
                in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) obj2;
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) obj;
                eVar.D = null;
                in.swiggy.android.facets.a aVar5 = eVar.d2;
                if (aVar5 != null) {
                    in.swiggy.android.facets.a.Y(aVar5, eVar.c0, nVar.e(), null, false, 16);
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.dish.toppicks.c cVar4 = (in.swiggy.android.dish.toppicks.c) obj;
                return in.swiggy.android.commons.utils.contextservice.c.l(((d0) obj2).f43522a.a(), cVar4.u3, cVar4.t3, cVar4.q3.a(), null, 56);
            case 20:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj2, Haptic.Weak);
                Function0 function1 = ((in.swiggy.android.dls.compose.minorActionButton.a) obj).f44445f;
                if (function1 != null) {
                    function1.invoke();
                }
                return Unit.f87273a;
            case 21:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj2, Haptic.Weak);
                ((in.swiggy.android.dls.compose.tooltip.j) obj).f44934e.invoke(DismissType.CTA_DISMISS);
                return Unit.f87273a;
            case 22:
                DlsTitleBar dlsTitleBar = (DlsTitleBar) obj2;
                Context context2 = (Context) obj;
                int i6 = DlsTitleBar.f45270k;
                t tVar = dlsTitleBar.f45271a;
                if (tVar == null) {
                    iJ0 = u.j0(ThemeType.DEFAULT);
                } else {
                    if (tVar == null) {
                        Intrinsics.l("titleBarState");
                        throw null;
                    }
                    iJ0 = u.j0(tVar.f45323e);
                }
                LayoutInflater.from(new ContextThemeWrapper(context2, iJ0)).inflate(in.swiggy.android.dls.m.title_bar_layout, dlsTitleBar);
                int i7 = in.swiggy.android.dls.k.endIcon1Container;
                View viewU2 = com.facebook.appevents.c.u(dlsTitleBar, i7);
                if (viewU2 != null) {
                    in.swiggy.android.clusterwidget.databinding.g gVarA = in.swiggy.android.clusterwidget.databinding.g.a(viewU2);
                    i7 = in.swiggy.android.dls.k.endIcon2Container;
                    View viewU3 = com.facebook.appevents.c.u(dlsTitleBar, i7);
                    if (viewU3 != null) {
                        in.swiggy.android.clusterwidget.databinding.g gVarA2 = in.swiggy.android.clusterwidget.databinding.g.a(viewU3);
                        i7 = in.swiggy.android.dls.k.minor_action_button_container;
                        CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(dlsTitleBar, i7);
                        if (cardContainer != null) {
                            i7 = in.swiggy.android.dls.k.minor_action_button_icon;
                            DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(dlsTitleBar, i7);
                            if (dlsIcon != null) {
                                i7 = in.swiggy.android.dls.k.minor_action_button_text;
                                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(dlsTitleBar, i7);
                                if (dlsTextView != null) {
                                    i7 = in.swiggy.android.dls.k.right_content_barrier;
                                    if (((Barrier) com.facebook.appevents.c.u(dlsTitleBar, i7)) == null || (viewU = com.facebook.appevents.c.u(dlsTitleBar, (i7 = in.swiggy.android.dls.k.startIconContainer))) == null) {
                                        mVar = null;
                                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(dlsTitleBar.getResources().getResourceName(i7)));
                                    } else {
                                        in.swiggy.android.clusterwidget.databinding.g gVarA3 = in.swiggy.android.clusterwidget.databinding.g.a(viewU);
                                        i7 = in.swiggy.android.dls.k.subtitle_text;
                                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(dlsTitleBar, i7);
                                        if (dlsTextView2 != null) {
                                            i7 = in.swiggy.android.dls.k.title_bar_bottom_shadow;
                                            mVar = null;
                                            View viewU4 = com.facebook.appevents.c.u(dlsTitleBar, i7);
                                            if (viewU4 != null) {
                                                i7 = in.swiggy.android.dls.k.title_text;
                                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(dlsTitleBar, i7);
                                                if (dlsTextView3 != null) {
                                                    mVar = new in.swiggy.android.dls.databinding.m(dlsTitleBar, gVarA, gVarA2, cardContainer, dlsIcon, dlsTextView, gVarA3, dlsTextView2, viewU4, dlsTextView3);
                                                }
                                            }
                                        } else {
                                            mVar = null;
                                        }
                                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(dlsTitleBar.getResources().getResourceName(i7)));
                                    }
                                } else {
                                    mVar = null;
                                    com.google.gson.internal.c.s("Missing required view with ID: ".concat(dlsTitleBar.getResources().getResourceName(i7)));
                                }
                            } else {
                                mVar = null;
                                com.google.gson.internal.c.s("Missing required view with ID: ".concat(dlsTitleBar.getResources().getResourceName(i7)));
                            }
                        } else {
                            mVar = null;
                            com.google.gson.internal.c.s("Missing required view with ID: ".concat(dlsTitleBar.getResources().getResourceName(i7)));
                        }
                    } else {
                        mVar = null;
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(dlsTitleBar.getResources().getResourceName(i7)));
                    }
                } else {
                    mVar = null;
                    com.google.gson.internal.c.s("Missing required view with ID: ".concat(dlsTitleBar.getResources().getResourceName(i7)));
                }
                return mVar;
            case 23:
                e0 e0Var = (e0) obj2;
                String str7 = ((y) obj).f46511a;
                e0Var.T4(str7, false);
                e0Var.h5(str7);
                return Unit.f87273a;
            case 24:
                int i8 = VoucherDetailCardFragment.c2;
                ((p) ((VoucherDetailCardFragment) obj2).E1()).g4((SkuData) obj);
                return Unit.f87273a;
            case 25:
                ((in.swiggy.android.feature.address.smartNudges.latLngCorrection.i) obj2).K3((LatLng) obj, false);
                return Unit.f87273a;
            case 26:
                in.swiggy.android.feature.address.smartNudges.latLngCorrection.i iVar = (in.swiggy.android.feature.address.smartNudges.latLngCorrection.i) obj2;
                androidx.camera.core.imagecapture.k kVar = iVar.f47717k;
                kVar.getClass();
                in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) kVar.f1365c;
                aVar6.d(aVar6.t("confirm-address", (String) obj, "-", 9999));
                ((MutableLiveData) iVar.f47715i.b).setValue(Boolean.valueOf(!iVar.f47716j.f47720a.b));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Function1) obj2).invoke((in.swiggy.android.tejas.feature.chathead.models.v2.f) obj);
                return Unit.f87273a;
            case 28:
                in.swiggy.android.feature.explicitSignals.helpers.d dVar = (in.swiggy.android.feature.explicitSignals.helpers.d) obj2;
                RestaurantEntity restaurantEntity = ((in.swiggy.android.widget.rxcards.viewmodels.p) ((in.swiggy.android.widget.rxcards.kit.contracts.g) obj)).f77997a;
                in.swiggy.android.analytics.interfaces.a aVar7 = dVar.f48670h;
                String str8 = dVar.f48667e;
                if (restaurantEntity != null && (analyticsData = restaurantEntity.getAnalyticsData()) != null) {
                    extraData = analyticsData.getExtraData();
                }
                aVar7.a(aVar7.v(-1, str8, "impression-explicit-failure", "", extraData));
                dVar.m(dVar.f48668f.getString(in.swiggy.android.foodcommons.i.hide_error_message));
                return Unit.f87273a;
            default:
                in.swiggy.android.feature.filters.viewmodel.a aVar8 = (in.swiggy.android.feature.filters.viewmodel.a) obj2;
                Function1 function2 = (Function1) obj;
                String str9 = aVar8.x;
                in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                if (Intrinsics.e(str9, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_CHECKBOX) || com.facebook.appevents.j.C((Boolean) aVar8.B.b)) {
                    function2.invoke(aVar8);
                }
                return Unit.f87273a;
        }
    }
}
