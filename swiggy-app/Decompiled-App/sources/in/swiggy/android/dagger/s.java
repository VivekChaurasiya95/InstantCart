package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.activities.AddressActivityV5;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dosplitbill.ui.ContactPickerActivity;
import in.swiggy.android.feature.chatbubble.v2.ui.MultiChatV2BottomSheetFragment;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.fragments.locationgps.LocationGPSHalfcardFragment;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.menupage.subpages.badgeinfo.fragment.MenuBadgeInfoBottomSheetFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.android.track.remindNudge.RemindNudgeBottomSheetFragment;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40247a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f40248c;

    public s(w1 w1Var, int i2) {
        this.f40247a = i2;
        switch (i2) {
            case 4:
                this.b = w1Var;
                this.f40248c = dagger.internal.b.b(new u(w1Var, 8));
                break;
            case 5:
                this.b = w1Var;
                this.f40248c = new com.bureau.backendconfig.di.c(7, w1Var, this);
                break;
            case 12:
                this.b = w1Var;
                this.f40248c = new com.bureau.backendconfig.di.c(12, w1Var, this);
                break;
            case 22:
                this.b = w1Var;
                this.f40248c = new u(w1Var, 22);
                break;
            default:
                this.b = w1Var;
                this.f40248c = new com.bureau.backendconfig.di.c(1, w1Var, this);
                break;
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40247a;
        Object obj2 = this.b;
        Object obj3 = this.f40248c;
        switch (i2) {
            case 0:
                AddressActivityV5 addressActivityV5 = (AddressActivityV5) obj;
                w1 w1Var = (w1) obj2;
                addressActivityV5.f27359i = (dagger.android.c) w1Var.o5.get();
                addressActivityV5.f29747k = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                addressActivityV5.f29748l = (com.bureau.backendconfig.di.c) obj3;
                addressActivityV5.f29749m = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                dagger.internal.b.a(w1Var.f40463h);
                addressActivityV5.n = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                addressActivityV5.o = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 1:
                GiftingIMVariantSelectionFragment giftingIMVariantSelectionFragment = (GiftingIMVariantSelectionFragment) obj;
                giftingIMVariantSelectionFragment.x1 = (dagger.android.c) ((g1) obj2).K.get();
                giftingIMVariantSelectionFragment.A1 = (com.bureau.backendconfig.di.c) obj3;
                break;
            case 2:
                ((CouponLessOfferSuccessFragment) obj).O = (com.bureau.backendconfig.di.c) obj3;
                break;
            case 3:
                TooltipHighlightFragment tooltipHighlightFragment = (TooltipHighlightFragment) obj;
                tooltipHighlightFragment.N = (in.swiggy.android.mvvm.services.k) ((w1) obj2).r.get();
                tooltipHighlightFragment.O = (e0) obj3;
                break;
            case 4:
                ContactPickerActivity contactPickerActivity = (ContactPickerActivity) obj;
                w1 w1Var2 = (w1) obj2;
                contactPickerActivity.f27359i = (dagger.android.c) w1Var2.o5.get();
                contactPickerActivity.f47343k = new in.swiggy.android.dosplitbill.presentation.viewmodel.a(new in.swiggy.android.commonapp.navigator.a(11), (in.swiggy.android.dosplitbill.data.repository.a) ((dagger.internal.e) obj3).get());
                contactPickerActivity.f47344l = (in.swiggy.android.apputils.d0) w1Var2.l3.get();
                break;
            case 5:
                EditReceiverDetailsFragment editReceiverDetailsFragment = (EditReceiverDetailsFragment) obj;
                w1 w1Var3 = (w1) obj2;
                editReceiverDetailsFragment.N = (dagger.android.c) w1Var3.o5.get();
                editReceiverDetailsFragment.P = (com.bureau.backendconfig.di.c) obj3;
                editReceiverDetailsFragment.p0 = (in.swiggy.android.commoninterfaces.l) w1Var3.e1.get();
                editReceiverDetailsFragment.A0 = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                break;
            case 6:
                GiftingIMVariantSelectionFragment giftingIMVariantSelectionFragment2 = (GiftingIMVariantSelectionFragment) obj;
                giftingIMVariantSelectionFragment2.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                giftingIMVariantSelectionFragment2.A1 = (com.bureau.backendconfig.di.c) obj3;
                break;
            case 7:
                ((CouponLessOfferSuccessFragment) obj).O = (com.bureau.backendconfig.di.c) obj3;
                break;
            case 8:
                TooltipHighlightFragment tooltipHighlightFragment2 = (TooltipHighlightFragment) obj;
                tooltipHighlightFragment2.N = (in.swiggy.android.mvvm.services.k) ((w1) obj2).r.get();
                tooltipHighlightFragment2.O = (e0) obj3;
                break;
            case 9:
                MenuItemDetailsBottomSheetFragmentV2 menuItemDetailsBottomSheetFragmentV2 = (MenuItemDetailsBottomSheetFragmentV2) obj;
                w1 w1Var4 = (w1) obj2;
                menuItemDetailsBottomSheetFragmentV2.getClass();
                menuItemDetailsBottomSheetFragmentV2.c1 = (in.swiggy.android.feature.web.a) w1Var4.e1.get();
                menuItemDetailsBottomSheetFragmentV2.e1 = (in.swiggy.android.deeplink.c) w1Var4.j3.get();
                menuItemDetailsBottomSheetFragmentV2.g1 = (SharedPreferences) w1Var4.f40459d.get();
                menuItemDetailsBottomSheetFragmentV2.p1 = (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get();
                menuItemDetailsBottomSheetFragmentV2.x1 = (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get();
                menuItemDetailsBottomSheetFragmentV2.y1 = (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get();
                menuItemDetailsBottomSheetFragmentV2.A1 = (in.swiggy.android.mvvm.e) w1Var4.G5.get();
                menuItemDetailsBottomSheetFragmentV2.C1 = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var4.f40463h.get());
                menuItemDetailsBottomSheetFragmentV2.T1 = (ICartServiceProvider) ((z3) obj3).f40695k.get();
                menuItemDetailsBottomSheetFragmentV2.U1 = new in.swiggy.android.customisationsheets.cart.b();
                menuItemDetailsBottomSheetFragmentV2.V1 = (IFeatureFlags) w1Var4.f40463h.get();
                break;
            case 10:
                ((CouponLessOfferSuccessFragment) obj).O = (com.bureau.backendconfig.di.c) obj3;
                break;
            case 11:
                ((CouponLessOfferSuccessFragment) obj).O = (com.bureau.backendconfig.di.c) obj3;
                break;
            case 12:
                IndividualItemsBottomSheet individualItemsBottomSheet = (IndividualItemsBottomSheet) obj;
                individualItemsBottomSheet.X1 = (com.bureau.backendconfig.di.c) obj3;
                w1 w1Var5 = (w1) obj2;
                individualItemsBottomSheet.Y1 = (in.swiggy.android.differentialapps.b) w1Var5.s.get();
                break;
            case 13:
                TooltipHighlightFragment tooltipHighlightFragment3 = (TooltipHighlightFragment) obj;
                tooltipHighlightFragment3.N = (in.swiggy.android.mvvm.services.k) ((w1) obj2).r.get();
                tooltipHighlightFragment3.O = (e0) obj3;
                break;
            case 14:
                LocationGPSHalfcardFragment locationGPSHalfcardFragment = (LocationGPSHalfcardFragment) obj;
                locationGPSHalfcardFragment.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                locationGPSHalfcardFragment.A1 = (u) obj3;
                break;
            case 15:
                ((GroupOrderInteractionFragment) obj).V = (e0) obj3;
                break;
            case 16:
                MenuBadgeInfoBottomSheetFragment menuBadgeInfoBottomSheetFragment = (MenuBadgeInfoBottomSheetFragment) obj;
                menuBadgeInfoBottomSheetFragment.x1 = (dagger.android.c) ((v2) obj2).R.get();
                menuBadgeInfoBottomSheetFragment.A1 = (u) obj3;
                break;
            case 17:
                TooltipHighlightFragment tooltipHighlightFragment4 = (TooltipHighlightFragment) obj;
                tooltipHighlightFragment4.N = (in.swiggy.android.mvvm.services.k) ((w1) obj2).r.get();
                tooltipHighlightFragment4.O = (e0) obj3;
                break;
            case 18:
                MenuItemDetailsBottomSheetFragmentV2 menuItemDetailsBottomSheetFragmentV3 = (MenuItemDetailsBottomSheetFragmentV2) obj;
                w1 w1Var6 = (w1) obj2;
                menuItemDetailsBottomSheetFragmentV3.getClass();
                menuItemDetailsBottomSheetFragmentV3.c1 = (in.swiggy.android.feature.web.a) w1Var6.e1.get();
                menuItemDetailsBottomSheetFragmentV3.e1 = (in.swiggy.android.deeplink.c) w1Var6.j3.get();
                menuItemDetailsBottomSheetFragmentV3.g1 = (SharedPreferences) w1Var6.f40459d.get();
                menuItemDetailsBottomSheetFragmentV3.p1 = (in.swiggy.android.commonsui.utils.dls.i) w1Var6.L7.get();
                menuItemDetailsBottomSheetFragmentV3.x1 = (in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get();
                menuItemDetailsBottomSheetFragmentV3.y1 = (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get();
                menuItemDetailsBottomSheetFragmentV3.A1 = (in.swiggy.android.mvvm.e) w1Var6.G5.get();
                menuItemDetailsBottomSheetFragmentV3.C1 = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var6.f40463h.get());
                menuItemDetailsBottomSheetFragmentV3.T1 = (ICartServiceProvider) ((n4) obj3).z.get();
                menuItemDetailsBottomSheetFragmentV3.U1 = new in.swiggy.android.customisationsheets.cart.b();
                menuItemDetailsBottomSheetFragmentV3.V1 = (IFeatureFlags) w1Var6.f40463h.get();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                MenuBadgeInfoBottomSheetFragment menuBadgeInfoBottomSheetFragment2 = (MenuBadgeInfoBottomSheetFragment) obj;
                menuBadgeInfoBottomSheetFragment2.x1 = (dagger.android.c) ((n4) obj2).o.get();
                menuBadgeInfoBottomSheetFragment2.A1 = (u) obj3;
                break;
            case 20:
                TooltipHighlightFragment tooltipHighlightFragment5 = (TooltipHighlightFragment) obj;
                tooltipHighlightFragment5.N = (in.swiggy.android.mvvm.services.k) ((w1) obj2).r.get();
                tooltipHighlightFragment5.O = (e0) obj3;
                break;
            case 21:
                MultiChatV2BottomSheetFragment multiChatV2BottomSheetFragment = (MultiChatV2BottomSheetFragment) obj;
                multiChatV2BottomSheetFragment.x1 = (dagger.android.c) ((v3) ((k4) obj3).f39836d).get();
                w1 w1Var7 = (w1) obj2;
                multiChatV2BottomSheetFragment.A1 = w1Var7.i8;
                multiChatV2BottomSheetFragment.Z1 = (in.swiggy.android.deeplink.c) w1Var7.j3.get();
                break;
            case 22:
                MultiVariantItemImageHalfCard multiVariantItemImageHalfCard = (MultiVariantItemImageHalfCard) obj;
                w1 w1Var8 = (w1) obj2;
                multiVariantItemImageHalfCard.x1 = (dagger.android.c) w1Var8.o5.get();
                multiVariantItemImageHalfCard.A1 = (u) obj3;
                break;
            case 23:
                GiftingIMVariantSelectionFragment giftingIMVariantSelectionFragment3 = (GiftingIMVariantSelectionFragment) obj;
                giftingIMVariantSelectionFragment3.x1 = (dagger.android.c) ((y4) obj2).f40636m.get();
                giftingIMVariantSelectionFragment3.A1 = (com.bureau.backendconfig.di.c) obj3;
                break;
            case 24:
                ((CouponLessOfferSuccessFragment) obj).O = (com.bureau.backendconfig.di.c) obj3;
                break;
            case 25:
                RemindNudgeBottomSheetFragment remindNudgeBottomSheetFragment = (RemindNudgeBottomSheetFragment) obj;
                g6 g6Var = (g6) obj2;
                remindNudgeBottomSheetFragment.N = (dagger.android.c) g6Var.r.get();
                remindNudgeBottomSheetFragment.P = (u) obj3;
                remindNudgeBottomSheetFragment.R = (in.swiggy.android.track.v4.repository.e) g6Var.B.get();
                break;
            case 26:
                GiftingIMVariantSelectionFragment giftingIMVariantSelectionFragment4 = (GiftingIMVariantSelectionFragment) obj;
                giftingIMVariantSelectionFragment4.x1 = (dagger.android.c) ((q4) ((y0) obj2).Y).get();
                giftingIMVariantSelectionFragment4.A1 = (com.bureau.backendconfig.di.c) obj3;
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                MenuItemDetailsBottomSheetFragmentV2 menuItemDetailsBottomSheetFragmentV4 = (MenuItemDetailsBottomSheetFragmentV2) obj;
                w1 w1Var9 = (w1) obj2;
                menuItemDetailsBottomSheetFragmentV4.getClass();
                menuItemDetailsBottomSheetFragmentV4.c1 = (in.swiggy.android.feature.web.a) w1Var9.e1.get();
                menuItemDetailsBottomSheetFragmentV4.e1 = (in.swiggy.android.deeplink.c) w1Var9.j3.get();
                menuItemDetailsBottomSheetFragmentV4.g1 = (SharedPreferences) w1Var9.f40459d.get();
                menuItemDetailsBottomSheetFragmentV4.p1 = (in.swiggy.android.commonsui.utils.dls.i) w1Var9.L7.get();
                menuItemDetailsBottomSheetFragmentV4.x1 = (in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get();
                menuItemDetailsBottomSheetFragmentV4.y1 = (in.swiggy.android.commons.utils.a) w1Var9.f40467l.get();
                menuItemDetailsBottomSheetFragmentV4.A1 = (in.swiggy.android.mvvm.e) w1Var9.G5.get();
                menuItemDetailsBottomSheetFragmentV4.C1 = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var9.f40463h.get());
                menuItemDetailsBottomSheetFragmentV4.T1 = (ICartServiceProvider) ((y0) obj3).f40593k.get();
                menuItemDetailsBottomSheetFragmentV4.U1 = new in.swiggy.android.customisationsheets.cart.b();
                menuItemDetailsBottomSheetFragmentV4.V1 = (IFeatureFlags) w1Var9.f40463h.get();
                break;
            case 28:
                ((CouponLessOfferSuccessFragment) obj).O = (com.bureau.backendconfig.di.c) obj3;
                break;
            default:
                TooltipHighlightFragment tooltipHighlightFragment6 = (TooltipHighlightFragment) obj;
                tooltipHighlightFragment6.N = (in.swiggy.android.mvvm.services.k) ((w1) obj2).r.get();
                tooltipHighlightFragment6.O = (e0) obj3;
                break;
        }
    }

    public s(w1 w1Var, y0 y0Var, int i2) {
        this.f40247a = i2;
        switch (i2) {
            case 28:
                this.b = w1Var;
                this.f40248c = new com.bureau.backendconfig.di.c(22, w1Var, this);
                break;
            case 29:
                this.b = w1Var;
                this.f40248c = new e0(13, this, w1Var, y0Var);
                break;
            default:
                this.b = y0Var;
                this.f40248c = new com.bureau.backendconfig.di.c(20, w1Var, y0Var);
                break;
        }
    }

    public s(w1 w1Var, g1 g1Var, int i2) {
        this.f40247a = i2;
        switch (i2) {
            case 2:
                this.b = w1Var;
                this.f40248c = new com.bureau.backendconfig.di.c(4, w1Var, this);
                break;
            case 3:
                this.b = w1Var;
                this.f40248c = new e0(1, this, w1Var, g1Var);
                break;
            default:
                this.b = g1Var;
                this.f40248c = new com.bureau.backendconfig.di.c(2, w1Var, g1Var);
                break;
        }
    }

    public s(w1 w1Var, j1 j1Var, s2 s2Var) {
        this.f40247a = 10;
        this.b = w1Var;
        this.f40248c = new com.bureau.backendconfig.di.c(10, w1Var, this);
    }

    public s(w1 w1Var, j1 j1Var, u2 u2Var) {
        this.f40247a = 13;
        this.b = w1Var;
        this.f40248c = new e0(5, this, w1Var, u2Var);
    }

    public s(w1 w1Var, j1 j1Var, v2 v2Var, int i2) {
        this.f40247a = i2;
        switch (i2) {
            case 16:
                this.b = v2Var;
                this.f40248c = new u(w1Var, 19);
                break;
            case 17:
                this.b = w1Var;
                this.f40248c = new e0(7, this, w1Var, v2Var);
                break;
            default:
                this.b = w1Var;
                this.f40248c = new e0(6, this, w1Var, v2Var);
                break;
        }
    }

    public s(w1 w1Var, s3 s3Var) {
        this.f40247a = 11;
        this.b = w1Var;
        this.f40248c = new com.bureau.backendconfig.di.c(11, w1Var, this);
    }

    public s(w1 w1Var, n4 n4Var, int i2) {
        this.f40247a = i2;
        switch (i2) {
            case 20:
                this.b = w1Var;
                this.f40248c = new e0(8, this, w1Var, n4Var);
                break;
            default:
                this.b = n4Var;
                this.f40248c = new u(w1Var, 20);
                break;
        }
    }

    public s(w1 w1Var, y4 y4Var, int i2) {
        this.f40247a = i2;
        switch (i2) {
            case 24:
                this.b = w1Var;
                this.f40248c = new com.bureau.backendconfig.di.c(17, w1Var, this);
                break;
            default:
                this.b = y4Var;
                this.f40248c = new com.bureau.backendconfig.di.c(16, w1Var, y4Var);
                break;
        }
    }

    public /* synthetic */ s(w1 w1Var, dagger.android.b bVar, int i2) {
        this.f40247a = i2;
        this.b = w1Var;
        this.f40248c = bVar;
    }

    public s(w1 w1Var, m3 m3Var, int i2) {
        this.f40247a = i2;
        switch (i2) {
            case 7:
                this.b = w1Var;
                this.f40248c = new com.bureau.backendconfig.di.c(9, w1Var, this);
                break;
            case 8:
                this.b = w1Var;
                this.f40248c = new e0(3, this, w1Var, m3Var);
                break;
            case 14:
                this.b = m3Var;
                this.f40248c = new u(w1Var, 18);
                break;
            default:
                this.b = m3Var;
                this.f40248c = new com.bureau.backendconfig.di.c(8, w1Var, m3Var);
                break;
        }
    }

    public s(w1 w1Var, g6 g6Var) {
        this.f40247a = 25;
        this.b = g6Var;
        this.f40248c = new u(w1Var, 23);
    }
}
