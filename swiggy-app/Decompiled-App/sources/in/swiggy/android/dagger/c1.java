package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dogallery.ui.gallery.tab.DineoutGalleryTabFragment;
import in.swiggy.android.feature.address.dormantNudges.DormantAddressNudgeFragment;
import in.swiggy.android.feature.appUpdate.AppUpdateFragment;
import in.swiggy.android.feature.calendar.CalendarBottomSheetFragment;
import in.swiggy.android.feature.fraudDetection.ClonedAppDetectFragment;
import in.swiggy.android.feature.fullscreenvideo.FullScreenPortraitVideoActivity;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoActivity;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet;
import in.swiggy.android.fragments.outletTiming.OutletTimingDialogFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.menupage.subpages.egrigiouscart.EgregiousCartHalfCardFragment;
import in.swiggy.android.referral.faq.FaqBottomSheetFragment;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;
import in.swiggy.android.track.deliveryInstructions.DeliveryInstructionsFragment;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class c1 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39379a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39381d;

    public c1(w1 w1Var, m3 m3Var, int i2) {
        this.f39379a = i2;
        switch (i2) {
            case 10:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new u(w1Var, 9);
                break;
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            default:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new com.bureau.backendconfig.di.c(5, w1Var, this);
                break;
            case 18:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new u(w1Var, 11);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new k2(this, 2);
                break;
            case 20:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new k2(this, 4);
                break;
            case 21:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new k2(this, 5);
                break;
            case 22:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new e0(2, this, w1Var, m3Var);
                break;
            case 23:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new u(w1Var, 12);
                break;
            case 24:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new k2(this, 7);
                break;
            case 25:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new k2(this, 8);
                break;
            case 26:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new u(w1Var, 14);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                this.b = w1Var;
                this.f39380c = m3Var;
                this.f39381d = new k2(this, 9);
                break;
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39379a;
        w1 w1Var = this.b;
        Object obj2 = this.f39380c;
        dagger.internal.e eVar = this.f39381d;
        switch (i2) {
            case 0:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment.x1 = (dagger.android.c) ((l6) obj2).n.get();
                v2ProgressiveCustomizationFragment.A1 = (defpackage.y) eVar;
                v2ProgressiveCustomizationFragment.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 1:
                SingleStepCustomizationFragment singleStepCustomizationFragment = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment.x1 = (dagger.android.c) ((c6) obj2).f39424m.get();
                singleStepCustomizationFragment.A1 = (defpackage.y) eVar;
                singleStepCustomizationFragment.e2 = (IFeatureFlags) w1Var.f40463h.get();
                singleStepCustomizationFragment.h2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 2:
                SingleStepCustomizationFragment singleStepCustomizationFragment2 = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment2.x1 = (dagger.android.c) ((l6) obj2).n.get();
                singleStepCustomizationFragment2.A1 = (defpackage.y) eVar;
                singleStepCustomizationFragment2.e2 = (IFeatureFlags) w1Var.f40463h.get();
                singleStepCustomizationFragment2.h2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 3:
                ClonedAppDetectFragment clonedAppDetectFragment = (ClonedAppDetectFragment) obj;
                clonedAppDetectFragment.N = (dagger.android.c) ((m3) obj2).C0.get();
                clonedAppDetectFragment.O = (com.bureau.backendconfig.di.c) eVar;
                clonedAppDetectFragment.P = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                clonedAppDetectFragment.Q = dagger.internal.b.a(w1Var.f40465j);
                clonedAppDetectFragment.R = (IFeatureFlags) w1Var.f40463h.get();
                break;
            case 4:
                V2CustomizationHalfFragment v2CustomizationHalfFragment = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment.x1 = (dagger.android.c) ((e2) obj2).f39522k.get();
                v2CustomizationHalfFragment.A1 = (defpackage.y) eVar;
                v2CustomizationHalfFragment.e2 = (IFeatureFlags) w1Var.f40463h.get();
                v2CustomizationHalfFragment.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 5:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment2 = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment2.x1 = (dagger.android.c) ((e2) obj2).f39522k.get();
                v2ProgressiveCustomizationFragment2.A1 = (defpackage.y) eVar;
                v2ProgressiveCustomizationFragment2.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 6:
                SingleStepCustomizationFragment singleStepCustomizationFragment3 = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment3.x1 = (dagger.android.c) ((e2) obj2).f39522k.get();
                singleStepCustomizationFragment3.A1 = (defpackage.y) eVar;
                singleStepCustomizationFragment3.e2 = (IFeatureFlags) w1Var.f40463h.get();
                singleStepCustomizationFragment3.h2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 7:
                OutletTimingDialogFragment outletTimingDialogFragment = (OutletTimingDialogFragment) obj;
                outletTimingDialogFragment.x1 = (dagger.android.c) ((a2) ((n) obj2).p).get();
                outletTimingDialogFragment.A1 = (defpackage.a) eVar;
                break;
            case 8:
                DeliveryInstructionsFragment deliveryInstructionsFragment = (DeliveryInstructionsFragment) obj;
                g6 g6Var = (g6) obj2;
                deliveryInstructionsFragment.N = (dagger.android.c) g6Var.r.get();
                deliveryInstructionsFragment.O = g6Var.y;
                deliveryInstructionsFragment.Q = (com.bureau.backendconfig.di.c) eVar;
                deliveryInstructionsFragment.S = (in.swiggy.android.navigation.a) g6Var.A.get();
                deliveryInstructionsFragment.T = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                deliveryInstructionsFragment.U = (in.swiggy.android.track.v4.repository.e) g6Var.B.get();
                break;
            case 9:
                DineoutGalleryTabFragment dineoutGalleryTabFragment = (DineoutGalleryTabFragment) obj;
                dineoutGalleryTabFragment.O = (dagger.android.c) ((k) ((f0) obj2).f39574e).get();
                dineoutGalleryTabFragment.Q = (defpackage.y) eVar;
                dineoutGalleryTabFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                dineoutGalleryTabFragment.Y = dagger.internal.b.a(w1Var.E2);
                break;
            case 10:
                DormantAddressNudgeFragment dormantAddressNudgeFragment = (DormantAddressNudgeFragment) obj;
                dormantAddressNudgeFragment.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                dormantAddressNudgeFragment.A1 = (u) eVar;
                dormantAddressNudgeFragment.Z1 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                dormantAddressNudgeFragment.a2 = (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get();
                dagger.internal.b.a(w1Var.f40463h);
                break;
            case 11:
                OutletTimingDialogFragment outletTimingDialogFragment2 = (OutletTimingDialogFragment) obj;
                outletTimingDialogFragment2.x1 = (dagger.android.c) ((a2) ((l2) obj2).f39879m).get();
                outletTimingDialogFragment2.A1 = (defpackage.a) eVar;
                break;
            case 12:
                EgregiousCartHalfCardFragment egregiousCartHalfCardFragment = (EgregiousCartHalfCardFragment) obj;
                egregiousCartHalfCardFragment.N = (dagger.android.c) ((n4) obj2).o.get();
                egregiousCartHalfCardFragment.O = (k2) eVar;
                break;
            case 13:
                FaqBottomSheetFragment faqBottomSheetFragment = (FaqBottomSheetFragment) obj;
                faqBottomSheetFragment.x1 = (dagger.android.c) ((q4) ((c5) obj2).f39411e).get();
                faqBottomSheetFragment.A1 = (defpackage.a) eVar;
                faqBottomSheetFragment.Z1 = new in.swiggy.android.referral.faq.a();
                faqBottomSheetFragment.a2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                break;
            case 14:
                FaqBottomSheetFragment faqBottomSheetFragment2 = (FaqBottomSheetFragment) obj;
                faqBottomSheetFragment2.x1 = (dagger.android.c) ((q4) ((q) obj2).f40163f).get();
                faqBottomSheetFragment2.A1 = (defpackage.a) eVar;
                faqBottomSheetFragment2.Z1 = new in.swiggy.android.referral.faq.a();
                faqBottomSheetFragment2.a2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                break;
            case 15:
                AppUpdateFragment appUpdateFragment = (AppUpdateFragment) obj;
                appUpdateFragment.N = (dagger.android.c) ((a2) ((a0) obj2).f39300d).get();
                appUpdateFragment.O = (u) eVar;
                appUpdateFragment.Q = dagger.internal.b.a(w1Var.K5);
                appUpdateFragment.R = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                appUpdateFragment.S = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 16:
                FullScreenPortraitVideoActivity fullScreenPortraitVideoActivity = (FullScreenPortraitVideoActivity) obj;
                fullScreenPortraitVideoActivity.f27359i = (dagger.android.c) ((a2) eVar).get();
                fullScreenPortraitVideoActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                fullScreenPortraitVideoActivity.n = dagger.internal.b.a(w1Var.N);
                fullScreenPortraitVideoActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                fullScreenPortraitVideoActivity.p = (SharedPreferences) w1Var.f40459d.get();
                fullScreenPortraitVideoActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                fullScreenPortraitVideoActivity.r = w1Var.M0();
                fullScreenPortraitVideoActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                fullScreenPortraitVideoActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                fullScreenPortraitVideoActivity.u = dagger.internal.b.a(w1Var.t);
                fullScreenPortraitVideoActivity.v = (dagger.b) w1Var.x7.f27364a;
                break;
            case 17:
                FullScreenVideoActivity fullScreenVideoActivity = (FullScreenVideoActivity) obj;
                fullScreenVideoActivity.f27359i = (dagger.android.c) ((a2) eVar).get();
                fullScreenVideoActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                fullScreenVideoActivity.n = dagger.internal.b.a(w1Var.N);
                fullScreenVideoActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                fullScreenVideoActivity.p = (SharedPreferences) w1Var.f40459d.get();
                fullScreenVideoActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                fullScreenVideoActivity.r = w1Var.M0();
                fullScreenVideoActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                fullScreenVideoActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                fullScreenVideoActivity.u = dagger.internal.b.a(w1Var.t);
                fullScreenVideoActivity.v = (dagger.b) w1Var.x7.f27364a;
                break;
            case 18:
                AppUpdateFragment appUpdateFragment2 = (AppUpdateFragment) obj;
                appUpdateFragment2.N = (dagger.android.c) ((m3) obj2).C0.get();
                appUpdateFragment2.O = (u) eVar;
                appUpdateFragment2.Q = dagger.internal.b.a(w1Var.K5);
                appUpdateFragment2.R = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                appUpdateFragment2.S = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                MenuV4CouponCardBottomSheetFragment menuV4CouponCardBottomSheetFragment = (MenuV4CouponCardBottomSheetFragment) obj;
                menuV4CouponCardBottomSheetFragment.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                menuV4CouponCardBottomSheetFragment.A1 = (k2) eVar;
                break;
            case 20:
                V2CustomizationHalfFragment v2CustomizationHalfFragment2 = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment2.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                v2CustomizationHalfFragment2.A1 = (k2) eVar;
                v2CustomizationHalfFragment2.e2 = (IFeatureFlags) w1Var.f40463h.get();
                v2CustomizationHalfFragment2.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 21:
                IMFeedbackFragment iMFeedbackFragment = (IMFeedbackFragment) obj;
                iMFeedbackFragment.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                iMFeedbackFragment.A1 = (k2) eVar;
                break;
            case 22:
                InstamartVariantSelectionFragment instamartVariantSelectionFragment = (InstamartVariantSelectionFragment) obj;
                instamartVariantSelectionFragment.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                instamartVariantSelectionFragment.A1 = (e0) eVar;
                break;
            case 23:
                PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet = (PCFilterSeeAllBottomSheet) obj;
                pCFilterSeeAllBottomSheet.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                pCFilterSeeAllBottomSheet.A1 = (u) eVar;
                pCFilterSeeAllBottomSheet.b2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                pCFilterSeeAllBottomSheet.c2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 24:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment3 = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment3.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                v2ProgressiveCustomizationFragment3.A1 = (k2) eVar;
                v2ProgressiveCustomizationFragment3.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 25:
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet = (ItemQuantityHalfCardBottomSheet) obj;
                itemQuantityHalfCardBottomSheet.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                itemQuantityHalfCardBottomSheet.A1 = (k2) eVar;
                break;
            case 26:
                VegPopupSelectionFragment vegPopupSelectionFragment = (VegPopupSelectionFragment) obj;
                vegPopupSelectionFragment.N = (dagger.android.c) ((m3) obj2).C0.get();
                vegPopupSelectionFragment.P = (u) eVar;
                vegPopupSelectionFragment.R = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                SingleStepCustomizationFragment singleStepCustomizationFragment4 = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment4.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                singleStepCustomizationFragment4.A1 = (k2) eVar;
                singleStepCustomizationFragment4.e2 = (IFeatureFlags) w1Var.f40463h.get();
                singleStepCustomizationFragment4.h2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 28:
                ((CalendarBottomSheetFragment) obj).W = (k2) eVar;
                break;
            default:
                V2CustomizationHalfFragment v2CustomizationHalfFragment3 = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment3.x1 = (dagger.android.c) ((v3) ((z3) obj2).K).get();
                v2CustomizationHalfFragment3.A1 = (k2) eVar;
                v2CustomizationHalfFragment3.e2 = (IFeatureFlags) w1Var.f40463h.get();
                v2CustomizationHalfFragment3.f2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
        }
    }

    public c1(w1 w1Var, q qVar) {
        this.f39379a = 14;
        this.b = w1Var;
        this.f39380c = qVar;
        this.f39381d = new defpackage.a(11);
    }

    public c1(w1 w1Var, f0 f0Var) {
        this.f39379a = 9;
        this.b = w1Var;
        this.f39380c = f0Var;
        this.f39381d = new defpackage.y(this, 29);
    }

    public c1(w1 w1Var, e2 e2Var, int i2) {
        this.f39379a = i2;
        this.b = w1Var;
        this.f39380c = e2Var;
        switch (i2) {
            case 5:
                this.f39381d = new defpackage.y(this, 27);
                break;
            case 6:
                this.f39381d = new defpackage.y(this, 28);
                break;
            default:
                this.f39381d = new defpackage.y(this, 26);
                break;
        }
    }

    public c1(w1 w1Var, l2 l2Var) {
        this.f39379a = 11;
        this.b = w1Var;
        this.f39380c = l2Var;
        this.f39381d = new defpackage.a(9);
    }

    public c1(w1 w1Var, z3 z3Var, int i2) {
        this.f39379a = i2;
        this.b = w1Var;
        this.f39380c = z3Var;
        switch (i2) {
            case 29:
                this.f39381d = new k2(this, 12);
                break;
            default:
                this.f39381d = new k2(this, 10);
                break;
        }
    }

    public c1(w1 w1Var, n4 n4Var) {
        this.f39379a = 12;
        this.b = w1Var;
        this.f39380c = n4Var;
        this.f39381d = new k2(this, 0);
    }

    public c1(w1 w1Var, c5 c5Var) {
        this.f39379a = 13;
        this.b = w1Var;
        this.f39380c = c5Var;
        this.f39381d = new defpackage.a(10);
    }

    public c1(w1 w1Var, c6 c6Var) {
        this.f39379a = 1;
        this.b = w1Var;
        this.f39380c = c6Var;
        this.f39381d = new defpackage.y(this, 23);
    }

    public c1(w1 w1Var, a0 a0Var) {
        this.f39379a = 15;
        this.b = w1Var;
        this.f39380c = a0Var;
        this.f39381d = new u(w1Var, 10);
    }

    public c1(w1 w1Var, n nVar) {
        this.f39379a = 7;
        this.b = w1Var;
        this.f39380c = nVar;
        this.f39381d = new defpackage.a(8);
    }

    public c1(w1 w1Var, l6 l6Var, int i2) {
        this.f39379a = i2;
        switch (i2) {
            case 2:
                this.b = w1Var;
                this.f39380c = l6Var;
                this.f39381d = new defpackage.y(this, 24);
                break;
            default:
                this.b = w1Var;
                this.f39380c = l6Var;
                this.f39381d = new defpackage.y(this, 22);
                break;
        }
    }

    public c1(w1 w1Var, g6 g6Var) {
        this.f39379a = 8;
        this.b = w1Var;
        this.f39380c = g6Var;
        this.f39381d = new com.bureau.backendconfig.di.c(6, w1Var, this);
    }

    public c1(w1 w1Var, int i2) {
        this.f39379a = i2;
        switch (i2) {
            case 17:
                this.b = w1Var;
                this.f39380c = new a2(w1Var, this, 1, 14);
                this.f39381d = new a2(w1Var, this, 0, 14);
                break;
            default:
                this.b = w1Var;
                this.f39380c = new a2(w1Var, this, 1, 13);
                this.f39381d = new a2(w1Var, this, 0, 13);
                break;
        }
    }
}
