package in.swiggy.android.dogallery.ui;

import android.view.View;
import androidx.activity.i0;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.z;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dovoucher.views.VoucherCartCrouton;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1;
import in.swiggy.android.imCart.customisation.ui.BaseIMVariantSelectionFragment;
import in.swiggy.android.imOverlay.ui.ImFullScreenPreviewFragment;
import in.swiggy.android.instamart_tooltip_kit.m0;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.menu.header.w;
import in.swiggy.android.menupage.subpages.badgeinfo.fragment.MenuBadgeInfoBottomSheetFragment;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.mxn.databinding.r1;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.LargeEntityTileWidget;
import in.swiggy.android.nux.loginsignup.notificationpermission.fragment.NotificationPermissionFragment;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.orderdetails.fragments.OrderDetailsFragment;
import in.swiggy.android.referral.xml.views.ReferralErrorView;
import in.swiggy.android.referral.xml.views.ReferralShimmerView;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import j$.time.Instant;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47100a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f47100a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i0 onBackPressedDispatcher;
        SwiggyLynxWebView swiggyLynxWebView;
        in.swiggy.android.tejas.feature.floatingprogressbutton.model.c cVar;
        in.swiggy.android.tejas.feature.floatingprogressbutton.model.b bVarA;
        View view2;
        List listK0;
        int i2 = this.f47100a;
        int iH = 0;
        iH = 0;
        iH = 0;
        Boolean boolValueOf = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = DineoutGalleryFragment.c1;
                FragmentActivity activity = ((DineoutGalleryFragment) obj).getActivity();
                if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                    return;
                }
                onBackPressedDispatcher.c();
                return;
            case 1:
                int i4 = VoucherCartCrouton.f47566c;
                ((in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) obj).q.invoke();
                return;
            case 2:
                int i5 = LandingCollectionFragment.X1;
                ((LandingCollectionFragment) obj).requireActivity().onBackPressed();
                return;
            case 3:
                UserPhoneNumberConsentActivity userPhoneNumberConsentActivity = (UserPhoneNumberConsentActivity) obj;
                int i6 = UserPhoneNumberConsentActivity.A;
                userPhoneNumberConsentActivity.onBackPressed();
                ((in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity.D0()).U3();
                return;
            case 4:
                in.swiggy.android.feature.web.service.e eVar = (in.swiggy.android.feature.web.service.e) obj;
                WebviewActivity webviewActivity = eVar.f50682j;
                if (!webviewActivity.O0().canGoBack()) {
                    ((m) eVar.f12629a).l1();
                    return;
                } else if (webviewActivity.F.Y.startsWith(((in.swiggy.android.feature.web.a) eVar.q).f50662i)) {
                    eVar.H(((in.swiggy.android.feature.web.a) eVar.q).f50660g);
                    return;
                } else {
                    webviewActivity.O0().goBack();
                    return;
                }
            case 5:
                PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet = (PCFilterSeeAllBottomSheet) obj;
                pCFilterSeeAllBottomSheet.Z1 = true;
                pCFilterSeeAllBottomSheet.dismiss();
                return;
            case 6:
                in.swiggy.android.foodcart.partialcart.j jVar = (in.swiggy.android.foodcart.partialcart.j) obj;
                in.swiggy.android.foodcart.partialcart.i iVar = jVar.u;
                View view3 = jVar.f51204a;
                View view4 = jVar.p;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                jVar.f51214l = false;
                jVar.o = false;
                jVar.s();
                CartLynxFragment cartLynxFragmentO = jVar.o();
                if (cartLynxFragmentO != null && (swiggyLynxWebView = cartLynxFragmentO.F2) != null) {
                    swiggyLynxWebView.reload();
                }
                view3.removeCallbacks(iVar);
                view3.post(iVar);
                return;
            case 7:
                ((in.swiggy.android.feature.home.b) obj).invoke();
                return;
            case 8:
                int i7 = AddressFragment.C0;
                ((AddressFragment) obj).l1();
                return;
            case 9:
                in.swiggy.android.commonapp.navigator.d dVar = ScenesOnboardingDialogFragment.A0;
                in.swiggy.android.fragments.scenesOnboarding.d dVar2 = (in.swiggy.android.fragments.scenesOnboarding.d) ((ScenesOnboardingDialogFragment) obj).v1();
                ArrayList arrayList = dVar2.f51527f;
                in.swiggy.android.widget_item_floating_progress_button.b bVar = (in.swiggy.android.widget_item_floating_progress_button.b) dVar2.f51529h.b;
                if (bVar != null && (cVar = bVar.f79376a) != null && (bVarA = cVar.a()) != null) {
                    iH = bVarA.h();
                }
                if (arrayList.size() >= iH) {
                    MarketPlaces marketPlaces = MarketPlaces.EVENTS;
                    in.swiggy.android.tejas.feature.scenes.onboarding.a aVar = new in.swiggy.android.tejas.feature.scenes.onboarding.a(marketPlaces.getMarketplace().getBusinessLineId(), marketPlaces.getMarketplace().getMarketplaceId());
                    String strG = androidx.compose.ui.unit.a.g();
                    String string = UUID.randomUUID().toString();
                    String str = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS'Z'").withZone(ZoneOffset.UTC).format(Instant.now());
                    str.getClass();
                    in.swiggy.android.tejas.feature.scenes.onboarding.c cVar2 = new in.swiggy.android.tejas.feature.scenes.onboarding.c(strG, string, str);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new in.swiggy.android.tejas.feature.scenes.onboarding.e(new in.swiggy.android.tejas.feature.scenes.onboarding.b(arrayList)));
                    in.swiggy.android.tejas.feature.scenes.onboarding.d dVar3 = new in.swiggy.android.tejas.feature.scenes.onboarding.d(aVar, cVar2, arrayList2);
                    if (!dVar2.G) {
                        dVar2.G = true;
                        u1 u1Var = dVar2.F;
                        if (u1Var != null) {
                            p.c(u1Var);
                        }
                        dVar2.F = n.w(ViewModelKt.getViewModelScope(dVar2), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ScenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1(null, dVar2, dVar3), 2);
                    }
                    String strB0 = CollectionsKt.b0(arrayList, ",", null, null, null, 62);
                    in.swiggy.android.analytics.interfaces.a aVar2 = dVar2.f51534m;
                    if (aVar2 == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    aVar2.d(aVar2.f(9999, dVar2.f51526e, "confirm_vibe", "", com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap)));
                    return;
                }
                return;
            case 10:
                int i8 = BaseIMVariantSelectionFragment.a2;
                ((BaseIMVariantSelectionFragment) obj).dismiss();
                return;
            case 11:
                ((ImFullScreenPreviewFragment) obj).getParentFragmentManager().popBackStack();
                return;
            case 12:
                in.swiggy.android.mxn.instamart.grid.viewModel.a aVar3 = ((in.swiggy.android.instamart_tooltip_kit.d) obj).f54327c;
                if (aVar3 != null) {
                    aVar3.invoke();
                    return;
                }
                return;
            case 13:
                in.swiggy.android.mxn.instamart.grid.viewModel.a aVar4 = ((m0) obj).b;
                if (aVar4 != null) {
                    aVar4.invoke();
                    return;
                }
                return;
            case 14:
                in.swiggy.android.commonapp.navigator.e eVar2 = SplitPageOverlayFragment.W1;
                ((SplitPageOverlayFragment) obj).B1();
                return;
            case 15:
                in.swiggy.android.instamartcommons.imReels.fragment.b bVar2 = ((in.swiggy.android.instamartcommons.imReels.adapter.c) obj).f55132l;
                if (bVar2 != null) {
                    bVar2.invoke();
                    return;
                }
                return;
            case 16:
                ((w) obj).invoke();
                return;
            case 17:
                MenuBadgeInfoBottomSheetFragment menuBadgeInfoBottomSheetFragment = (MenuBadgeInfoBottomSheetFragment) obj;
                menuBadgeInfoBottomSheetFragment.c2 = true;
                ((in.swiggy.android.menupage.subpages.badgeinfo.viewmodel.a) menuBadgeInfoBottomSheetFragment.E1()).R3("Got it");
                menuBadgeInfoBottomSheetFragment.dismissAllowingStateLoss();
                return;
            case 18:
                ((in.swiggy.android.mxn.grid.basevm.b) obj).invoke();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                LargeEntityTileWidget largeEntityTileWidget = (LargeEntityTileWidget) obj;
                r1 r1Var = largeEntityTileWidget.b;
                if (!r1Var.H.m()) {
                    r1Var.w.performClick();
                    return;
                }
                androidx.compose.runtime.internal.b bVar3 = r1Var.H;
                bVar3.getClass();
                z zVar = (z) bVar3.b;
                AppCompatImageView appCompatImageView = (zVar == null || (view2 = zVar.f10142e) == null) ? null : (AppCompatImageView) view2.findViewById(com.swiggy.android.dw.renderer.view.e.mute_unmute_button);
                if (appCompatImageView != null) {
                    boolValueOf = Boolean.valueOf(appCompatImageView.getVisibility() == 0);
                }
                if (!Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                    r1Var.w.performClick();
                    return;
                }
                if (appCompatImageView != null) {
                    appCompatImageView.performClick();
                }
                Function0 function0 = largeEntityTileWidget.f58509c;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 20:
                in.swiggy.android.mxn.gifting.grid.viewmodel.items.b bVar4 = (in.swiggy.android.mxn.gifting.grid.viewmodel.items.b) obj;
                com.google.android.exoplayer2.util.k kVar = bVar4.b;
                Object obj2 = bVar4.f59339a;
                if (view == null || (listK0 = bVar4.K0(view)) == null) {
                    listK0 = EmptyList.f87280a;
                }
                kVar.getClass();
                ProductCardWidgetDataModel productCardWidgetDataModel = (ProductCardWidgetDataModel) obj2;
                productCardWidgetDataModel.getClass();
                listK0.getClass();
                kVar.e(EventType.CLICK, null);
                Map mapC = p0.c();
                HashMap map = mapC instanceof HashMap ? (HashMap) mapC : null;
                if (map != null) {
                    map.remove("searchString");
                    map.remove("pageType");
                    map.remove("vposw");
                }
                kotlin.jvm.functions.d dVar4 = (kotlin.jvm.functions.d) kVar.f19720f;
                Pair pair = new Pair("GIFTING_PRODUCT", productCardWidgetDataModel);
                Map mapC2 = map;
                if (map == null) {
                    mapC2 = p0.c();
                }
                dVar4.invoke("OPEN_GIFTING_PDP", null, p0.e(pair, new Pair("INSTAMART_EXTRA_ANALYTICS_DATA", mapC2), new Pair("QUICK_OVERLAY_SHARED_VIEWS", listK0)), null);
                return;
            case 21:
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar3 = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) obj;
                eVar3.f69570a.d(eVar3.f69570a.q(eVar3.p, "click-explore-button", "-", "-", eVar3.o));
                eVar3.n.invoke("deeplink", eVar3.x1, null, null);
                return;
            case 22:
                org.jose4j.jwa.e eVar4 = (org.jose4j.jwa.e) obj;
                boolean zHasFocus = ((in.swiggy.android.nux.databinding.n) eVar4.b).z.hasFocus();
                in.swiggy.android.nux.databinding.n nVar = (in.swiggy.android.nux.databinding.n) eVar4.b;
                if (zHasFocus) {
                    nVar.z.clearFocus();
                    return;
                } else {
                    nVar.z.requestFocus();
                    return;
                }
            case 23:
                NotificationPermissionFragment notificationPermissionFragment = (NotificationPermissionFragment) obj;
                int i9 = NotificationPermissionFragment.x1;
                boolean zB1 = notificationPermissionFragment.B1();
                notificationPermissionFragment.p1 = zB1;
                if (zB1) {
                    com.facebook.appevents.internal.e.P(notificationPermissionFragment.A1(), "NOTIFICATION_DONT_ALLOW_DONE_ONCE", Boolean.TRUE);
                }
                notificationPermissionFragment.g1.f62154d.invoke();
                return;
            case 24:
                boolean z = ((LoginSignupServices) obj).u;
                return;
            case 25:
                String str2 = OrderDetailsFragment.C0;
                ((OrderDetailsFragment) obj).l1();
                return;
            case 26:
                int i10 = ReferralErrorView.b;
                ((in.swiggy.android.referral.xml.models.b) obj).b.invoke();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int i11 = ReferralShimmerView.b;
                ((in.swiggy.android.referral.xml.c) obj).invoke();
                return;
            case 28:
                LynxActivity lynxActivity = (LynxActivity) obj;
                in.swiggy.android.swiggylynx.ui.h hVar = LynxActivity.Companion;
                lynxActivity.w1("from_back");
                lynxActivity.finish();
                return;
            default:
                in.swiggy.android.swiggylynx.ui.h hVar2 = LynxActivity.Companion;
                ((in.swiggy.android.payment.utility.placeorder.e) obj).invoke();
                return;
        }
    }
}
