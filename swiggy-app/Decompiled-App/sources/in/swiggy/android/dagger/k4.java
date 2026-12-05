package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.activities.MultiChatActivity;
import in.swiggy.android.activities.RequestAddressActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.fragments.combinedinventory.OfferAlertDialogFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.menupage.subpages.pockethero.PocketHeroOfferPopUpFragment;
import in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment;
import in.swiggy.android.mxn.instamart.grid.viewModel.marker.GridMarkerBottomSheet;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.track.v4.fragment.OrderItemSummaryHalfCardFragment;
import in.swiggy.android.track.v4.fragment.RatingHalfCardFragment;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class k4 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39834a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f39836d;

    public k4(w1 w1Var, y0 y0Var, int i2) {
        this.f39834a = i2;
        this.f39835c = w1Var;
        this.b = y0Var;
        switch (i2) {
            case 18:
                this.f39836d = new g4(this, 22);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                this.f39836d = new g4(this, 23);
                break;
            case 20:
                this.f39836d = new e0(12, this, w1Var, y0Var);
                break;
            case 21:
                this.f39836d = new com.bureau.backendconfig.di.c(21, w1Var, this);
                break;
            case 22:
                this.f39836d = new g4(this, 24);
                break;
            case 23:
                this.f39836d = new u(w1Var, 24);
                break;
            case 24:
                this.f39836d = new g4(this, 25);
                break;
            default:
                this.f39836d = new g4(this, 21);
                break;
        }
    }

    public in.swiggy.android.searchresults.guidedsearch.d a() {
        w1 w1Var = (w1) this.f39835c;
        return new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
    }

    public androidx.appcompat.view.f b() {
        w1 w1Var = (w1) this.f39835c;
        return new androidx.appcompat.view.f((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get(), (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39834a;
        Object obj2 = this.f39835c;
        Object obj3 = this.b;
        Object obj4 = this.f39836d;
        switch (i2) {
            case 0:
                PocketHeroOfferPopUpFragment pocketHeroOfferPopUpFragment = (PocketHeroOfferPopUpFragment) obj;
                pocketHeroOfferPopUpFragment.N = (dagger.android.c) ((n4) obj3).o.get();
                pocketHeroOfferPopUpFragment.O = (g4) obj4;
                break;
            case 1:
                ProgressiveProfilingMenuBottomSheetFragment progressiveProfilingMenuBottomSheetFragment = (ProgressiveProfilingMenuBottomSheetFragment) obj;
                progressiveProfilingMenuBottomSheetFragment.x1 = (dagger.android.c) ((n4) obj3).o.get();
                progressiveProfilingMenuBottomSheetFragment.A1 = (v3) obj4;
                break;
            case 2:
                MultiChatActivity multiChatActivity = (MultiChatActivity) obj;
                multiChatActivity.f27359i = (dagger.android.c) ((v3) obj4).get();
                w1 w1Var = (w1) obj2;
                multiChatActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                multiChatActivity.n = dagger.internal.b.a(w1Var.N);
                multiChatActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                multiChatActivity.p = (SharedPreferences) w1Var.f40459d.get();
                multiChatActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                multiChatActivity.r = w1Var.M0();
                multiChatActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                multiChatActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                multiChatActivity.u = dagger.internal.b.a(w1Var.t);
                multiChatActivity.v = (dagger.b) w1Var.x7.f27364a;
                multiChatActivity.C = (in.swiggy.android.feature.chatbubble.v2.manager.f) w1Var.z7.get();
                break;
            case 3:
                OfferAlertDialogFragment offerAlertDialogFragment = (OfferAlertDialogFragment) obj;
                offerAlertDialogFragment.x1 = (dagger.android.c) ((k) ((x0) obj3).f40533g).get();
                offerAlertDialogFragment.A1 = (defpackage.a) obj4;
                w1 w1Var2 = (w1) obj2;
                offerAlertDialogFragment.a2 = (in.swiggy.android.apputils.d0) w1Var2.l3.get();
                offerAlertDialogFragment.b2 = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                break;
            case 4:
                OrderItemSummaryHalfCardFragment orderItemSummaryHalfCardFragment = (OrderItemSummaryHalfCardFragment) obj;
                g6 g6Var = (g6) obj3;
                orderItemSummaryHalfCardFragment.x1 = (dagger.android.c) g6Var.r.get();
                orderItemSummaryHalfCardFragment.A1 = (e0) obj4;
                orderItemSummaryHalfCardFragment.Z1 = (in.swiggy.android.track.v4.repository.e) g6Var.B.get();
                break;
            case 5:
                in.swiggy.android.feature.print.viewmodels.z zVar = (in.swiggy.android.feature.print.viewmodels.z) obj;
                w1 w1Var3 = (w1) obj2;
                zVar.f49861h = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                zVar.f49862i = (in.swiggy.android.imCart.y) w1Var3.E3.get();
                zVar.f49863j = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                e1 e1Var = (e1) obj4;
                zVar.f49864k = (dagger.b) e1Var.f39510k.f27364a;
                zVar.f49865l = (dagger.b) e1Var.f39511l.f27364a;
                zVar.f49866m = dagger.internal.b.a(w1Var3.Y);
                zVar.n = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                zVar.o = dagger.internal.b.a(e1Var.f39503d);
                zVar.p = dagger.internal.b.a(((s0) obj3).f40257j);
                zVar.q = dagger.internal.b.a(w1Var3.o);
                break;
            case 6:
                V2CustomizationHalfFragment v2CustomizationHalfFragment = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment.x1 = (dagger.android.c) ((y4) obj3).f40636m.get();
                v2CustomizationHalfFragment.A1 = (g4) obj4;
                w1 w1Var4 = (w1) obj2;
                v2CustomizationHalfFragment.e2 = (IFeatureFlags) w1Var4.f40463h.get();
                v2CustomizationHalfFragment.f2 = (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get();
                break;
            case 7:
                InstamartVariantSelectionFragment instamartVariantSelectionFragment = (InstamartVariantSelectionFragment) obj;
                instamartVariantSelectionFragment.x1 = (dagger.android.c) ((y4) obj3).f40636m.get();
                instamartVariantSelectionFragment.A1 = (e0) obj4;
                break;
            case 8:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment.x1 = (dagger.android.c) ((y4) obj3).f40636m.get();
                v2ProgressiveCustomizationFragment.A1 = (g4) obj4;
                v2ProgressiveCustomizationFragment.f2 = (in.swiggy.android.commons.utils.a) ((w1) obj2).f40467l.get();
                break;
            case 9:
                GridMarkerBottomSheet gridMarkerBottomSheet = (GridMarkerBottomSheet) obj;
                gridMarkerBottomSheet.x1 = (dagger.android.c) ((y4) obj3).f40636m.get();
                gridMarkerBottomSheet.A1 = (g4) obj4;
                break;
            case 10:
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet = (ItemQuantityHalfCardBottomSheet) obj;
                itemQuantityHalfCardBottomSheet.x1 = (dagger.android.c) ((y4) obj3).f40636m.get();
                itemQuantityHalfCardBottomSheet.A1 = (g4) obj4;
                break;
            case 11:
                SingleStepCustomizationFragment singleStepCustomizationFragment = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment.x1 = (dagger.android.c) ((y4) obj3).f40636m.get();
                singleStepCustomizationFragment.A1 = (g4) obj4;
                w1 w1Var5 = (w1) obj2;
                singleStepCustomizationFragment.e2 = (IFeatureFlags) w1Var5.f40463h.get();
                singleStepCustomizationFragment.h2 = (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get();
                break;
            case 12:
                V2CustomizationHalfFragment v2CustomizationHalfFragment2 = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment2.x1 = (dagger.android.c) ((q4) ((n) obj3).p).get();
                v2CustomizationHalfFragment2.A1 = (g4) obj4;
                w1 w1Var6 = (w1) obj2;
                v2CustomizationHalfFragment2.e2 = (IFeatureFlags) w1Var6.f40463h.get();
                v2CustomizationHalfFragment2.f2 = (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get();
                break;
            case 13:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment2 = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment2.x1 = (dagger.android.c) ((q4) ((n) obj3).p).get();
                v2ProgressiveCustomizationFragment2.A1 = (g4) obj4;
                v2ProgressiveCustomizationFragment2.f2 = (in.swiggy.android.commons.utils.a) ((w1) obj2).f40467l.get();
                break;
            case 14:
                SingleStepCustomizationFragment singleStepCustomizationFragment2 = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment2.x1 = (dagger.android.c) ((q4) ((n) obj3).p).get();
                singleStepCustomizationFragment2.A1 = (g4) obj4;
                w1 w1Var7 = (w1) obj2;
                singleStepCustomizationFragment2.e2 = (IFeatureFlags) w1Var7.f40463h.get();
                singleStepCustomizationFragment2.h2 = (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get();
                break;
            case 15:
                RatingHalfCardFragment ratingHalfCardFragment = (RatingHalfCardFragment) obj;
                g6 g6Var2 = (g6) obj3;
                ratingHalfCardFragment.x1 = (dagger.android.c) g6Var2.r.get();
                ratingHalfCardFragment.A1 = (com.bureau.backendconfig.di.c) obj4;
                ratingHalfCardFragment.Z1 = (in.swiggy.android.track.v4.repository.e) g6Var2.B.get();
                ratingHalfCardFragment.a2 = (in.swiggy.android.track.v4.service.d) g6Var2.G.get();
                break;
            case 16:
                RequestAddressActivity requestAddressActivity = (RequestAddressActivity) obj;
                w1 w1Var8 = (w1) obj2;
                requestAddressActivity.f27359i = (dagger.android.c) w1Var8.o5.get();
                requestAddressActivity.f29812k = (IFeatureFlags) w1Var8.f40463h.get();
                requestAddressActivity.f29813l = new com.moengage.core.internal.repository.e();
                requestAddressActivity.f29814m = (q4) obj4;
                requestAddressActivity.n = (in.swiggy.android.commons.utils.a) w1Var8.f40467l.get();
                break;
            case 17:
                V2CustomizationHalfFragment v2CustomizationHalfFragment3 = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment3.x1 = (dagger.android.c) ((q4) ((y0) obj3).Y).get();
                v2CustomizationHalfFragment3.A1 = (g4) obj4;
                w1 w1Var9 = (w1) obj2;
                v2CustomizationHalfFragment3.e2 = (IFeatureFlags) w1Var9.f40463h.get();
                v2CustomizationHalfFragment3.f2 = (in.swiggy.android.commons.utils.a) w1Var9.f40467l.get();
                break;
            case 18:
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet2 = (ItemQuantityHalfCardBottomSheet) obj;
                itemQuantityHalfCardBottomSheet2.x1 = (dagger.android.c) ((q4) ((y0) obj3).Y).get();
                itemQuantityHalfCardBottomSheet2.A1 = (g4) obj4;
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                IMFeedbackFragment iMFeedbackFragment = (IMFeedbackFragment) obj;
                iMFeedbackFragment.x1 = (dagger.android.c) ((q4) ((y0) obj3).Y).get();
                iMFeedbackFragment.A1 = (g4) obj4;
                break;
            case 20:
                InstamartVariantSelectionFragment instamartVariantSelectionFragment2 = (InstamartVariantSelectionFragment) obj;
                instamartVariantSelectionFragment2.x1 = (dagger.android.c) ((q4) ((y0) obj3).Y).get();
                instamartVariantSelectionFragment2.A1 = (e0) obj4;
                break;
            case 21:
                LynxFragment lynxFragment = (LynxFragment) obj;
                y0 y0Var = (y0) obj3;
                lynxFragment.N = (dagger.android.c) ((q4) y0Var.Y).get();
                lynxFragment.Q = (com.bureau.backendconfig.di.c) obj4;
                w1 w1Var10 = (w1) obj2;
                OkHttpClient okHttpClient = (OkHttpClient) w1Var10.Q8.get();
                in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) w1Var10.o.get();
                in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) w1Var10.v.get();
                in.swiggy.android.analytics.impl.a aVar2 = (in.swiggy.android.analytics.impl.a) w1Var10.Q.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var10.f40459d.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var10.u5.get();
                in.swiggy.android.navigation.a aVar3 = (in.swiggy.android.navigation.a) y0Var.w.get();
                IFoodCartMetadataService iFoodCartMetadataService = (IFoodCartMetadataService) w1Var10.a2.get();
                in.swiggy.android.repositories.saveablecontexts.g gVar = (in.swiggy.android.repositories.saveablecontexts.g) w1Var10.m3.get();
                in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var10.j3.get();
                w1 w1Var11 = y0Var.b;
                lynxFragment.T = new in.swiggy.android.swiggylynx.ui.fragment.di.a(okHttpClient, aVar, bVar, aVar2, sharedPreferences, cVar, dVar, aVar3, iFoodCartMetadataService, gVar, cVar2, new in.swiggy.android.notificationkit.utils.j((in.swiggy.android.mvvm.services.k) w1Var11.r.get(), (in.swiggy.android.apputils.bottombar.d) w1Var11.Q2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var11.Z.get()), (in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get(), (in.swiggy.android.mvvm.services.k) w1Var10.r.get(), (IFeatureFlags) w1Var10.f40463h.get(), w1Var10.u0(), (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var10.S.get(), a(), (in.swiggy.android.swiggylynx.plugin.dinersCart.i) w1Var10.R8.get(), (in.swiggy.android.swiggylynx.plugin.dinersCart.b) w1Var10.S8.get(), (in.swiggy.android.swiggylynx.plugin.dinersCart.a) w1Var10.T8.get(), w1Var10.K0(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var10.W1.get(), (in.swiggy.android.repositories.cart.interfaces.f) w1Var10.X1.get());
                lynxFragment.Y = w1Var10.K0();
                lynxFragment.Z = (in.swiggy.koordinates.compass.core.b) w1Var10.v.get();
                lynxFragment.c0 = (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get();
                lynxFragment.p0 = (SharedPreferences) w1Var10.f40459d.get();
                lynxFragment.A0 = (in.swiggy.android.repositories.interfaces.a) w1Var10.o.get();
                lynxFragment.C0 = (ICartServiceProvider) y0Var.f40593k.get();
                lynxFragment.c1 = (in.swiggy.android.dash.postorder.a) y0Var.B.get();
                lynxFragment.e1 = (in.swiggy.android.dash.postorder.c) y0Var.c0.get();
                lynxFragment.g1 = (in.swiggy.android.dash.postorder.b) y0Var.p0.get();
                lynxFragment.p1 = new in.swiggy.android.accounts.fragmentservices.impl.e((in.swiggy.android.navigation.a) y0Var.w.get(), (SharedPreferences) w1Var11.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var11.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var11.x1.get());
                lynxFragment.x1 = (in.swiggy.android.repositories.interfaces.b) w1Var10.f40466k.get();
                lynxFragment.y1 = (in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get();
                lynxFragment.A1 = (in.swiggy.android.commons.utils.a) w1Var10.f40467l.get();
                lynxFragment.C1 = (in.swiggy.android.apputils.bottombar.c) w1Var10.O2.get();
                lynxFragment.T1 = (io.reactivex.processors.c) w1Var10.W8.get();
                lynxFragment.U1 = (io.reactivex.processors.c) w1Var10.X8.get();
                lynxFragment.V1 = (io.reactivex.processors.a) w1Var10.Y8.get();
                lynxFragment.W1 = (IFeatureFlags) w1Var10.f40463h.get();
                lynxFragment.X1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var10.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var10.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get());
                lynxFragment.Y1 = (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var10.p3.get();
                lynxFragment.Z1 = (in.swiggy.android.feature.ozone.a) w1Var10.X.get();
                lynxFragment.a2 = (in.swiggy.android.payment.utility.inappupi.a) w1Var10.a9.get();
                w1Var10.z0();
                lynxFragment.b2 = (in.swiggy.android.commons.ozone.a) w1Var10.M5.get();
                lynxFragment.c2 = (in.swiggy.android.web.utility.a) w1Var10.b9.get();
                lynxFragment.d2 = (in.swiggy.android.tejas.feature.irctc.a) w1Var10.Z1.get();
                lynxFragment.e2 = (in.swiggy.android.tejas.feature.overlay.a) w1Var10.c9.get();
                lynxFragment.f2 = (in.swiggy.android.deeplink.interfaces.a) w1Var10.V2.get();
                lynxFragment.g2 = (in.swiggy.android.cappingsdk.b) w1Var10.U7.get();
                lynxFragment.h2 = w1Var10.e0();
                lynxFragment.i2 = (in.swiggy.android.utils.s) w1Var10.d9.get();
                w1Var10.t0();
                lynxFragment.j2 = "1487664751476151";
                lynxFragment.k2 = (in.swiggy.android.apputils.c0) w1Var10.s3.get();
                lynxFragment.l2 = (in.swiggy.android.commons.remoteConfig.a) w1Var10.f40464i.get();
                lynxFragment.m2 = (in.swiggy.android.mvvm.services.k) w1Var10.r.get();
                lynxFragment.n2 = a();
                lynxFragment.o2 = (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get();
                lynxFragment.p2 = (in.swiggy.android.repositories.address.a) w1Var10.n.get();
                lynxFragment.q2 = dagger.internal.b.a(w1Var10.e9);
                lynxFragment.r2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var10.P.get();
                lynxFragment.s2 = (in.swiggy.android.feature.loyalty.a) w1Var10.G.get();
                lynxFragment.t2 = (in.swiggy.android.swiggylocation.base.a) w1Var10.f40468m.get();
                lynxFragment.u2 = w1Var10.u0();
                lynxFragment.v2 = (in.swiggy.android.instamart.repository.k) w1Var10.Y.get();
                lynxFragment.x2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var10.W1.get();
                lynxFragment.y2 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var10.X1.get();
                break;
            case 22:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment3 = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment3.x1 = (dagger.android.c) ((q4) ((y0) obj3).Y).get();
                v2ProgressiveCustomizationFragment3.A1 = (g4) obj4;
                v2ProgressiveCustomizationFragment3.f2 = (in.swiggy.android.commons.utils.a) ((w1) obj2).f40467l.get();
                break;
            case 23:
                VegPopupSelectionFragment vegPopupSelectionFragment = (VegPopupSelectionFragment) obj;
                vegPopupSelectionFragment.N = (dagger.android.c) ((q4) ((y0) obj3).Y).get();
                vegPopupSelectionFragment.P = (u) obj4;
                vegPopupSelectionFragment.R = (in.swiggy.android.commons.utils.a) ((w1) obj2).f40467l.get();
                break;
            case 24:
                SingleStepCustomizationFragment singleStepCustomizationFragment3 = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment3.x1 = (dagger.android.c) ((q4) ((y0) obj3).Y).get();
                singleStepCustomizationFragment3.A1 = (g4) obj4;
                w1 w1Var12 = (w1) obj2;
                singleStepCustomizationFragment3.e2 = (IFeatureFlags) w1Var12.f40463h.get();
                singleStepCustomizationFragment3.h2 = (in.swiggy.android.commons.utils.a) w1Var12.f40467l.get();
                break;
            case 25:
                IMFeedbackFragment iMFeedbackFragment2 = (IMFeedbackFragment) obj;
                iMFeedbackFragment2.x1 = (dagger.android.c) ((q4) ((c2) obj3).t).get();
                iMFeedbackFragment2.A1 = (g4) obj4;
                break;
            case 26:
                InstamartVariantSelectionFragment instamartVariantSelectionFragment3 = (InstamartVariantSelectionFragment) obj;
                instamartVariantSelectionFragment3.x1 = (dagger.android.c) ((q4) ((c2) obj3).t).get();
                instamartVariantSelectionFragment3.A1 = (e0) obj4;
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet3 = (ItemQuantityHalfCardBottomSheet) obj;
                itemQuantityHalfCardBottomSheet3.x1 = (dagger.android.c) ((q4) ((c2) obj3).t).get();
                itemQuantityHalfCardBottomSheet3.A1 = (g4) obj4;
                break;
            case 28:
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet4 = (ItemQuantityHalfCardBottomSheet) obj;
                itemQuantityHalfCardBottomSheet4.x1 = (dagger.android.c) ((q4) ((c2) obj3).u).get();
                itemQuantityHalfCardBottomSheet4.A1 = (l5) obj4;
                break;
            default:
                V2CustomizationHalfFragment v2CustomizationHalfFragment4 = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment4.x1 = (dagger.android.c) ((x5) obj3).f40573i.get();
                v2CustomizationHalfFragment4.A1 = (l5) obj4;
                w1 w1Var13 = (w1) obj2;
                v2CustomizationHalfFragment4.e2 = (IFeatureFlags) w1Var13.f40463h.get();
                v2CustomizationHalfFragment4.f2 = (in.swiggy.android.commons.utils.a) w1Var13.f40467l.get();
                break;
        }
    }

    public k4(w1 w1Var, c2 c2Var, char c2) {
        this.f39834a = 28;
        this.f39835c = w1Var;
        this.b = c2Var;
        this.f39836d = new l5(this, 0);
    }

    public k4(w1 w1Var, c2 c2Var, int i2) {
        this.f39834a = i2;
        this.f39835c = w1Var;
        this.b = c2Var;
        switch (i2) {
            case 26:
                this.f39836d = new e0(14, this, w1Var, c2Var);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                this.f39836d = new g4(this, 29);
                break;
            default:
                this.f39836d = new g4(this, 28);
                break;
        }
    }

    public k4(w1 w1Var, n4 n4Var, int i2) {
        this.f39834a = i2;
        switch (i2) {
            case 1:
                this.b = n4Var;
                this.f39835c = new v3(w1Var, this, 1, 23);
                this.f39836d = new v3(w1Var, this, 0, 23);
                break;
            default:
                this.f39835c = w1Var;
                this.b = n4Var;
                this.f39836d = new g4(this, 10);
                break;
        }
    }

    public k4(w1 w1Var, y4 y4Var, int i2) {
        this.f39834a = i2;
        this.f39835c = w1Var;
        this.b = y4Var;
        switch (i2) {
            case 7:
                this.f39836d = new e0(10, this, w1Var, y4Var);
                break;
            case 8:
                this.f39836d = new g4(this, 12);
                break;
            case 9:
                this.f39836d = new g4(this, 13);
                break;
            case 10:
                this.f39836d = new g4(this, 14);
                break;
            case 11:
                this.f39836d = new g4(this, 15);
                break;
            default:
                this.f39836d = new g4(this, 11);
                break;
        }
    }

    public k4(w1 w1Var, int i2) {
        this.f39834a = i2;
        switch (i2) {
            case 16:
                this.f39835c = w1Var;
                int i3 = 9;
                this.b = new q4(w1Var, this, 1, i3);
                this.f39836d = new q4(w1Var, this, 0, i3);
                break;
            default:
                this.f39835c = w1Var;
                this.b = new v3(w1Var, this, 1, 27);
                this.f39836d = new v3(w1Var, this, 0, 27);
                break;
        }
    }

    public k4(w1 w1Var, s0 s0Var, e1 e1Var) {
        this.f39834a = 5;
        this.f39835c = w1Var;
        this.b = s0Var;
        this.f39836d = e1Var;
    }

    public k4(w1 w1Var, x5 x5Var) {
        this.f39834a = 29;
        this.f39835c = w1Var;
        this.b = x5Var;
        this.f39836d = new l5(this, 2);
    }

    public k4(w1 w1Var, n nVar, int i2) {
        this.f39834a = i2;
        switch (i2) {
            case 13:
                this.f39835c = w1Var;
                this.b = nVar;
                this.f39836d = new g4(this, 18);
                break;
            case 14:
                this.f39835c = w1Var;
                this.b = nVar;
                this.f39836d = new g4(this, 19);
                break;
            default:
                this.f39835c = w1Var;
                this.b = nVar;
                this.f39836d = new g4(this, 17);
                break;
        }
    }

    public k4(w1 w1Var, g6 g6Var, int i2) {
        this.f39834a = i2;
        switch (i2) {
            case 15:
                this.f39835c = w1Var;
                this.b = g6Var;
                this.f39836d = new com.bureau.backendconfig.di.c(18, g6Var, this);
                break;
            default:
                this.f39835c = w1Var;
                this.b = g6Var;
                this.f39836d = new e0(9, this, w1Var, g6Var);
                break;
        }
    }

    public k4(w1 w1Var, x0 x0Var) {
        this.f39834a = 3;
        this.f39835c = w1Var;
        this.b = x0Var;
        this.f39836d = new defpackage.a(12);
    }
}
