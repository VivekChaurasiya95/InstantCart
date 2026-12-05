package in.swiggy.android.accounts.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.AddressActivityV2;
import in.swiggy.android.activities.SettingsActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.fragments.NPSFragment;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import java.util.Optional;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29716a;
    public final /* synthetic */ m b;

    public /* synthetic */ b(m mVar, int i2) {
        this.f29716a = i2;
        this.b = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0146  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AppCompatActivity appCompatActivityA0;
        boolean z;
        in.swiggy.android.accounts.dataModel.c cVar;
        int i2 = this.f29716a;
        int i3 = 4;
        int i4 = 0;
        int i5 = 1;
        m mVar = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D).Y(mVar.N2);
                in.swiggy.android.analytics.interfaces.a aVar = mVar.O;
                aVar.d(aVar.t(mVar.B, "click-voucher-widget", "-", mVar.O2));
                return Unit.f87273a;
            case 1:
                in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                in.swiggy.android.navigation.a aVarH = fVar.H();
                in.swiggy.android.mvvm.services.m mVar2 = fVar.f29601l;
                if (mVar2 != null) {
                    Context context = mVar2.getContext();
                    aVarH.n.getClass();
                    mVar2.q0(new Intent(context, (Class<?>) AddressActivityV2.class));
                }
                return Unit.f87273a;
            case 2:
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new in.swiggy.android.accounts.servicelines.o(21));
                mVar.m5();
                return Unit.f87273a;
            case 3:
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new in.swiggy.android.accounts.servicelines.o(20));
                return Unit.f87273a;
            case 4:
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new in.swiggy.android.accounts.servicelines.o(21));
                mVar.m5();
                return Unit.f87273a;
            case 5:
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new in.swiggy.android.accounts.servicelines.o(20));
                return Unit.f87273a;
            case 6:
                ((in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D).Y("swiggy://userPhoneConsentShare?source=account");
                in.swiggy.android.analytics.interfaces.a aVar2 = mVar.O;
                aVar2.d(aVar2.t(mVar.B, "click_share_contact_restaurants", "-", mVar.P2));
                return Unit.f87273a;
            case 7:
                mVar.p0.A = 1;
                mVar.s4();
                in.swiggy.android.accounts.servicelines.s sVar = mVar.q3;
                if (sVar != null) {
                    sVar.m(mVar.l3, false);
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar3 = mVar.D;
                mVar.Y3().getString(in.swiggy.android.accounts.h.nav_option_favourites_text);
                in.swiggy.android.accounts.fragmentservices.impl.f fVar2 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar3;
                in.swiggy.android.navigation.a aVarH2 = fVar2.H();
                in.swiggy.android.mvvm.services.m mVar3 = fVar2.f29601l;
                if (mVar3 != null && (appCompatActivityA0 = mVar3.a0()) != null) {
                    String string = Uri.parse("swiggy://favourites").buildUpon().appendQueryParameter("source_page", CLConstants.LABEL_ACCOUNT).build().toString();
                    string.getClass();
                    aVarH2.f60182c.a(appCompatActivityA0, string);
                }
                return Unit.f87273a;
            case 9:
                mVar.x2.f(8);
                in.swiggy.android.accounts.fragmentservices.impl.f fVar3 = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                fVar3.H();
                in.swiggy.android.mvvm.services.m mVar4 = fVar3.f29601l;
                mVar4.getClass();
                Context applicationContext = mVar4.getContext().getApplicationContext();
                CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
                if (commonAppApplication != null) {
                    Optional optionalA = ((in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()).a();
                    Optional optional = optionalA.isPresent() ? optionalA : null;
                    if (optional != null && ((in.swiggy.android.commonapp.navigator.f) optional.get()) != null) {
                        String str = in.swiggy.android.commonapp.navigator.f.f31358e;
                        try {
                            Fragment fragmentFindFragmentByTag = mVar4.getSupportFragmentManager().findFragmentByTag(str);
                            fragmentFindFragmentByTag.getClass();
                            ((NPSFragment) fragmentFindFragmentByTag).dismiss();
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.l("f", e2);
                        }
                        int i6 = NPSFragment.e1;
                        Bundle bundleU1 = CustomBottomSheetDialogFragment.u1(false, false, true);
                        NPSFragment nPSFragment = new NPSFragment();
                        nPSFragment.setArguments(bundleU1);
                        in.swiggy.android.dodineoutwidgets.di.a.M(nPSFragment, mVar4.getSupportFragmentManager(), str, false);
                    }
                    break;
                }
                return Unit.f87273a;
            case 10:
                mVar.g5();
                return Unit.f87273a;
            case 11:
                com.google.android.material.internal.l lVarA = mVar.M.a();
                String str2 = (String) mVar.c2.b;
                ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.richnotification.internal.builder.a(str2 != null ? str2 : "", 11));
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar4 = mVar.D;
                String str3 = ((in.swiggy.android.feature.web.a) mVar.N4()).N;
                in.swiggy.android.accounts.fragmentservices.impl.f fVar4 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar4;
                fVar4.getClass();
                str3.getClass();
                fVar4.P();
                in.swiggy.android.feature.navigator.a.a(fVar4.f29601l, new com.moengage.richnotification.internal.builder.a(str3, 3));
                return Unit.f87273a;
            case 12:
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new in.swiggy.android.accounts.servicelines.o(23));
                in.swiggy.android.accounts.fragmentservices.impl.f fVar5 = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                fVar5.P();
                in.swiggy.android.feature.navigator.a.a(fVar5.f29601l, new in.swiggy.android.accounts.fragmentservices.impl.a(fVar5, 2));
                return Unit.f87273a;
            case 13:
                in.swiggy.android.accounts.fragmentservices.impl.f fVar6 = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                fVar6.H();
                AppCompatActivity appCompatActivityA1 = fVar6.f29601l.a0();
                appCompatActivityA1.getClass();
                int i7 = SettingsActivity.G;
                androidx.camera.core.c.y(appCompatActivityA1);
                return Unit.f87273a;
            case 14:
                mVar.M.a().B();
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar5 = mVar.D;
                String str4 = ((in.swiggy.android.feature.web.a) mVar.N4()).L;
                in.swiggy.android.accounts.fragmentservices.impl.f fVar7 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar5;
                fVar7.getClass();
                str4.getClass();
                fVar7.P();
                in.swiggy.android.feature.navigator.a.a(fVar7.f29601l, new com.moengage.richnotification.internal.builder.a(str4, i3));
                return Unit.f87273a;
            case 15:
                in.swiggy.android.analytics.interfaces.a aVar6 = mVar.O;
                aVar6.d(aVar6.t(mVar.B, "click-account-statement", "-", 9999));
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar7 = mVar.D;
                String value = ((in.swiggy.android.differentialapps.c) mVar.Q).b.getValue("and_account_statement_deeplink");
                if (value == null) {
                    value = "swiggy://webviewV2?payment_plugin=true&pushScreen=true&webview_url=https://webviews.swiggy.com/my-account/account-statement/";
                }
                ((in.swiggy.android.accounts.fragmentservices.impl.f) aVar7).Y(value);
                return Unit.f87273a;
            case 16:
                mVar.f5();
                return Unit.f87273a;
            case 17:
                mVar.g5();
                return Unit.f87273a;
            case 18:
                in.swiggy.android.accounts.fragmentservices.impl.f fVar8 = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                in.swiggy.android.feature.payment.services.interfaces.a aVar8 = fVar8.q;
                if (aVar8 == null) {
                    Intrinsics.l("paymentCartObjectService");
                    throw null;
                }
                Activity activity = fVar8.f29601l.getActivity();
                activity.getClass();
                ((in.swiggy.android.feature.payment.services.a) aVar8).g(activity);
                in.swiggy.android.analytics.interfaces.a aVar9 = mVar.O;
                aVar9.d(aVar9.t(CLConstants.LABEL_ACCOUNT, "click-payments-section-modes", "-", 9999));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new t0(mVar.U4());
            case 20:
                in.swiggy.android.commoninterfaces.l lVarN4 = mVar.N4();
                mVar.Q.getClass();
                return new in.swiggy.android.logincommon.viewmodels.b(lVarN4, new c(mVar, i4));
            case 21:
                return new s(mVar.Y3().getString(in.swiggy.android.accounts.h.v2_profile__account_statement_header_title), mVar.Y3().getString(in.swiggy.android.accounts.h.v2_profile__account_statement_header_subtitle), mVar.f4().getString(in.swiggy.android.accounts.h.test_tag_item_swiggy_cbcc), true, (int) mVar.f4().s(in.swiggy.android.accounts.c.font_size_20sp), Integer.valueOf(in.swiggy.android.composer.c.ic_account_statement), new b(mVar, 15), false, 640);
            case 22:
                return com.airbnb.lottie.compose.a.i("true", mVar.N.getValue("android_egift_cards_feature_flag"), false);
            case 23:
                in.swiggy.android.tejas.feature.user.a0 a0VarI = ((in.swiggy.android.repositories.saveablecontexts.f) mVar.d4()).I();
                String tag = a0VarI != null ? a0VarI.getTag() : null;
                return tag == null ? "" : tag;
            case 24:
                in.swiggy.android.tejas.feature.user.a0 a0VarI2 = ((in.swiggy.android.repositories.saveablecontexts.f) mVar.d4()).I();
                String userStatus = a0VarI2 != null ? a0VarI2.getUserStatus() : null;
                return userStatus == null ? "" : userStatus;
            case 25:
                in.swiggy.android.tejas.feature.user.a0 a0VarI3 = ((in.swiggy.android.repositories.saveablecontexts.f) mVar.d4()).I();
                String superType = a0VarI3 != null ? a0VarI3.getSuperType() : null;
                return superType == null ? "" : superType;
            case 26:
                String string2 = mVar.Y3().getString(in.swiggy.android.accounts.h.address_controller__manage_address_new_title);
                String string3 = mVar.Z4() ? mVar.Y3().getString(in.swiggy.android.accounts.h.manage_address_description) : mVar.Y3().getString(in.swiggy.android.accounts.h.manage_address_description_without_share);
                int i8 = in.swiggy.android.composer.c.ic_location;
                int iS = (int) mVar.f4().s(in.swiggy.android.accounts.c.font_size_20sp);
                if (mVar.Z4()) {
                    IFeatureFlags iFeatureFlags = mVar.N;
                    iFeatureFlags.getClass();
                    String value2 = iFeatureFlags.getValue("address_share_account_page_card_enabled");
                    if (value2 == null) {
                        value2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    }
                    if (com.facebook.appevents.j.O(value2, false)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return new y(string2, string3, z, iS, Integer.valueOf(i8), new b(mVar, i5));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                mVar.s2 = true;
                return new u0(mVar.Y3().getString(in.swiggy.android.accounts.h.account_controller_3p_lable), mVar.Y3().getString(in.swiggy.android.accounts.h.account_controller_3p_subtitle), mVar.U4(), new b(mVar, 10));
            case 28:
                String string4 = mVar.H.getString("account_referral_ux4_v2", "{\"enable_referral_flow\": false, \"account_entry_point_title\": {\"text\": \"Refer friends & earn upto ₹2500  \", \"subtext\": \"Refer a friend & earn upto ₹500 cashback on Swiggy\"},\"account_entry_point_subtitle\": {\"text\": \"Did you know?\", \"subtext\": \"You get ₹50 every time your friend places their first order \"}}");
                if (string4 == null) {
                    string4 = "{\"enable_referral_flow\": false, \"account_entry_point_title\": {\"text\": \"Refer friends & earn upto ₹2500  \", \"subtext\": \"Refer a friend & earn upto ₹500 cashback on Swiggy\"},\"account_entry_point_subtitle\": {\"text\": \"Did you know?\", \"subtext\": \"You get ₹50 every time your friend places their first order \"}}";
                }
                try {
                    kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                    rVar.getClass();
                    cVar = (in.swiggy.android.accounts.dataModel.c) rVar.b(string4, in.swiggy.android.accounts.dataModel.c.Companion.serializer());
                    break;
                } catch (Exception e3) {
                    in.swiggy.android.commons.utils.w.l("m", e3);
                    kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                    rVar2.getClass();
                    cVar = (in.swiggy.android.accounts.dataModel.c) rVar2.b("{\"enable_referral_flow\": false, \"account_entry_point_title\": {\"text\": \"Refer friends & earn upto ₹2500  \", \"subtext\": \"Refer a friend & earn upto ₹500 cashback on Swiggy\"},\"account_entry_point_subtitle\": {\"text\": \"Did you know?\", \"subtext\": \"You get ₹50 every time your friend places their first order \"}}", in.swiggy.android.accounts.dataModel.c.Companion.serializer());
                }
                if (!cVar.f29576a) {
                    return null;
                }
                in.swiggy.android.accounts.dataModel.g gVar = cVar.b;
                String str5 = gVar.f29579a;
                String str6 = gVar.b;
                in.swiggy.android.accounts.dataModel.g gVar2 = cVar.f29577c;
                String str7 = gVar2.f29579a;
                String str8 = gVar2.b;
                in.swiggy.android.commons.utils.contextservice.c cVarV3 = mVar.V3();
                String strA = ((in.swiggy.android.commons.utils.contextservice.b) cVarV3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarV3).r(), "ic_ofo_small_box.webp");
                boolean zU4 = mVar.U4();
                mVar.Q.getClass();
                return new s0(str5, str6, str7, str8, strA, (int) mVar.f4().s(in.swiggy.android.accounts.c.font_size_20sp), Integer.valueOf(in.swiggy.android.composer.c.ic_refer), new b(mVar, i3), new b(mVar, 5), zU4, null, false, null, null, 30720);
            default:
                return new u(mVar.Y3().getString(in.swiggy.android.accounts.h.v2_profile__help_header_title), mVar.Y3().getString(in.swiggy.android.accounts.h.v2_profile__help_header_subtitle), new f(mVar, 29));
        }
    }
}
