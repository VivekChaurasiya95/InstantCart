package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.activities.ForceUpdateActivity;
import in.swiggy.android.activities.InstamartProductDescriptionActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dash.bulletText.BulletTextFragment;
import in.swiggy.android.dash.feedback.FeedbackFragment;
import in.swiggy.android.dash.tracking.bottomsheet.CalloutBottomSheetFragment;
import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionActivity;
import in.swiggy.android.feature.rating.ui.RatingBottomSheetDialogFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.SaveShoppingListPopup;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.mxn.instamart.grid.viewModel.marker.GridMarkerBottomSheet;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.referral.ReferralSearchActivity;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import java.util.ArrayList;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39298a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f39301e;

    public a0(w1 w1Var, int i2) {
        this.f39298a = i2;
        int i3 = 1;
        int i4 = 2;
        int i5 = 0;
        switch (i2) {
            case 10:
                this.b = w1Var;
                this.f39299c = new a2(w1Var, this, 1, 11);
                this.f39300d = new a2(w1Var, this, 0, 11);
                this.f39301e = new a2(w1Var, this, 2, 11);
                break;
            case 11:
                this.b = w1Var;
                this.f39299c = new a2(w1Var, this, 1, 12);
                this.f39301e = new a2(w1Var, this, 0, 12);
                this.f39300d = dagger.internal.b.b(new a2(w1Var, this, 2, 12));
                break;
            case 15:
                this.b = w1Var;
                this.f39299c = new v3(w1Var, this, 1, 2);
                this.f39301e = new v3(w1Var, this, 0, 2);
                this.f39300d = dagger.internal.b.b(new v3(w1Var, this, 2, 2));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                this.b = w1Var;
                this.f39299c = new q4(w1Var, this, i3, i5);
                this.f39301e = new q4(w1Var, this, i5, i5);
                this.f39300d = dagger.internal.b.b(new q4(w1Var, this, i4, i5));
                break;
            case 28:
                this.b = w1Var;
                int i6 = 28;
                this.f39299c = new q4(w1Var, this, i3, i6);
                this.f39301e = new q4(w1Var, this, i5, i6);
                this.f39300d = dagger.internal.b.b(new q4(w1Var, this, i4, i6));
                break;
            default:
                this.b = w1Var;
                int i7 = 29;
                this.f39299c = new k(w1Var, this, i3, i7);
                this.f39300d = new k(w1Var, this, i4, i7);
                this.f39301e = new k(w1Var, this, i5, i7);
                break;
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39298a;
        dagger.internal.e eVar = this.f39300d;
        Object obj2 = this.f39299c;
        Object obj3 = this.b;
        Object obj4 = this.f39301e;
        switch (i2) {
            case 0:
                BulletTextFragment bulletTextFragment = (BulletTextFragment) obj;
                bulletTextFragment.N = (dagger.android.c) ((y1) obj2).p.get();
                bulletTextFragment.T = new in.swiggy.android.dash.bulletText.b((String) eVar.get(), (ArrayList) ((dagger.internal.e) obj4).get());
                break;
            case 1:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet.x1 = (dagger.android.c) ((g1) obj2).K.get();
                comboCustomisationBottomSheet.A1 = (defpackage.y) obj4;
                comboCustomisationBottomSheet.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case 2:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet2 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet2.x1 = (dagger.android.c) ((j1) obj2).B.get();
                comboCustomisationBottomSheet2.A1 = (defpackage.y) obj4;
                comboCustomisationBottomSheet2.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case 3:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet3 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet3.x1 = (dagger.android.c) ((c6) obj2).f39424m.get();
                comboCustomisationBottomSheet3.A1 = (defpackage.y) obj4;
                comboCustomisationBottomSheet3.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case 4:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet4 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet4.x1 = (dagger.android.c) ((l6) obj2).n.get();
                comboCustomisationBottomSheet4.A1 = (defpackage.y) obj4;
                comboCustomisationBottomSheet4.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case 5:
                CalloutBottomSheetFragment calloutBottomSheetFragment = (CalloutBottomSheetFragment) obj;
                calloutBottomSheetFragment.N = (dagger.android.c) ((y1) obj2).p.get();
                calloutBottomSheetFragment.T = new in.swiggy.android.dash.tracking.bottomsheet.a((in.swiggy.android.dash.b) eVar.get(), (in.swiggy.android.dash.tracking.bottomsheet.b) ((dagger.internal.e) obj4).get());
                break;
            case 6:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet5 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet5.x1 = (dagger.android.c) ((e2) obj2).f39522k.get();
                comboCustomisationBottomSheet5.A1 = (defpackage.y) obj4;
                comboCustomisationBottomSheet5.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case 7:
                TooltipHighlightFragment tooltipHighlightFragment = (TooltipHighlightFragment) obj;
                tooltipHighlightFragment.N = (in.swiggy.android.mvvm.services.k) ((w1) obj3).r.get();
                tooltipHighlightFragment.O = (k) obj2;
                break;
            case 8:
                DineoutMenuActivity dineoutMenuActivity = (DineoutMenuActivity) obj;
                dineoutMenuActivity.f27359i = (dagger.android.c) ((k) obj4).get();
                dineoutMenuActivity.f47080l = (in.swiggy.android.apputils.d0) ((w1) obj3).l3.get();
                break;
            case 9:
                FeedbackFragment feedbackFragment = (FeedbackFragment) obj;
                y1 y1Var = (y1) obj2;
                feedbackFragment.N = (dagger.android.c) y1Var.p.get();
                feedbackFragment.P = new in.swiggy.android.dash.feedback.b((in.swiggy.android.dash.feedback.a) eVar.get(), (FeedbackLaunchItem) y1Var.v.get(), (Integer) y1Var.w.get(), (in.swiggy.android.mvvm.services.k) ((w1) obj4).r.get());
                break;
            case 10:
                ForceUpdateActivity forceUpdateActivity = (ForceUpdateActivity) obj;
                forceUpdateActivity.f27359i = (dagger.android.c) ((a2) eVar).get();
                w1 w1Var = (w1) obj3;
                forceUpdateActivity.f29766k = dagger.internal.b.a(w1Var.f40459d);
                forceUpdateActivity.f29767l = dagger.internal.b.a(w1Var.q7);
                forceUpdateActivity.f29768m = in.swiggy.android.config.e.m();
                forceUpdateActivity.n = dagger.internal.b.a(w1Var.f40465j);
                forceUpdateActivity.p = (a2) obj4;
                dagger.internal.b.a(w1Var.f40463h);
                break;
            case 11:
                ForgotPasswordOTPActivityV2 forgotPasswordOTPActivityV2 = (ForgotPasswordOTPActivityV2) obj;
                forgotPasswordOTPActivityV2.f27359i = (dagger.android.c) ((a2) obj4).get();
                w1 w1Var2 = (w1) obj3;
                forgotPasswordOTPActivityV2.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                forgotPasswordOTPActivityV2.n = dagger.internal.b.a(w1Var2.N);
                forgotPasswordOTPActivityV2.o = dagger.internal.b.a(w1Var2.o);
                dagger.internal.b.a(w1Var2.Q);
                forgotPasswordOTPActivityV2.p = (SharedPreferences) w1Var2.f40459d.get();
                forgotPasswordOTPActivityV2.q = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                forgotPasswordOTPActivityV2.r = w1Var2.M0();
                forgotPasswordOTPActivityV2.s = (in.swiggy.android.commons.breadcrumb.a) w1Var2.E2.get();
                forgotPasswordOTPActivityV2.t = (IFeatureFlags) w1Var2.f40463h.get();
                forgotPasswordOTPActivityV2.u = dagger.internal.b.a(w1Var2.t);
                forgotPasswordOTPActivityV2.v = (dagger.b) w1Var2.x7.f27364a;
                forgotPasswordOTPActivityV2.A = (in.swiggy.android.commoninterfaces.a) w1Var2.f40458c.get();
                break;
            case 12:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet6 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet6.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                comboCustomisationBottomSheet6.A1 = (k2) obj4;
                comboCustomisationBottomSheet6.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case 13:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet7 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet7.x1 = (dagger.android.c) ((v3) ((z3) obj2).K).get();
                comboCustomisationBottomSheet7.A1 = (k2) obj4;
                comboCustomisationBottomSheet7.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case 14:
                GridMarkerBottomSheet gridMarkerBottomSheet = (GridMarkerBottomSheet) obj;
                gridMarkerBottomSheet.x1 = (dagger.android.c) ((s3) obj2).f40281k.get();
                gridMarkerBottomSheet.A1 = (k2) obj4;
                break;
            case 15:
                InstamartProductDescriptionActivity instamartProductDescriptionActivity = (InstamartProductDescriptionActivity) obj;
                instamartProductDescriptionActivity.f27359i = (dagger.android.c) ((v3) obj4).get();
                w1 w1Var3 = (w1) obj3;
                instamartProductDescriptionActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                instamartProductDescriptionActivity.n = dagger.internal.b.a(w1Var3.N);
                instamartProductDescriptionActivity.o = dagger.internal.b.a(w1Var3.o);
                dagger.internal.b.a(w1Var3.Q);
                instamartProductDescriptionActivity.p = (SharedPreferences) w1Var3.f40459d.get();
                instamartProductDescriptionActivity.q = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                instamartProductDescriptionActivity.r = w1Var3.M0();
                instamartProductDescriptionActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var3.E2.get();
                instamartProductDescriptionActivity.t = (IFeatureFlags) w1Var3.f40463h.get();
                instamartProductDescriptionActivity.u = dagger.internal.b.a(w1Var3.t);
                instamartProductDescriptionActivity.v = (dagger.b) w1Var3.x7.f27364a;
                break;
            case 16:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet8 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet8.x1 = (dagger.android.c) ((v3) ((z3) obj2).L).get();
                comboCustomisationBottomSheet8.A1 = (k2) obj4;
                comboCustomisationBottomSheet8.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case 17:
                LatLngCorrectionActivity latLngCorrectionActivity = (LatLngCorrectionActivity) obj;
                w1 w1Var4 = (w1) obj2;
                latLngCorrectionActivity.f27359i = (dagger.android.c) w1Var4.o5.get();
                latLngCorrectionActivity.f47663k = (v3) obj4;
                latLngCorrectionActivity.f47665m = new in.swiggy.android.feature.address.d((in.swiggy.android.mvvm.services.k) w1Var4.r.get());
                latLngCorrectionActivity.n = new in.swiggy.android.accounts.fragmentservices.impl.e((in.swiggy.android.mvvm.services.k) w1Var4.r.get());
                dagger.internal.b.a(w1Var4.f40463h);
                break;
            case 18:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet9 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet9.x1 = (dagger.android.c) ((l4) obj2).o.get();
                comboCustomisationBottomSheet9.A1 = (g4) obj4;
                comboCustomisationBottomSheet9.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                OrderDetailsActivity orderDetailsActivity = (OrderDetailsActivity) obj;
                orderDetailsActivity.f27359i = (dagger.android.c) ((q4) obj4).get();
                w1 w1Var5 = (w1) obj3;
                orderDetailsActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                orderDetailsActivity.n = dagger.internal.b.a(w1Var5.N);
                orderDetailsActivity.o = dagger.internal.b.a(w1Var5.o);
                dagger.internal.b.a(w1Var5.Q);
                orderDetailsActivity.p = (SharedPreferences) w1Var5.f40459d.get();
                orderDetailsActivity.q = (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get();
                orderDetailsActivity.r = w1Var5.M0();
                orderDetailsActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var5.E2.get();
                orderDetailsActivity.t = (IFeatureFlags) w1Var5.f40463h.get();
                orderDetailsActivity.u = dagger.internal.b.a(w1Var5.t);
                orderDetailsActivity.v = (dagger.b) w1Var5.x7.f27364a;
                break;
            case 20:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet10 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet10.x1 = (dagger.android.c) ((q4) ((n) obj2).p).get();
                comboCustomisationBottomSheet10.A1 = (g4) obj4;
                comboCustomisationBottomSheet10.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case 21:
                RatingBottomSheetDialogFragment ratingBottomSheetDialogFragment = (RatingBottomSheetDialogFragment) obj;
                ratingBottomSheetDialogFragment.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                ratingBottomSheetDialogFragment.A1 = (e0) obj4;
                break;
            case 22:
                ReferralSearchActivity referralSearchActivity = (ReferralSearchActivity) obj;
                w1 w1Var6 = (w1) obj3;
                referralSearchActivity.f27359i = (dagger.android.c) w1Var6.o5.get();
                referralSearchActivity.f62525k = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                referralSearchActivity.f62526l = (SharedPreferences) w1Var6.f40459d.get();
                referralSearchActivity.f62527m = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                referralSearchActivity.n = dagger.internal.b.a(w1Var6.P);
                referralSearchActivity.o = (in.swiggy.android.referral.search.b) ((dagger.internal.e) obj4).get();
                referralSearchActivity.q = (in.swiggy.android.referral.c0) eVar.get();
                referralSearchActivity.r = (in.swiggy.android.referral.b0) ((dagger.internal.e) obj2).get();
                break;
            case 23:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet11 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet11.x1 = (dagger.android.c) ((q4) ((y0) obj2).Y).get();
                comboCustomisationBottomSheet11.A1 = (g4) obj4;
                comboCustomisationBottomSheet11.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case 24:
                SaveShoppingListPopup saveShoppingListPopup = (SaveShoppingListPopup) obj;
                saveShoppingListPopup.x1 = (dagger.android.c) ((q4) ((p4) obj2).u2).get();
                saveShoppingListPopup.A1 = (q4) obj4;
                saveShoppingListPopup.Z1 = dagger.internal.b.a(((w1) obj3).r);
                break;
            case 25:
                SaveShoppingListPopup saveShoppingListPopup2 = (SaveShoppingListPopup) obj;
                saveShoppingListPopup2.x1 = (dagger.android.c) ((q4) ((c2) obj2).u).get();
                saveShoppingListPopup2.A1 = (q4) obj4;
                saveShoppingListPopup2.Z1 = dagger.internal.b.a(((w1) obj3).r);
                break;
            case 26:
                ComboCustomisationBottomSheet comboCustomisationBottomSheet12 = (ComboCustomisationBottomSheet) obj;
                comboCustomisationBottomSheet12.x1 = (dagger.android.c) ((x5) obj2).f40573i.get();
                comboCustomisationBottomSheet12.A1 = (l5) obj4;
                comboCustomisationBottomSheet12.c2 = (in.swiggy.android.commons.utils.a) ((w1) obj3).f40467l.get();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ShoppingListSearchFragment shoppingListSearchFragment = (ShoppingListSearchFragment) obj;
                shoppingListSearchFragment.O = (dagger.android.c) ((q4) ((p4) obj2).u2).get();
                shoppingListSearchFragment.Q = (l5) obj4;
                w1 w1Var7 = (w1) obj3;
                shoppingListSearchFragment.X = (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get();
                shoppingListSearchFragment.Y = dagger.internal.b.a(w1Var7.E2);
                break;
            default:
                SignUpActivityV2 signUpActivityV2 = (SignUpActivityV2) obj;
                signUpActivityV2.f27359i = (dagger.android.c) ((q4) obj4).get();
                w1 w1Var8 = (w1) obj3;
                signUpActivityV2.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get();
                signUpActivityV2.n = dagger.internal.b.a(w1Var8.N);
                signUpActivityV2.o = dagger.internal.b.a(w1Var8.o);
                dagger.internal.b.a(w1Var8.Q);
                signUpActivityV2.p = (SharedPreferences) w1Var8.f40459d.get();
                signUpActivityV2.q = (in.swiggy.android.commons.utils.a) w1Var8.f40467l.get();
                signUpActivityV2.r = w1Var8.M0();
                signUpActivityV2.s = (in.swiggy.android.commons.breadcrumb.a) w1Var8.E2.get();
                signUpActivityV2.t = (IFeatureFlags) w1Var8.f40463h.get();
                signUpActivityV2.u = dagger.internal.b.a(w1Var8.t);
                signUpActivityV2.v = (dagger.b) w1Var8.x7.f27364a;
                break;
        }
    }

    public a0(w1 w1Var, n nVar) {
        this.f39298a = 7;
        this.b = w1Var;
        int i2 = 23;
        this.f39300d = dagger.internal.b.b(new k(w1Var, this, 2, i2));
        this.f39301e = dagger.internal.b.b(new k(w1Var, this, 1, i2));
        this.f39299c = new k(w1Var, this, 0, i2);
    }

    public a0(w1 w1Var, y0 y0Var) {
        this.f39298a = 23;
        this.b = w1Var;
        this.f39299c = y0Var;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new g4(this, 20);
    }

    public a0(w1 w1Var, g1 g1Var) {
        this.f39298a = 1;
        this.b = w1Var;
        this.f39299c = g1Var;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new defpackage.y(this, 2);
    }

    public a0(w1 w1Var, j1 j1Var) {
        this.f39298a = 2;
        this.b = w1Var;
        this.f39299c = j1Var;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new defpackage.y(this, 13);
    }

    public a0(w1 w1Var, c2 c2Var) {
        this.f39298a = 25;
        this.b = w1Var;
        this.f39299c = c2Var;
        int i2 = 20;
        this.f39300d = new q4(w1Var, this, 1, i2);
        this.f39301e = new q4(w1Var, this, 0, i2);
    }

    public a0(w1 w1Var, e2 e2Var) {
        this.f39298a = 6;
        this.b = w1Var;
        this.f39299c = e2Var;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new defpackage.y(this, 25);
    }

    public a0(w1 w1Var, s3 s3Var) {
        this.f39298a = 14;
        this.b = w1Var;
        this.f39299c = s3Var;
        this.f39300d = l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N);
        this.f39301e = new k2(this, 17);
    }

    public a0(w1 w1Var, z3 z3Var) {
        this.f39298a = 13;
        this.b = w1Var;
        this.f39299c = z3Var;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new k2(this, 11);
    }

    public a0(w1 w1Var, z3 z3Var, byte b) {
        this.f39298a = 16;
        this.b = w1Var;
        this.f39299c = z3Var;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new k2(this, 26);
    }

    public a0(w1 w1Var, n4 n4Var, l4 l4Var) {
        this.f39298a = 18;
        this.b = w1Var;
        this.f39299c = l4Var;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new g4(this, 4);
    }

    public a0(w1 w1Var, p4 p4Var, int i2) {
        this.f39298a = i2;
        this.b = w1Var;
        this.f39299c = p4Var;
        switch (i2) {
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                v1 v1Var = w1Var.r;
                this.f39300d = l0.B(w1Var.t, w1Var.f40463h, v1Var, w1Var.f40467l);
                this.f39301e = new l5(this, 5);
                break;
            default:
                int i3 = 17;
                this.f39300d = new q4(w1Var, this, 1, i3);
                this.f39301e = new q4(w1Var, this, 0, i3);
                break;
        }
    }

    public a0(w1 w1Var, c6 c6Var) {
        this.f39298a = 3;
        this.b = w1Var;
        this.f39299c = c6Var;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new defpackage.y(this, 17);
    }

    public a0(w1 w1Var, LatLngCorrectionActivity latLngCorrectionActivity) {
        this.f39298a = 17;
        this.f39299c = w1Var;
        this.b = latLngCorrectionActivity;
        this.f39300d = dagger.internal.b.b(new v3(w1Var, this, 1, 11));
        this.f39301e = new v3(w1Var, this, 0, 11);
    }

    public a0(w1 w1Var, in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar) {
        this.f39298a = 22;
        this.b = w1Var;
        int i2 = 10;
        this.f39300d = dagger.internal.b.b(new p(this, 0, i2));
        this.f39301e = dagger.internal.b.b(new p(this, 1, i2));
        this.f39299c = dagger.internal.b.b(new p(this, 2, i2));
    }

    public a0(w1 w1Var, x5 x5Var) {
        this.f39298a = 26;
        this.b = w1Var;
        this.f39299c = x5Var;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new l5(this, 1);
    }

    public a0(w1 w1Var, n nVar, byte b) {
        this.f39298a = 20;
        this.b = w1Var;
        this.f39299c = nVar;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new g4(this, 16);
    }

    public a0(w1 w1Var, m3 m3Var, int i2) {
        this.f39298a = i2;
        switch (i2) {
            case 21:
                this.b = w1Var;
                this.f39299c = m3Var;
                this.f39300d = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
                this.f39301e = new e0(11, this, w1Var, m3Var);
                break;
            default:
                this.b = w1Var;
                this.f39299c = m3Var;
                this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
                this.f39301e = new k2(this, 3);
                break;
        }
    }

    public a0(w1 w1Var, l6 l6Var) {
        this.f39298a = 4;
        this.b = w1Var;
        this.f39299c = l6Var;
        this.f39300d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39301e = new defpackage.y(this, 18);
    }

    public a0(w1 w1Var, y1 y1Var, FeedbackFragment feedbackFragment) {
        this.f39298a = 9;
        this.f39301e = w1Var;
        this.f39299c = y1Var;
        this.b = feedbackFragment;
        this.f39300d = dagger.internal.b.b(new k2(this, 1));
    }

    public a0(w1 w1Var, y1 y1Var, CalloutBottomSheetFragment calloutBottomSheetFragment) {
        this.f39298a = 5;
        this.f39299c = y1Var;
        this.b = calloutBottomSheetFragment;
        int i2 = 3;
        this.f39300d = dagger.internal.b.b(new p(this, 0, i2));
        this.f39301e = dagger.internal.b.b(new p(this, 1, i2));
    }

    public a0(w1 w1Var, y1 y1Var, BulletTextFragment bulletTextFragment) {
        this.f39298a = 0;
        this.f39299c = y1Var;
        this.b = bulletTextFragment;
        int i2 = 2;
        this.f39300d = dagger.internal.b.b(new p(this, 0, i2));
        this.f39301e = dagger.internal.b.b(new p(this, 1, i2));
    }
}
