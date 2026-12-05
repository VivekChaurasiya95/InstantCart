package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.activities.AddressActivityV2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.feature.calendar.CalendarBottomSheetFragment;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.track.addressUpdate.TrackAddressHalfCardFragment;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeConfirmDialogFragment;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40208a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f40209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40210d;

    public r(w1 w1Var, g1 g1Var, int i2) {
        this.f40208a = i2;
        int i3 = 4;
        int i4 = 5;
        int i5 = 3;
        this.b = w1Var;
        this.f40209c = g1Var;
        switch (i2) {
            case 6:
                this.f40210d = new defpackage.y(this, i3);
                break;
            case 7:
                this.f40210d = new defpackage.y(this, i4);
                break;
            case 8:
                this.f40210d = new e0(0, this, w1Var, g1Var);
                break;
            case 9:
                this.f40210d = new com.bureau.backendconfig.di.c(3, w1Var, this);
                break;
            case 10:
                this.f40210d = new defpackage.y(this, 7);
                break;
            case 11:
                this.f40210d = new defpackage.y(this, 8);
                break;
            case 12:
            case 13:
            case 18:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            case 20:
            case 21:
            case 22:
            default:
                this.f40210d = new defpackage.y(this, i5);
                break;
            case 14:
                this.f40210d = new defpackage.y(this, 11);
                break;
            case 15:
                this.f40210d = new defpackage.y(this, 12);
                break;
            case 16:
                this.f40210d = new u(w1Var, 4);
                break;
            case 17:
                this.f40210d = new u(w1Var, 5);
                break;
            case 23:
                this.f40210d = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.N, w1Var.f40459d, g1Var.T, w1Var.a2, w1Var.f40458c, w1Var.xa, w1Var.W8, w1Var.X8, w1Var.U1, w1Var.wa, w1Var.m3, w1Var.v, w1Var.y1, w1Var.f40465j, w1Var.t, w1Var.f40467l, w1Var.f40464i, w1Var.n, w1Var.Y, w1Var.W1, 1));
                break;
        }
    }

    private final void a(Object obj) {
        CartLynxFragment cartLynxFragment = (CartLynxFragment) obj;
        u2 u2Var = (u2) this.f40209c;
        cartLynxFragment.N = (dagger.android.c) u2Var.q.get();
        w1 w1Var = this.b;
        cartLynxFragment.P = (in.swiggy.android.deeplink.c) w1Var.j3.get();
        cartLynxFragment.Q = (in.swiggy.android.apputils.e) w1Var.F3.get();
        cartLynxFragment.R = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        cartLynxFragment.S = (SharedPreferences) w1Var.f40459d.get();
        cartLynxFragment.T = (in.swiggy.android.payment.utility.inappupi.a) w1Var.a9.get();
        w1Var.z0();
        cartLynxFragment.U = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        cartLynxFragment.V = (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get();
        cartLynxFragment.W = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        cartLynxFragment.X = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        cartLynxFragment.Y = (in.swiggy.android.swiggylynx.headers.b) w1Var.c0.get();
        cartLynxFragment.Z = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        cartLynxFragment.c0 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        cartLynxFragment.p0 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
        cartLynxFragment.A0 = w1Var.K0();
        cartLynxFragment.C0 = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var.S.get();
        cartLynxFragment.c1 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        cartLynxFragment.e1 = dagger.internal.b.a(w1Var.y2);
        cartLynxFragment.g1 = (io.reactivex.processors.a) w1Var.Y8.get();
        cartLynxFragment.p1 = (in.swiggy.android.utils.w) w1Var.Y1.get();
        cartLynxFragment.x1 = w1Var.k();
        cartLynxFragment.y1 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        cartLynxFragment.A1 = (OkHttpClient) w1Var.Q8.get();
        cartLynxFragment.C1 = (in.swiggy.android.swiggylynx.state.b) w1Var.wa.get();
        cartLynxFragment.T1 = (in.swiggy.android.swiggyats.a) w1Var.R7.get();
        cartLynxFragment.U1 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
        cartLynxFragment.V1 = (IFeatureFlags) w1Var.f40463h.get();
        cartLynxFragment.W1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        cartLynxFragment.X1 = new com.moengage.core.internal.repository.e();
        cartLynxFragment.Y1 = (in.swiggy.android.feature.ozone.a) w1Var.X.get();
        cartLynxFragment.Z1 = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
        cartLynxFragment.a2 = (dagger.b) ((dagger.internal.c) this.f40210d).f27364a;
        cartLynxFragment.b2 = (ICartServiceProvider) u2Var.f40374m.get();
        cartLynxFragment.c2 = (ICartOperationsService) w1Var.A0.get();
        cartLynxFragment.d2 = (IFoodCartMetadataService) w1Var.a2.get();
        cartLynxFragment.e2 = new in.swiggy.android.customisationsheets.cart.b();
        cartLynxFragment.f2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        cartLynxFragment.g2 = w1Var.e0();
        cartLynxFragment.h2 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
        cartLynxFragment.i2 = (in.swiggy.android.utils.s) w1Var.d9.get();
        cartLynxFragment.j2 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        cartLynxFragment.k2 = (in.swiggy.android.commons.remoteConfig.a) w1Var.f40464i.get();
        cartLynxFragment.l2 = dagger.internal.b.a(w1Var.ya);
        cartLynxFragment.m2 = new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
        cartLynxFragment.n2 = (in.swiggy.android.repositories.address.a) w1Var.n.get();
        cartLynxFragment.o2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
        cartLynxFragment.p2 = dagger.internal.b.a(w1Var.e9);
        cartLynxFragment.q2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
        cartLynxFragment.r2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
        cartLynxFragment.s2 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
        cartLynxFragment.t2 = dagger.internal.b.a(w1Var.ca);
        cartLynxFragment.u2 = dagger.internal.b.a(w1Var.fa);
        cartLynxFragment.v2 = dagger.internal.b.a(w1Var.Z9);
        cartLynxFragment.w2 = dagger.internal.b.a(w1Var.Y9);
        in.swiggy.android.navigation.a aVar = (in.swiggy.android.navigation.a) u2Var.f40365d.G.get();
        w1 w1Var2 = u2Var.f40364c;
        cartLynxFragment.x2 = new in.swiggy.android.accounts.fragmentservices.impl.e(aVar, (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var2.x1.get());
        cartLynxFragment.y2 = (in.swiggy.android.commonapp.providers.a) u2Var.A0.get();
        cartLynxFragment.z2 = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
        cartLynxFragment.A2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        cartLynxFragment.B2 = w1Var.u0();
        cartLynxFragment.C2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
    }

    private final void b(Object obj) {
        CartLynxFragment cartLynxFragment = (CartLynxFragment) obj;
        m3 m3Var = (m3) this.f40209c;
        cartLynxFragment.N = (dagger.android.c) m3Var.C0.get();
        w1 w1Var = this.b;
        cartLynxFragment.P = (in.swiggy.android.deeplink.c) w1Var.j3.get();
        cartLynxFragment.Q = (in.swiggy.android.apputils.e) w1Var.F3.get();
        cartLynxFragment.R = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        cartLynxFragment.S = (SharedPreferences) w1Var.f40459d.get();
        cartLynxFragment.T = (in.swiggy.android.payment.utility.inappupi.a) w1Var.a9.get();
        w1Var.z0();
        cartLynxFragment.U = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        cartLynxFragment.V = (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get();
        cartLynxFragment.W = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        cartLynxFragment.X = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        cartLynxFragment.Y = (in.swiggy.android.swiggylynx.headers.b) w1Var.c0.get();
        cartLynxFragment.Z = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        cartLynxFragment.c0 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        cartLynxFragment.p0 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
        cartLynxFragment.A0 = w1Var.K0();
        cartLynxFragment.C0 = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var.S.get();
        cartLynxFragment.c1 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        cartLynxFragment.e1 = dagger.internal.b.a(w1Var.y2);
        cartLynxFragment.g1 = (io.reactivex.processors.a) w1Var.Y8.get();
        cartLynxFragment.p1 = (in.swiggy.android.utils.w) w1Var.Y1.get();
        cartLynxFragment.x1 = w1Var.k();
        cartLynxFragment.y1 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        cartLynxFragment.A1 = (OkHttpClient) w1Var.Q8.get();
        cartLynxFragment.C1 = (in.swiggy.android.swiggylynx.state.b) w1Var.wa.get();
        cartLynxFragment.T1 = (in.swiggy.android.swiggyats.a) w1Var.R7.get();
        cartLynxFragment.U1 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
        cartLynxFragment.V1 = (IFeatureFlags) w1Var.f40463h.get();
        cartLynxFragment.W1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        cartLynxFragment.X1 = new com.moengage.core.internal.repository.e();
        cartLynxFragment.Y1 = (in.swiggy.android.feature.ozone.a) w1Var.X.get();
        cartLynxFragment.Z1 = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
        cartLynxFragment.a2 = (dagger.b) ((dagger.internal.c) this.f40210d).f27364a;
        cartLynxFragment.b2 = (ICartServiceProvider) m3Var.w2.get();
        cartLynxFragment.c2 = (ICartOperationsService) w1Var.A0.get();
        cartLynxFragment.d2 = (IFoodCartMetadataService) w1Var.a2.get();
        cartLynxFragment.e2 = new in.swiggy.android.customisationsheets.cart.b();
        cartLynxFragment.f2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        cartLynxFragment.g2 = w1Var.e0();
        cartLynxFragment.h2 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
        cartLynxFragment.i2 = (in.swiggy.android.utils.s) w1Var.d9.get();
        cartLynxFragment.j2 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        cartLynxFragment.k2 = (in.swiggy.android.commons.remoteConfig.a) w1Var.f40464i.get();
        cartLynxFragment.l2 = dagger.internal.b.a(w1Var.ya);
        cartLynxFragment.m2 = new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
        cartLynxFragment.n2 = (in.swiggy.android.repositories.address.a) w1Var.n.get();
        cartLynxFragment.o2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
        cartLynxFragment.p2 = dagger.internal.b.a(w1Var.e9);
        cartLynxFragment.q2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
        cartLynxFragment.r2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
        cartLynxFragment.s2 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
        cartLynxFragment.t2 = dagger.internal.b.a(w1Var.ca);
        cartLynxFragment.u2 = dagger.internal.b.a(w1Var.fa);
        cartLynxFragment.v2 = dagger.internal.b.a(w1Var.Z9);
        cartLynxFragment.w2 = dagger.internal.b.a(w1Var.Y9);
        cartLynxFragment.x2 = m3Var.e();
        cartLynxFragment.y2 = (in.swiggy.android.commonapp.providers.a) m3Var.R3.get();
        cartLynxFragment.z2 = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
        cartLynxFragment.A2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        cartLynxFragment.B2 = w1Var.u0();
        cartLynxFragment.C2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
    }

    public in.swiggy.android.searchresults.guidedsearch.d c() {
        w1 w1Var = this.b;
        return new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40208a;
        w1 w1Var = this.b;
        Object obj2 = this.f40209c;
        dagger.internal.e eVar = this.f40210d;
        switch (i2) {
            case 0:
                AddressActivityV2 addressActivityV2 = (AddressActivityV2) obj;
                addressActivityV2.f27359i = (dagger.android.c) ((k) eVar).get();
                addressActivityV2.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                addressActivityV2.n = dagger.internal.b.a(w1Var.N);
                addressActivityV2.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                addressActivityV2.p = (SharedPreferences) w1Var.f40459d.get();
                addressActivityV2.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                addressActivityV2.r = w1Var.M0();
                addressActivityV2.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                addressActivityV2.t = (IFeatureFlags) w1Var.f40463h.get();
                addressActivityV2.u = dagger.internal.b.a(w1Var.t);
                addressActivityV2.v = (dagger.b) w1Var.x7.f27364a;
                break;
            case 1:
                AddressChangeConfirmDialogFragment addressChangeConfirmDialogFragment = (AddressChangeConfirmDialogFragment) obj;
                addressChangeConfirmDialogFragment.N = (dagger.android.c) ((g6) obj2).r.get();
                addressChangeConfirmDialogFragment.P = (u) eVar;
                addressChangeConfirmDialogFragment.p0 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 2:
                ((BookingCardListActivity) obj).f27359i = (dagger.android.c) ((k) eVar).get();
                break;
            case 3:
                AddressChangeDeclineBottomFragment addressChangeDeclineBottomFragment = (AddressChangeDeclineBottomFragment) obj;
                addressChangeDeclineBottomFragment.x1 = (dagger.android.c) ((v3) ((y3) obj2).p).get();
                addressChangeDeclineBottomFragment.A1 = (u) eVar;
                addressChangeDeclineBottomFragment.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 4:
                AddressChangeDeclineBottomFragment addressChangeDeclineBottomFragment2 = (AddressChangeDeclineBottomFragment) obj;
                addressChangeDeclineBottomFragment2.x1 = (dagger.android.c) ((v3) ((y3) obj2).p).get();
                addressChangeDeclineBottomFragment2.A1 = (u) eVar;
                addressChangeDeclineBottomFragment2.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 5:
                V2CustomizationHalfFragment v2CustomizationHalfFragment = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment.x1 = (dagger.android.c) ((g1) obj2).K.get();
                v2CustomizationHalfFragment.A1 = (defpackage.y) eVar;
                v2CustomizationHalfFragment.e2 = (IFeatureFlags) w1Var.f40463h.get();
                v2CustomizationHalfFragment.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 6:
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet = (ItemQuantityHalfCardBottomSheet) obj;
                itemQuantityHalfCardBottomSheet.x1 = (dagger.android.c) ((g1) obj2).K.get();
                itemQuantityHalfCardBottomSheet.A1 = (defpackage.y) eVar;
                break;
            case 7:
                IMFeedbackFragment iMFeedbackFragment = (IMFeedbackFragment) obj;
                iMFeedbackFragment.x1 = (dagger.android.c) ((g1) obj2).K.get();
                iMFeedbackFragment.A1 = (defpackage.y) eVar;
                break;
            case 8:
                InstamartVariantSelectionFragment instamartVariantSelectionFragment = (InstamartVariantSelectionFragment) obj;
                instamartVariantSelectionFragment.x1 = (dagger.android.c) ((g1) obj2).K.get();
                instamartVariantSelectionFragment.A1 = (e0) eVar;
                break;
            case 9:
                LynxFragment lynxFragment = (LynxFragment) obj;
                g1 g1Var = (g1) obj2;
                lynxFragment.N = (dagger.android.c) g1Var.K.get();
                lynxFragment.Q = (com.bureau.backendconfig.di.c) eVar;
                OkHttpClient okHttpClient = (OkHttpClient) w1Var.Q8.get();
                in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                in.swiggy.android.analytics.impl.a aVar2 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                in.swiggy.android.navigation.a aVar3 = (in.swiggy.android.navigation.a) g1Var.U.get();
                IFoodCartMetadataService iFoodCartMetadataService = (IFoodCartMetadataService) w1Var.a2.get();
                in.swiggy.android.repositories.saveablecontexts.g gVar = (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get();
                in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                w1 w1Var2 = g1Var.f39619c;
                lynxFragment.T = new in.swiggy.android.swiggylynx.ui.fragment.di.a(okHttpClient, aVar, bVar, aVar2, sharedPreferences, cVar, dVar, aVar3, iFoodCartMetadataService, gVar, cVar2, new in.swiggy.android.notificationkit.utils.j((in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.apputils.bottombar.d) w1Var2.Q2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var2.Z.get()), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (IFeatureFlags) w1Var.f40463h.get(), w1Var.u0(), (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var.S.get(), c(), (in.swiggy.android.swiggylynx.plugin.dinersCart.i) w1Var.R8.get(), (in.swiggy.android.swiggylynx.plugin.dinersCart.b) w1Var.S8.get(), (in.swiggy.android.swiggylynx.plugin.dinersCart.a) w1Var.T8.get(), w1Var.K0(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get());
                lynxFragment.Y = w1Var.K0();
                lynxFragment.Z = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                lynxFragment.c0 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                lynxFragment.p0 = (SharedPreferences) w1Var.f40459d.get();
                lynxFragment.A0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                lynxFragment.C0 = (ICartServiceProvider) g1Var.T.get();
                lynxFragment.c1 = (in.swiggy.android.dash.postorder.a) g1Var.Y.get();
                lynxFragment.e1 = (in.swiggy.android.dash.postorder.c) g1Var.Z.get();
                lynxFragment.g1 = (in.swiggy.android.dash.postorder.b) g1Var.c0.get();
                lynxFragment.p1 = g1Var.b();
                lynxFragment.x1 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                lynxFragment.y1 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                lynxFragment.A1 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                lynxFragment.C1 = (in.swiggy.android.apputils.bottombar.c) w1Var.O2.get();
                lynxFragment.T1 = (io.reactivex.processors.c) w1Var.W8.get();
                lynxFragment.U1 = (io.reactivex.processors.c) w1Var.X8.get();
                lynxFragment.V1 = (io.reactivex.processors.a) w1Var.Y8.get();
                lynxFragment.W1 = (IFeatureFlags) w1Var.f40463h.get();
                lynxFragment.X1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                lynxFragment.Y1 = (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get();
                lynxFragment.Z1 = (in.swiggy.android.feature.ozone.a) w1Var.X.get();
                lynxFragment.a2 = (in.swiggy.android.payment.utility.inappupi.a) w1Var.a9.get();
                w1Var.z0();
                lynxFragment.b2 = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
                lynxFragment.c2 = (in.swiggy.android.web.utility.a) w1Var.b9.get();
                lynxFragment.d2 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
                lynxFragment.e2 = (in.swiggy.android.tejas.feature.overlay.a) w1Var.c9.get();
                lynxFragment.f2 = (in.swiggy.android.deeplink.interfaces.a) w1Var.V2.get();
                lynxFragment.g2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
                lynxFragment.h2 = w1Var.e0();
                lynxFragment.i2 = (in.swiggy.android.utils.s) w1Var.d9.get();
                w1Var.t0();
                lynxFragment.j2 = "1487664751476151";
                lynxFragment.k2 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                lynxFragment.l2 = (in.swiggy.android.commons.remoteConfig.a) w1Var.f40464i.get();
                lynxFragment.m2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                lynxFragment.n2 = c();
                lynxFragment.o2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                lynxFragment.p2 = (in.swiggy.android.repositories.address.a) w1Var.n.get();
                lynxFragment.q2 = dagger.internal.b.a(w1Var.e9);
                lynxFragment.r2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
                lynxFragment.s2 = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
                lynxFragment.t2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
                lynxFragment.u2 = w1Var.u0();
                lynxFragment.v2 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                lynxFragment.x2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
                lynxFragment.y2 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
                break;
            case 10:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment.x1 = (dagger.android.c) ((g1) obj2).K.get();
                v2ProgressiveCustomizationFragment.A1 = (defpackage.y) eVar;
                v2ProgressiveCustomizationFragment.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 11:
                SingleStepCustomizationFragment singleStepCustomizationFragment = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment.x1 = (dagger.android.c) ((g1) obj2).K.get();
                singleStepCustomizationFragment.A1 = (defpackage.y) eVar;
                singleStepCustomizationFragment.e2 = (IFeatureFlags) w1Var.f40463h.get();
                singleStepCustomizationFragment.h2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 12:
                TrackAddressHalfCardFragment trackAddressHalfCardFragment = (TrackAddressHalfCardFragment) obj;
                y3 y3Var = (y3) obj2;
                trackAddressHalfCardFragment.N = (dagger.android.c) ((v3) y3Var.p).get();
                trackAddressHalfCardFragment.S = (defpackage.y) eVar;
                trackAddressHalfCardFragment.Z = (in.swiggy.android.navigation.a) y3Var.f40615d.get();
                trackAddressHalfCardFragment.c0 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 13:
                TrackAddressHalfCardFragment trackAddressHalfCardFragment2 = (TrackAddressHalfCardFragment) obj;
                y3 y3Var2 = (y3) obj2;
                trackAddressHalfCardFragment2.N = (dagger.android.c) ((v3) y3Var2.p).get();
                trackAddressHalfCardFragment2.S = (defpackage.y) eVar;
                trackAddressHalfCardFragment2.Z = (in.swiggy.android.navigation.a) y3Var2.f40615d.get();
                trackAddressHalfCardFragment2.c0 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 14:
                ((CalendarBottomSheetFragment) obj).W = (defpackage.y) eVar;
                break;
            case 15:
                MenuV4CouponCardBottomSheetFragment menuV4CouponCardBottomSheetFragment = (MenuV4CouponCardBottomSheetFragment) obj;
                menuV4CouponCardBottomSheetFragment.x1 = (dagger.android.c) ((g1) obj2).K.get();
                menuV4CouponCardBottomSheetFragment.A1 = (defpackage.y) eVar;
                break;
            case 16:
                PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet = (PCFilterSeeAllBottomSheet) obj;
                pCFilterSeeAllBottomSheet.x1 = (dagger.android.c) ((g1) obj2).K.get();
                pCFilterSeeAllBottomSheet.A1 = (u) eVar;
                pCFilterSeeAllBottomSheet.b2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                pCFilterSeeAllBottomSheet.c2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 17:
                VegPopupSelectionFragment vegPopupSelectionFragment = (VegPopupSelectionFragment) obj;
                vegPopupSelectionFragment.N = (dagger.android.c) ((g1) obj2).K.get();
                vegPopupSelectionFragment.P = (u) eVar;
                vegPopupSelectionFragment.R = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 18:
                V2CustomizationHalfFragment v2CustomizationHalfFragment2 = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment2.x1 = (dagger.android.c) ((j1) obj2).B.get();
                v2CustomizationHalfFragment2.A1 = (defpackage.y) eVar;
                v2CustomizationHalfFragment2.e2 = (IFeatureFlags) w1Var.f40463h.get();
                v2CustomizationHalfFragment2.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment2 = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment2.x1 = (dagger.android.c) ((j1) obj2).B.get();
                v2ProgressiveCustomizationFragment2.A1 = (defpackage.y) eVar;
                v2ProgressiveCustomizationFragment2.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 20:
                SingleStepCustomizationFragment singleStepCustomizationFragment2 = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment2.x1 = (dagger.android.c) ((j1) obj2).B.get();
                singleStepCustomizationFragment2.A1 = (defpackage.y) eVar;
                singleStepCustomizationFragment2.e2 = (IFeatureFlags) w1Var.f40463h.get();
                singleStepCustomizationFragment2.h2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 21:
                VegPopupSelectionFragment vegPopupSelectionFragment2 = (VegPopupSelectionFragment) obj;
                vegPopupSelectionFragment2.N = (dagger.android.c) ((j1) obj2).B.get();
                vegPopupSelectionFragment2.P = (u) eVar;
                vegPopupSelectionFragment2.R = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 22:
                CartLynxFragment cartLynxFragment = (CartLynxFragment) obj;
                l6 l6Var = (l6) obj2;
                cartLynxFragment.N = (dagger.android.c) l6Var.n.get();
                cartLynxFragment.P = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                cartLynxFragment.Q = (in.swiggy.android.apputils.e) w1Var.F3.get();
                cartLynxFragment.R = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                cartLynxFragment.S = (SharedPreferences) w1Var.f40459d.get();
                cartLynxFragment.T = (in.swiggy.android.payment.utility.inappupi.a) w1Var.a9.get();
                w1Var.z0();
                cartLynxFragment.U = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                cartLynxFragment.V = (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get();
                cartLynxFragment.W = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                cartLynxFragment.X = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                cartLynxFragment.Y = (in.swiggy.android.swiggylynx.headers.b) w1Var.c0.get();
                cartLynxFragment.Z = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                cartLynxFragment.c0 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                cartLynxFragment.p0 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                cartLynxFragment.A0 = w1Var.K0();
                cartLynxFragment.C0 = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var.S.get();
                cartLynxFragment.c1 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                cartLynxFragment.e1 = dagger.internal.b.a(w1Var.y2);
                cartLynxFragment.g1 = (io.reactivex.processors.a) w1Var.Y8.get();
                cartLynxFragment.p1 = (in.swiggy.android.utils.w) w1Var.Y1.get();
                cartLynxFragment.x1 = w1Var.k();
                cartLynxFragment.y1 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                cartLynxFragment.A1 = (OkHttpClient) w1Var.Q8.get();
                cartLynxFragment.C1 = (in.swiggy.android.swiggylynx.state.b) w1Var.wa.get();
                cartLynxFragment.T1 = (in.swiggy.android.swiggyats.a) w1Var.R7.get();
                cartLynxFragment.U1 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
                cartLynxFragment.V1 = (IFeatureFlags) w1Var.f40463h.get();
                cartLynxFragment.W1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                cartLynxFragment.X1 = new com.moengage.core.internal.repository.e();
                cartLynxFragment.Y1 = (in.swiggy.android.feature.ozone.a) w1Var.X.get();
                cartLynxFragment.Z1 = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
                cartLynxFragment.a2 = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                cartLynxFragment.b2 = (ICartServiceProvider) l6Var.N.get();
                cartLynxFragment.c2 = (ICartOperationsService) w1Var.A0.get();
                cartLynxFragment.d2 = (IFoodCartMetadataService) w1Var.a2.get();
                cartLynxFragment.e2 = new in.swiggy.android.customisationsheets.cart.b();
                cartLynxFragment.f2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
                cartLynxFragment.g2 = w1Var.e0();
                cartLynxFragment.h2 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                cartLynxFragment.i2 = (in.swiggy.android.utils.s) w1Var.d9.get();
                cartLynxFragment.j2 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                cartLynxFragment.k2 = (in.swiggy.android.commons.remoteConfig.a) w1Var.f40464i.get();
                cartLynxFragment.l2 = dagger.internal.b.a(w1Var.ya);
                cartLynxFragment.m2 = l6Var.a();
                cartLynxFragment.n2 = (in.swiggy.android.repositories.address.a) w1Var.n.get();
                cartLynxFragment.o2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                cartLynxFragment.p2 = dagger.internal.b.a(w1Var.e9);
                cartLynxFragment.q2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
                cartLynxFragment.r2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
                cartLynxFragment.s2 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
                cartLynxFragment.t2 = dagger.internal.b.a(w1Var.ca);
                cartLynxFragment.u2 = dagger.internal.b.a(w1Var.fa);
                cartLynxFragment.v2 = dagger.internal.b.a(w1Var.Z9);
                cartLynxFragment.w2 = dagger.internal.b.a(w1Var.Y9);
                in.swiggy.android.navigation.a aVar4 = (in.swiggy.android.navigation.a) l6Var.o.get();
                w1 w1Var3 = l6Var.b;
                cartLynxFragment.x2 = new in.swiggy.android.accounts.fragmentservices.impl.e(aVar4, (SharedPreferences) w1Var3.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var3.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var3.x1.get());
                cartLynxFragment.y2 = (in.swiggy.android.commonapp.providers.a) l6Var.T.get();
                cartLynxFragment.z2 = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
                cartLynxFragment.A2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
                cartLynxFragment.B2 = w1Var.u0();
                cartLynxFragment.C2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                break;
            case 23:
                CartLynxFragment cartLynxFragment2 = (CartLynxFragment) obj;
                g1 g1Var2 = (g1) obj2;
                cartLynxFragment2.N = (dagger.android.c) g1Var2.K.get();
                cartLynxFragment2.P = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                cartLynxFragment2.Q = (in.swiggy.android.apputils.e) w1Var.F3.get();
                cartLynxFragment2.R = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                cartLynxFragment2.S = (SharedPreferences) w1Var.f40459d.get();
                cartLynxFragment2.T = (in.swiggy.android.payment.utility.inappupi.a) w1Var.a9.get();
                w1Var.z0();
                cartLynxFragment2.U = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                cartLynxFragment2.V = (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get();
                cartLynxFragment2.W = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                cartLynxFragment2.X = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                cartLynxFragment2.Y = (in.swiggy.android.swiggylynx.headers.b) w1Var.c0.get();
                cartLynxFragment2.Z = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                cartLynxFragment2.c0 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                cartLynxFragment2.p0 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                cartLynxFragment2.A0 = w1Var.K0();
                cartLynxFragment2.C0 = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var.S.get();
                cartLynxFragment2.c1 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                cartLynxFragment2.e1 = dagger.internal.b.a(w1Var.y2);
                cartLynxFragment2.g1 = (io.reactivex.processors.a) w1Var.Y8.get();
                cartLynxFragment2.p1 = (in.swiggy.android.utils.w) w1Var.Y1.get();
                cartLynxFragment2.x1 = w1Var.k();
                cartLynxFragment2.y1 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                cartLynxFragment2.A1 = (OkHttpClient) w1Var.Q8.get();
                cartLynxFragment2.C1 = (in.swiggy.android.swiggylynx.state.b) w1Var.wa.get();
                cartLynxFragment2.T1 = (in.swiggy.android.swiggyats.a) w1Var.R7.get();
                cartLynxFragment2.U1 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
                cartLynxFragment2.V1 = (IFeatureFlags) w1Var.f40463h.get();
                cartLynxFragment2.W1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                cartLynxFragment2.X1 = new com.moengage.core.internal.repository.e();
                cartLynxFragment2.Y1 = (in.swiggy.android.feature.ozone.a) w1Var.X.get();
                cartLynxFragment2.Z1 = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
                cartLynxFragment2.a2 = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                cartLynxFragment2.b2 = (ICartServiceProvider) g1Var2.T.get();
                cartLynxFragment2.c2 = (ICartOperationsService) w1Var.A0.get();
                cartLynxFragment2.d2 = (IFoodCartMetadataService) w1Var.a2.get();
                cartLynxFragment2.e2 = new in.swiggy.android.customisationsheets.cart.b();
                cartLynxFragment2.f2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
                cartLynxFragment2.g2 = w1Var.e0();
                cartLynxFragment2.h2 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                cartLynxFragment2.i2 = (in.swiggy.android.utils.s) w1Var.d9.get();
                cartLynxFragment2.j2 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                cartLynxFragment2.k2 = (in.swiggy.android.commons.remoteConfig.a) w1Var.f40464i.get();
                cartLynxFragment2.l2 = dagger.internal.b.a(w1Var.ya);
                cartLynxFragment2.m2 = new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                cartLynxFragment2.n2 = (in.swiggy.android.repositories.address.a) w1Var.n.get();
                cartLynxFragment2.o2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                cartLynxFragment2.p2 = dagger.internal.b.a(w1Var.e9);
                cartLynxFragment2.q2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
                cartLynxFragment2.r2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
                cartLynxFragment2.s2 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
                cartLynxFragment2.t2 = dagger.internal.b.a(w1Var.ca);
                cartLynxFragment2.u2 = dagger.internal.b.a(w1Var.fa);
                cartLynxFragment2.v2 = dagger.internal.b.a(w1Var.Z9);
                cartLynxFragment2.w2 = dagger.internal.b.a(w1Var.Y9);
                cartLynxFragment2.x2 = g1Var2.b();
                cartLynxFragment2.y2 = (in.swiggy.android.commonapp.providers.a) g1Var2.V.get();
                cartLynxFragment2.z2 = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
                cartLynxFragment2.A2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
                cartLynxFragment2.B2 = w1Var.u0();
                cartLynxFragment2.C2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                break;
            case 24:
                CartLynxFragment cartLynxFragment3 = (CartLynxFragment) obj;
                c6 c6Var = (c6) obj2;
                cartLynxFragment3.N = (dagger.android.c) c6Var.f39424m.get();
                cartLynxFragment3.P = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                cartLynxFragment3.Q = (in.swiggy.android.apputils.e) w1Var.F3.get();
                cartLynxFragment3.R = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                cartLynxFragment3.S = (SharedPreferences) w1Var.f40459d.get();
                cartLynxFragment3.T = (in.swiggy.android.payment.utility.inappupi.a) w1Var.a9.get();
                w1Var.z0();
                cartLynxFragment3.U = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                cartLynxFragment3.V = (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get();
                cartLynxFragment3.W = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                cartLynxFragment3.X = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                cartLynxFragment3.Y = (in.swiggy.android.swiggylynx.headers.b) w1Var.c0.get();
                cartLynxFragment3.Z = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                cartLynxFragment3.c0 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                cartLynxFragment3.p0 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                cartLynxFragment3.A0 = w1Var.K0();
                cartLynxFragment3.C0 = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var.S.get();
                cartLynxFragment3.c1 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                cartLynxFragment3.e1 = dagger.internal.b.a(w1Var.y2);
                cartLynxFragment3.g1 = (io.reactivex.processors.a) w1Var.Y8.get();
                cartLynxFragment3.p1 = (in.swiggy.android.utils.w) w1Var.Y1.get();
                cartLynxFragment3.x1 = w1Var.k();
                cartLynxFragment3.y1 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                cartLynxFragment3.A1 = (OkHttpClient) w1Var.Q8.get();
                cartLynxFragment3.C1 = (in.swiggy.android.swiggylynx.state.b) w1Var.wa.get();
                cartLynxFragment3.T1 = (in.swiggy.android.swiggyats.a) w1Var.R7.get();
                cartLynxFragment3.U1 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
                cartLynxFragment3.V1 = (IFeatureFlags) w1Var.f40463h.get();
                cartLynxFragment3.W1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                cartLynxFragment3.X1 = new com.moengage.core.internal.repository.e();
                cartLynxFragment3.Y1 = (in.swiggy.android.feature.ozone.a) w1Var.X.get();
                cartLynxFragment3.Z1 = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
                cartLynxFragment3.a2 = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                cartLynxFragment3.b2 = (ICartServiceProvider) c6Var.s.get();
                cartLynxFragment3.c2 = (ICartOperationsService) w1Var.A0.get();
                cartLynxFragment3.d2 = (IFoodCartMetadataService) w1Var.a2.get();
                cartLynxFragment3.e2 = new in.swiggy.android.customisationsheets.cart.b();
                cartLynxFragment3.f2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
                cartLynxFragment3.g2 = w1Var.e0();
                cartLynxFragment3.h2 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                cartLynxFragment3.i2 = (in.swiggy.android.utils.s) w1Var.d9.get();
                cartLynxFragment3.j2 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                cartLynxFragment3.k2 = (in.swiggy.android.commons.remoteConfig.a) w1Var.f40464i.get();
                cartLynxFragment3.l2 = dagger.internal.b.a(w1Var.ya);
                cartLynxFragment3.m2 = new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                cartLynxFragment3.n2 = (in.swiggy.android.repositories.address.a) w1Var.n.get();
                cartLynxFragment3.o2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                cartLynxFragment3.p2 = dagger.internal.b.a(w1Var.e9);
                cartLynxFragment3.q2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
                cartLynxFragment3.r2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
                cartLynxFragment3.s2 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
                cartLynxFragment3.t2 = dagger.internal.b.a(w1Var.ca);
                cartLynxFragment3.u2 = dagger.internal.b.a(w1Var.fa);
                cartLynxFragment3.v2 = dagger.internal.b.a(w1Var.Z9);
                cartLynxFragment3.w2 = dagger.internal.b.a(w1Var.Y9);
                in.swiggy.android.navigation.a aVar5 = (in.swiggy.android.navigation.a) c6Var.t.get();
                w1 w1Var4 = c6Var.b;
                cartLynxFragment3.x2 = new in.swiggy.android.accounts.fragmentservices.impl.e(aVar5, (SharedPreferences) w1Var4.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var4.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var4.x1.get());
                cartLynxFragment3.y2 = (in.swiggy.android.commonapp.providers.a) c6Var.u.get();
                cartLynxFragment3.z2 = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
                cartLynxFragment3.A2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
                cartLynxFragment3.B2 = w1Var.u0();
                cartLynxFragment3.C2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                break;
            case 25:
                a(obj);
                break;
            case 26:
                b(obj);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                V2CustomizationHalfFragment v2CustomizationHalfFragment3 = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment3.x1 = (dagger.android.c) ((c6) obj2).f39424m.get();
                v2CustomizationHalfFragment3.A1 = (defpackage.y) eVar;
                v2CustomizationHalfFragment3.e2 = (IFeatureFlags) w1Var.f40463h.get();
                v2CustomizationHalfFragment3.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 28:
                V2CustomizationHalfFragment v2CustomizationHalfFragment4 = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment4.x1 = (dagger.android.c) ((l6) obj2).n.get();
                v2CustomizationHalfFragment4.A1 = (defpackage.y) eVar;
                v2CustomizationHalfFragment4.e2 = (IFeatureFlags) w1Var.f40463h.get();
                v2CustomizationHalfFragment4.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            default:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment3 = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment3.x1 = (dagger.android.c) ((c6) obj2).f39424m.get();
                v2ProgressiveCustomizationFragment3.A1 = (defpackage.y) eVar;
                v2ProgressiveCustomizationFragment3.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
        }
    }

    public r(w1 w1Var, j1 j1Var, int i2) {
        this.f40208a = i2;
        this.b = w1Var;
        this.f40209c = j1Var;
        switch (i2) {
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                this.f40210d = new defpackage.y(this, 15);
                break;
            case 20:
                this.f40210d = new defpackage.y(this, 16);
                break;
            case 21:
                this.f40210d = new u(w1Var, 7);
                break;
            default:
                this.f40210d = new defpackage.y(this, 14);
                break;
        }
    }

    public r(w1 w1Var, u2 u2Var) {
        this.f40208a = 25;
        this.b = w1Var;
        this.f40209c = u2Var;
        this.f40210d = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.N, w1Var.f40459d, u2Var.f40374m, w1Var.a2, w1Var.f40458c, w1Var.xa, w1Var.W8, w1Var.X8, w1Var.U1, w1Var.wa, w1Var.m3, w1Var.v, w1Var.y1, w1Var.f40465j, w1Var.t, w1Var.f40467l, w1Var.f40464i, w1Var.n, w1Var.Y, w1Var.W1, 1));
    }

    public r(w1 w1Var, y3 y3Var, int i2) {
        this.f40208a = i2;
        this.b = w1Var;
        this.f40209c = y3Var;
        switch (i2) {
            case 12:
                this.f40210d = new defpackage.y(this, 9);
                break;
            default:
                this.f40210d = new u(w1Var, 1);
                break;
        }
    }

    public r(w1 w1Var, y3 y3Var, int i2, boolean z) {
        this.f40208a = i2;
        this.b = w1Var;
        this.f40209c = y3Var;
        switch (i2) {
            case 13:
                this.f40210d = new defpackage.y(this, 10);
                break;
            default:
                this.f40210d = new u(w1Var, 2);
                break;
        }
    }

    public r(w1 w1Var, c6 c6Var, int i2) {
        this.f40208a = i2;
        this.b = w1Var;
        this.f40209c = c6Var;
        switch (i2) {
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                this.f40210d = new defpackage.y(this, 19);
                break;
            case 28:
            default:
                this.f40210d = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.N, w1Var.f40459d, c6Var.s, w1Var.a2, w1Var.f40458c, w1Var.xa, w1Var.W8, w1Var.X8, w1Var.U1, w1Var.wa, w1Var.m3, w1Var.v, w1Var.y1, w1Var.f40465j, w1Var.t, w1Var.f40467l, w1Var.f40464i, w1Var.n, w1Var.Y, w1Var.W1, 1));
                break;
            case 29:
                this.f40210d = new defpackage.y(this, 21);
                break;
        }
    }

    public r(w1 w1Var, int i2) {
        this.f40208a = i2;
        switch (i2) {
            case 2:
                this.b = w1Var;
                int i3 = 5;
                this.f40209c = new k(w1Var, this, 1, i3);
                this.f40210d = new k(w1Var, this, 0, i3);
                break;
            default:
                this.b = w1Var;
                int i4 = 2;
                this.f40209c = new k(w1Var, this, 1, i4);
                this.f40210d = new k(w1Var, this, 0, i4);
                break;
        }
    }

    public r(w1 w1Var, m3 m3Var) {
        this.f40208a = 26;
        this.b = w1Var;
        this.f40209c = m3Var;
        this.f40210d = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.N, w1Var.f40459d, m3Var.w2, w1Var.a2, w1Var.f40458c, w1Var.xa, w1Var.W8, w1Var.X8, w1Var.U1, w1Var.wa, w1Var.m3, w1Var.v, w1Var.y1, w1Var.f40465j, w1Var.t, w1Var.f40467l, w1Var.f40464i, w1Var.n, w1Var.Y, w1Var.W1, 1));
    }

    public r(w1 w1Var, l6 l6Var, int i2) {
        this.f40208a = i2;
        switch (i2) {
            case 28:
                this.b = w1Var;
                this.f40209c = l6Var;
                this.f40210d = new defpackage.y(this, 20);
                break;
            default:
                this.b = w1Var;
                this.f40209c = l6Var;
                this.f40210d = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.N, w1Var.f40459d, l6Var.N, w1Var.a2, w1Var.f40458c, w1Var.xa, w1Var.W8, w1Var.X8, w1Var.U1, w1Var.wa, w1Var.m3, w1Var.v, w1Var.y1, w1Var.f40465j, w1Var.t, w1Var.f40467l, w1Var.f40464i, w1Var.n, w1Var.Y, w1Var.W1, 1));
                break;
        }
    }

    public r(w1 w1Var, g6 g6Var) {
        this.f40208a = 1;
        this.b = w1Var;
        this.f40209c = g6Var;
        this.f40210d = new u(w1Var, 0);
    }
}
