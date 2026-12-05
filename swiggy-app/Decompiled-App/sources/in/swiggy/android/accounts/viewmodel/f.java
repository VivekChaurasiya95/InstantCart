package in.swiggy.android.accounts.viewmodel;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.activities.SettingsActivity;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29721a;
    public final /* synthetic */ m b;

    public /* synthetic */ f(m mVar, int i2) {
        this.f29721a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList;
        String link;
        String title;
        String benefitType;
        String walletMessage;
        int i2 = this.f29721a;
        int i3 = 2;
        String str = "";
        int i4 = 8;
        int i5 = 4;
        int i6 = 1;
        m mVar = this.b;
        switch (i2) {
            case 0:
                return new j0((int) mVar.f4().s(in.swiggy.android.accounts.c.font_size_12sp), mVar.f4().getString(in.swiggy.android.accounts.h.account_controller__payment_lable), new b(mVar, 18), mVar.w3, null, Integer.valueOf(in.swiggy.android.composer.c.ic_payment), 16);
            case 1:
                return new j0((int) mVar.f4().s(in.swiggy.android.accounts.c.font_size_12sp), mVar.f4().getString(in.swiggy.android.accounts.h.account_controller__refund_new_lable), new b(mVar, 11), mVar.w3, mVar.c2, Integer.valueOf(in.swiggy.android.composer.c.ic_refunds), 32);
            case 2:
                return new s(mVar.f4().getString(in.swiggy.android.accounts.h.account_controller__favorites_lable), "", mVar.f4().getString(in.swiggy.android.accounts.h.test_tag_item_swiggy_cbcc), false, (int) mVar.f4().s(in.swiggy.android.accounts.c.font_size_16sp), Integer.valueOf(in.swiggy.android.composer.c.ic_favourites_options), new b(mVar, i4), false, 640);
            case 3:
                b bVar = new b(mVar, 13);
                n0 n0Var = new n0();
                n0Var.v = bVar;
                return n0Var;
            case 4:
                in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                fVar.H();
                AppCompatActivity appCompatActivityA0 = fVar.f29601l.a0();
                appCompatActivityA0.getClass();
                int i7 = SettingsActivity.G;
                androidx.camera.core.c.y(appCompatActivityA0);
                mVar.T1.f(8);
                return Unit.f87273a;
            case 5:
                b bVar2 = new b(mVar, 7);
                w wVar = new w();
                wVar.v = bVar2;
                return wVar;
            case 6:
                in.swiggy.android.accounts.servicelines.s sVar = mVar.q3;
                if (sVar != null) {
                    sVar.f29677m = false;
                }
                mVar.p0.A = 1;
                mVar.s4();
                in.swiggy.android.accounts.servicelines.s sVar2 = mVar.q3;
                if (sVar2 == null || (arrayList = sVar2.f29676l) == null || !(!arrayList.isEmpty())) {
                    in.swiggy.android.accounts.servicelines.s sVar3 = mVar.q3;
                    if (sVar3 != null) {
                        sVar3.l(mVar.k3);
                    }
                } else {
                    in.swiggy.android.accounts.servicelines.s sVar4 = mVar.q3;
                    if (sVar4 != null) {
                        sVar4.m(mVar.l3, false);
                    }
                }
                return Unit.f87273a;
            case 7:
                b bVar3 = new b(mVar, 14);
                x xVar = new x();
                xVar.v = bVar3;
                return xVar;
            case 8:
                mVar.M.a().B();
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar = mVar.D;
                String str2 = ((in.swiggy.android.feature.web.a) mVar.N4()).L;
                in.swiggy.android.accounts.fragmentservices.impl.f fVar2 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar;
                fVar2.getClass();
                str2.getClass();
                fVar2.P();
                in.swiggy.android.feature.navigator.a.a(fVar2.f29601l, new com.moengage.richnotification.internal.builder.a(str2, i5));
                mVar.T1.f(8);
                return Unit.f87273a;
            case 9:
                String str3 = (String) mVar.q2.b;
                str = str3 != null ? str3 : "";
                j jVar = new j(mVar, 3);
                r rVar = new r();
                rVar.v = str;
                rVar.w = jVar;
                return rVar;
            case 10:
                mVar.s2 = true;
                a0 a0Var = mVar.F2;
                if (a0Var != null) {
                    a0Var.H.f(4);
                }
                ((in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D).a0(((in.swiggy.android.feature.web.a) mVar.N4()).K);
                mVar.T1.f(8);
                return Unit.f87273a;
            case 11:
                in.swiggy.android.commons.utils.contextservice.c cVarV3 = mVar.V3();
                in.swiggy.android.tejas.feature.user.m mVarM = ((in.swiggy.android.repositories.saveablecontexts.f) mVar.d4()).M();
                String icon = mVarM != null ? mVarM.getIcon() : null;
                return ((in.swiggy.android.commons.utils.contextservice.b) cVarV3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarV3).r(), icon != null ? icon : "");
            case 12:
                ((in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D).f29601l.getActivity().onBackPressed();
                return Unit.f87273a;
            case 13:
                return Integer.valueOf(((in.swiggy.android.differentialapps.c) mVar.Q).a().f41493g);
            case 14:
                return Integer.valueOf(((in.swiggy.android.differentialapps.c) mVar.Q).a().f41497k);
            case 15:
                mVar.T1.f(8);
                return Unit.f87273a;
            case 16:
                in.swiggy.android.analytics.interfaces.a aVar2 = mVar.O;
                aVar2.d(aVar2.t(CLConstants.LABEL_ACCOUNT, "click-login", "-", 9999));
                in.swiggy.android.accounts.fragmentservices.impl.f fVar3 = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                fVar3.getClass();
                fVar3.H();
                in.swiggy.android.mvvm.services.m mVar2 = fVar3.f29601l;
                mVar2.getClass();
                int i8 = LoginActivity.I;
                Intent intent = new Intent(mVar2.getActivity(), (Class<?>) LoginActivity.class);
                intent.putExtra("LoginControllerViewModellaunchScenario", "LoginControllerViewModelLoginFromAccount");
                intent.putExtra("comingFrom", CLConstants.LABEL_ACCOUNT);
                mVar2.q0(intent);
                in.swiggy.android.apputils.g0.f30330c = true;
                return Unit.f87273a;
            case 17:
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar3 = mVar.D;
                androidx.work.impl.model.c cVar = ((in.swiggy.android.feature.web.a) mVar.N4()).v;
                kotlin.reflect.k kVar = in.swiggy.android.feature.web.a.O[1];
                cVar.getClass();
                kVar.getClass();
                in.swiggy.android.differentialapps.b bVar4 = (in.swiggy.android.differentialapps.b) cVar.b;
                String str4 = (String) cVar.f12620a;
                ((in.swiggy.android.differentialapps.c) bVar4).getClass();
                ((in.swiggy.android.accounts.fragmentservices.impl.f) aVar3).a0(str4.concat("/terms-and-conditions"));
                return Unit.f87273a;
            case 18:
                ((in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D).a0(((in.swiggy.android.feature.web.a) mVar.N4()).w);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                CTA cta = ((in.swiggy.android.repositories.saveablecontexts.f) mVar.d4()).M().getCta();
                if (cta != null && (link = cta.getLink()) != null) {
                    in.swiggy.android.tejas.feature.user.m mVarM2 = ((in.swiggy.android.repositories.saveablecontexts.f) mVar.d4()).M();
                    in.swiggy.android.listingkit.interfaces.k.v(mVar.I, "deeplink", link, null, 4);
                    com.google.android.material.internal.l lVarA = mVar.M.a();
                    if (mVarM2 == null || (title = mVarM2.getTitle()) == null) {
                        title = "";
                    }
                    if (mVarM2 == null || (benefitType = mVarM2.getBenefitType()) == null) {
                        benefitType = "";
                    }
                    if (mVarM2 != null && (walletMessage = mVarM2.getWalletMessage()) != null) {
                        str = walletMessage;
                    }
                    ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new in.swiggy.android.analytics_sdk.event.senders.kmm.a(title, benefitType, str, i3));
                }
                return Unit.f87273a;
            case 20:
                mVar.s2 = true;
                a0 a0Var2 = mVar.F2;
                if (a0Var2 != null) {
                    a0Var2.H.f(4);
                }
                ((in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D).a0(((in.swiggy.android.feature.web.a) mVar.N4()).K);
                return Unit.f87273a;
            case 21:
                mVar.B3.invoke();
                return Unit.f87273a;
            case 22:
                mVar.B3.invoke();
                return Unit.f87273a;
            case 23:
                mVar.B3.invoke();
                return Unit.f87273a;
            case 24:
                mVar.B3.invoke();
                return Unit.f87273a;
            case 25:
                return com.airbnb.lottie.compose.a.i("true", mVar.N.getValue("android_wishlist_feature_flag"), false);
            case 26:
                com.google.android.material.internal.l lVarA2 = mVar.M.a();
                ((in.swiggy.android.analytics_sdk.d) lVarA2.b).a(new com.moengage.richnotification.internal.j(lVarA2, mVar.b2, i5));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar4 = mVar.D;
                androidx.work.impl.model.m mVar3 = ((in.swiggy.android.feature.web.a) mVar.N4()).x;
                kotlin.reflect.k kVar2 = in.swiggy.android.feature.web.a.O[2];
                mVar3.getClass();
                kVar2.getClass();
                in.swiggy.android.differentialapps.b bVar5 = (in.swiggy.android.differentialapps.b) mVar3.b;
                String str5 = (String) mVar3.f12634a;
                ((in.swiggy.android.differentialapps.c) bVar5).getClass();
                ((in.swiggy.android.accounts.fragmentservices.impl.f) aVar4).a0(str5.concat("/privacy-policy"));
                return Unit.f87273a;
            case 28:
                com.google.android.material.internal.l lVarA3 = mVar.M.a();
                ((in.swiggy.android.analytics_sdk.d) lVarA3.b).a(new com.moengage.richnotification.internal.j(lVarA3, mVar.b2, i5));
                return Unit.f87273a;
            default:
                mVar.s2 = true;
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new com.moengage.richnotification.internal.builder.a(mVar.B4().y, 12));
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar5 = mVar.D;
                mVar.p0.w.size();
                mVar.p0.y.size();
                in.swiggy.android.accounts.fragmentservices.impl.f fVar4 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar5;
                fVar4.P();
                in.swiggy.android.feature.navigator.a.a(fVar4.f29601l, new in.swiggy.android.accounts.fragmentservices.impl.a(fVar4, i6));
                return Unit.f87273a;
        }
    }
}
