package in.swiggy.android.accounts.toing;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.l2;
import androidx.camera.core.imagecapture.k;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import com.facebook.appevents.j;
import com.google.android.gms.tasks.q;
import in.swiggy.android.accounts.components.data.header.ReferAndEarnUiMode;
import in.swiggy.android.accounts.servicelines.s;
import in.swiggy.android.accounts.viewmodel.a0;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.accounts.viewmodel.o;
import in.swiggy.android.accounts.viewmodel.s0;
import in.swiggy.android.accounts.viewmodel.x;
import in.swiggy.android.accounts.viewmodel.z;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.composer.feature.referral.data.f1;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends m {
    public static final /* synthetic */ int X3 = 0;
    public final in.swiggy.android.accounts.fragmentservices.interfaces.a D3;
    public final in.swiggy.android.tejas.apiServices.f E3;
    public final in.swiggy.android.analytics_sdk.a F3;
    public final in.swiggy.android.analytics.interfaces.a G3;
    public final dagger.a H3;
    public in.swiggy.android.tejas.feature.home.launchconfig.d I3;
    public in.swiggy.android.feature.fingerprint.bureau.a J3;
    public in.swiggy.android.logincommon.sharedLogin.a K3;
    public in.swiggy.android.accounts.fragmentservices.impl.e L3;
    public in.swiggy.android.tejas.feature.auth.c M3;
    public dagger.a N3;
    public dagger.a O3;
    public final Lazy P3;
    public in.swiggy.android.dochatbot.databinding.b Q3;
    public final Lazy R3;
    public final Lazy S3;
    public final String T3;
    public final boolean U3;
    public final Lazy V3;
    public final f W3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(SharedPreferences sharedPreferences, k kVar, dagger.a aVar, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2, in.swiggy.android.accounts.servicelines.responsehandler.a aVar3, in.swiggy.android.analytics.interfaces.a aVar4, in.swiggy.android.analytics_sdk.a aVar5, in.swiggy.android.commoninterfaces.d dVar, l lVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar6, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.repositories.nps.service.a aVar7, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.tejas.feature.referral.a aVar8, io.reactivex.processors.a aVar9) {
        super(aVar2, fVar, aVar7, lVar, sharedPreferences, kVar2, aVar6, kVar, aVar8, aVar5, iFeatureFlags, aVar4, aVar3, bVar, aVar, dVar);
        aVar2.getClass();
        fVar.getClass();
        aVar7.getClass();
        lVar.getClass();
        sharedPreferences.getClass();
        kVar2.getClass();
        aVar6.getClass();
        aVar9.getClass();
        aVar5.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        aVar4.getClass();
        aVar3.getClass();
        bVar.getClass();
        aVar.getClass();
        dVar.getClass();
        this.D3 = aVar2;
        this.E3 = fVar;
        this.F3 = aVar5;
        this.G3 = aVar4;
        this.H3 = aVar;
        this.P3 = LazyKt.lazy(new g(iFeatureFlags, this));
        this.R3 = LazyKt.lazy(new f(this, 5));
        this.S3 = LazyKt.lazy(new f(this, 6));
        String value = iFeatureFlags.getValue("toing_android_my_vouchers_deeplink");
        this.T3 = value == null ? "toing://webviewV2?webview_url=https://webviews.swiggy.com/portal-static-page/voucher_management/" : value;
        String value2 = this.N.getValue("toing_android_enable_my_vouchers");
        this.U3 = j.O(value2 == null ? v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : value2, false);
        this.V3 = LazyKt.lazy(new f(this, 7));
        this.W3 = new f(this, 8);
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void A5() {
        v5();
        if (this.K3 != null) {
            return;
        }
        Intrinsics.l("sharedLoginDataManager");
        throw null;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean B5() {
        return false;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean C5() {
        return false;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final c0 D4() {
        return kotlinx.coroutines.flow.i.a(new in.swiggy.android.dlsutils.state.a(f4().getString(in.swiggy.android.nux_kit.c.onboarding_login_with_swiggy), f4().getString(in.swiggy.android.nux_kit.c.onboarding_login_with_swiggy), new ToingShellAccountFragmentViewModel$loginViaSuperAppButtonState$1(0, this, i.class, "onClickLoginFromSuperApp", "onClickLoginFromSuperApp()V", 0), null, null, null, null, null, null, null, null, ((in.swiggy.android.dependencyconfig.d) this.J).a(), null, 112624));
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean D5() {
        return false;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final Function0 E4() {
        return this.W3;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean E5() {
        if (this.K3 != null) {
            return false;
        }
        Intrinsics.l("sharedLoginDataManager");
        throw null;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final x F4() {
        f fVar = new f(this, 1);
        x xVar = new x();
        xVar.v = fVar;
        return xVar;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final s0 F5(in.swiggy.android.tejas.feature.referral.model.i iVar, boolean z) {
        iVar.getClass();
        in.swiggy.android.tejas.feature.referral.model.m referralTab = iVar.getReferralTab();
        String title = referralTab.getTitle();
        String subTitle = referralTab.getSubTitle();
        swiggy.android.tejas.feature.referral.model.a info = referralTab.getInfo();
        return new s0(title, subTitle, null, null, "", 18, Integer.valueOf(in.swiggy.android.composer.c.ic_refer), new f(this, 10), new f(this, 0), z, new swiggy.android.tejas.feature.referral.model.a(info != null ? info.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String() : null, 2), ((Boolean) this.S3.getF87262a()).booleanValue(), ((f1) this.R3.getF87262a()).f38213a, ReferAndEarnUiMode.V3, 1036);
    }

    public final void I5() {
        J5(EventType.CLICK, "click-login-with-swiggy", "-");
        if (this.K3 == null) {
            Intrinsics.l("sharedLoginDataManager");
            throw null;
        }
        K5(true);
        n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$$inlined$ioScope$1(null, this), 2);
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean J4() {
        return false;
    }

    public final void J5(EventType eventType, String str, String str2) {
        in.swiggy.android.analytics.interfaces.a aVar = this.G3;
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, CLConstants.LABEL_ACCOUNT, str, "-", str2);
        int i2 = h.f29702a[eventType.ordinal()];
        if (i2 == 1) {
            aVar.a(cVarF);
        } else if (i2 == 2) {
            aVar.d(cVarF);
        } else {
            p.j();
        }
    }

    public final void K5(boolean z) {
        in.swiggy.android.dlsutils.state.a aVarA;
        c0 c0VarD4 = D4();
        if (z) {
            aVarA = in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) ((q0) D4()).getValue(), null, null, in.swiggy.android.dls.compose.superbutton.v.f44518a, null, null, 131059);
        } else {
            aVarA = in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) ((q0) D4()).getValue(), null, null, w.f44519a, new ToingShellAccountFragmentViewModel$startLoginViaSuperAppBtnLoader$1(0, this, i.class, "onClickLoginFromSuperApp", "onClickLoginFromSuperApp()V", 0), null, 131059);
        }
        ((q0) c0VarD4).l(null, aVarA);
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean U4() {
        return true;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean W4() {
        return false;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean Y4() {
        return in.swiggy.android.network.interceptors.v.t(a4(), "android_refund_history_enabled_pop", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean Z4() {
        return false;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean a5() {
        return false;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void e5(int i2) {
        if (((Boolean) this.V3.getF87262a()).booleanValue()) {
            String strG = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).G();
            dagger.a aVar = this.O3;
            if (aVar == null) {
                Intrinsics.l("foodRatingAppRatingStore");
                throw null;
            }
            b bVar = (b) aVar.get();
            strG.getClass();
            SharedPreferences sharedPreferences = bVar.f29693a;
            if (i2 < 4 || Intrinsics.e(sharedPreferences.getString("toing_food_rating_last_rated_sid", null), strG) || Intrinsics.e(sharedPreferences.getString("toing_food_rating_last_shown_sid", null), strG)) {
                return;
            }
            int i3 = sharedPreferences.getInt("toing_food_rating_high_rating_session_count", 0) + 1;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("toing_food_rating_high_rating_session_count", i3);
            editorEdit.putString("toing_food_rating_last_rated_sid", strG);
            editorEdit.apply();
            if (i3 == 1 || i3 % 5 == 0) {
                g gVar = new g(this, strG);
                in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) this.D3;
                fVar.getClass();
                AppCompatActivity appCompatActivityA0 = fVar.f29601l.a0();
                if (appCompatActivityA0 == null) {
                    return;
                }
                dagger.a aVar2 = fVar.H;
                if (aVar2 == null) {
                    Intrinsics.l("toingFoodRatingAppRatingLauncher");
                    throw null;
                }
                a aVar3 = (a) aVar2.get();
                aVar3.getClass();
                if (((in.swiggy.android.dependencyconfig.d) aVar3.f29692a).a() != AppType.Toing || appCompatActivityA0.isFinishing() || appCompatActivityA0.isDestroyed()) {
                    return;
                }
                com.google.android.play.core.review.b bVarD = com.payu.otpparser.d.D(appCompatActivityA0);
                q qVarB = bVarD.b();
                l2 l2Var = new l2(aVar3, appCompatActivityA0, bVarD, gVar);
                qVarB.getClass();
                com.google.android.gms.tasks.n nVar = new com.google.android.gms.tasks.n(com.google.android.gms.tasks.j.f21803a, l2Var);
                qVarB.b.h(nVar);
                com.google.android.gms.tasks.p.i(appCompatActivityA0).j(nVar);
                qVarB.y();
            }
        }
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void i5() {
        if (this.U3) {
            this.Z.add(new z(Y3().getString(in.swiggy.android.accounts.h.account_controller__my_vouchers_label), new f(this, 2), (int) f4().s(in.swiggy.android.accounts.c.font_size_12sp), in.swiggy.android.composer.c.ic_vouchers));
        }
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void r5() {
        if (((in.swiggy.android.repositories.saveablecontexts.f) d4()).T()) {
            dagger.a aVar = this.H3;
            this.F2 = new a0(((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).e(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).S() ? defpackage.w.m(((in.swiggy.android.repositories.saveablecontexts.f) d4()).s(), " - ", ((in.swiggy.android.repositories.saveablecontexts.f) d4()).z()) : "+91 - ".concat(((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).f()), ((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).d(), ((in.swiggy.android.repositories.saveablecontexts.f) d4()).N(), false, false, ((in.swiggy.android.repositories.saveablecontexts.f) d4()).O(), new f(this, 4), this.B3, false, true, K4());
        }
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void v4() {
        this.q3 = null;
        y4();
        ArrayList arrayList = this.o3;
        arrayList.clear();
        arrayList.add(new in.swiggy.android.accounts.servicelines.i(new ToingShellAccountFragmentViewModel$addServiceLines$1(1, this, i.class, "setUserSelectedServiceLine", "setUserSelectedServiceLine(Lin/swiggy/android/accounts/servicelines/ServiceLineProvider;)V", 0), f4(), this.E3, this.D3, new ToingShellAccountFragmentViewModel$addServiceLines$2(2, this, i.class, "reOrder", "reOrder(Lin/swiggy/android/tejas/oldapi/models/order/Order;I)V", 0), new ToingShellAccountFragmentViewModel$addServiceLines$3(3, this, i.class, "rateOrder", "rateOrder(Lin/swiggy/android/tejas/oldapi/models/order/Order;Lin/swiggy/android/tejas/feature/edm/model/EdmRatingType;Ljava/lang/Integer;)V", 0), new androidx.compose.foundation.contextmenu.b(12), this.K, e4()));
        dagger.b bVar = this.U;
        if (bVar == null) {
            Intrinsics.l("serviceLineProviderMemberInjector");
            throw null;
        }
        bVar.injectMembers(arrayList.get(0));
        ((s) arrayList.get(0)).l(this.k3);
        this.p3 = 0;
        o oVar = this.p0;
        List list = oVar.v;
        EmptyList emptyList = EmptyList.f87280a;
        this.p0 = new o(list, emptyList, emptyList, emptyList, oVar.z, oVar.A, this.C2);
        p5();
        Object obj = arrayList.get(0);
        obj.getClass();
        s sVar = (s) obj;
        this.r3 = sVar;
        y5(sVar);
        this.w2 = System.currentTimeMillis();
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void b5() {
    }
}
