package in.swiggy.android.accounts.instamart;

import android.content.SharedPreferences;
import androidx.camera.core.imagecapture.k;
import androidx.work.impl.model.p;
import com.facebook.appevents.j;
import in.swiggy.android.accounts.h;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.accounts.viewmodel.o;
import in.swiggy.android.accounts.viewmodel.s;
import in.swiggy.android.accounts.viewmodel.x;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.compose.superbutton.v;
import in.swiggy.android.tejas.apiServices.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends m {
    public final in.swiggy.android.accounts.fragmentservices.interfaces.a D3;
    public final f E3;
    public final l F3;
    public final in.swiggy.android.analytics_sdk.a G3;
    public final in.swiggy.android.analytics.interfaces.a H3;
    public in.swiggy.android.logincommon.sharedLogin.a I3;
    public final Lazy J3;
    public final Lazy K3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(SharedPreferences sharedPreferences, k kVar, dagger.a aVar, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2, in.swiggy.android.accounts.servicelines.responsehandler.a aVar3, in.swiggy.android.analytics.interfaces.a aVar4, in.swiggy.android.analytics_sdk.a aVar5, in.swiggy.android.commoninterfaces.d dVar, l lVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar6, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.repositories.nps.service.a aVar7, f fVar, in.swiggy.android.tejas.feature.referral.a aVar8, io.reactivex.processors.a aVar9) {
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
        bVar2.getClass();
        iFeatureFlags.getClass();
        aVar4.getClass();
        aVar3.getClass();
        bVar.getClass();
        aVar.getClass();
        dVar.getClass();
        this.D3 = aVar2;
        this.E3 = fVar;
        this.F3 = lVar;
        this.G3 = aVar5;
        this.H3 = aVar4;
        this.J3 = LazyKt.lazy(new a(0, iFeatureFlags));
        this.K3 = LazyKt.lazy(new b(this, 0));
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void A5() {
        v5();
        if (this.I3 != null) {
            return;
        }
        Intrinsics.l("sharedLoginDataManager");
        throw null;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final s C4() {
        int iS = (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp);
        return new s(f4().getString(((Number) this.K3.getF87262a()).intValue()), "", f4().getString(h.test_tag_item_swiggy_cbcc), false, iS, Integer.valueOf(in.swiggy.android.composer.c.ic_eatlist), new b(this, 1), false, 640);
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final c0 D4() {
        return i.a(new in.swiggy.android.dlsutils.state.a(f4().getString(in.swiggy.android.nux_kit.c.onboarding_login_with_swiggy), f4().getString(in.swiggy.android.nux_kit.c.onboarding_login_with_swiggy), new ImShellAccountFragmentViewModel$loginViaSuperAppButtonState$1(0, this, d.class, "onClickLoginFromSuperApp", "onClickLoginFromSuperApp()V", 0), null, null, null, null, null, null, null, null, ((in.swiggy.android.dependencyconfig.d) this.J).a(), null, 114672));
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean E5() {
        if (this.I3 != null) {
            return false;
        }
        Intrinsics.l("sharedLoginDataManager");
        throw null;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final x F4() {
        b bVar = new b(this, 2);
        x xVar = new x();
        xVar.v = bVar;
        return xVar;
    }

    public final void I5() {
        EventType eventType = EventType.CLICK;
        in.swiggy.android.analytics.interfaces.a aVar = this.H3;
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, CLConstants.LABEL_ACCOUNT, "click-login-with-swiggy", "-", "-");
        int i2 = c.f29627a[eventType.ordinal()];
        if (i2 == 1) {
            aVar.a(cVarF);
        } else if (i2 == 2) {
            aVar.d(cVarF);
        } else {
            p.j();
        }
        if (this.I3 == null) {
            Intrinsics.l("sharedLoginDataManager");
            throw null;
        }
        ((q0) D4()).l(null, in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) ((q0) D4()).getValue(), null, null, v.f44518a, null, null, 131059));
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final l N4() {
        return this.F3;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void O4() {
        if (V4() && U4()) {
            super.O4();
        }
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void Q4(ArrayList arrayList, boolean z) {
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean T4(String str) {
        return j.C(str != null ? Boolean.valueOf(StringsKt.K(str, "swiggy://minis", false)) : null);
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean V4() {
        String string = a4().getString("im_shell_help_section_enabled", "true");
        if (string == null) {
            string = "";
        }
        return j.O(string, false);
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void v4() {
        this.q3 = null;
        y4();
        ArrayList arrayList = this.o3;
        arrayList.clear();
        arrayList.add(new in.swiggy.android.accounts.servicelines.c(new ImShellAccountFragmentViewModel$addServiceLines$1(1, this, d.class, "setUserSelectedServiceLine", "setUserSelectedServiceLine(Lin/swiggy/android/accounts/servicelines/ServiceLineProvider;)V", 0), a4(), f4(), this.E3, this.D3, this.P));
        dagger.b bVar = this.U;
        if (bVar == null) {
            Intrinsics.l("serviceLineProviderMemberInjector");
            throw null;
        }
        bVar.injectMembers(arrayList.get(0));
        ((in.swiggy.android.accounts.servicelines.s) arrayList.get(0)).l(this.k3);
        this.p3 = 0;
        o oVar = this.p0;
        List list = oVar.v;
        EmptyList emptyList = EmptyList.f87280a;
        this.p0 = new o(list, emptyList, emptyList, emptyList, oVar.z, oVar.A, this.C2);
        p5();
        Object obj = arrayList.get(0);
        obj.getClass();
        in.swiggy.android.accounts.servicelines.s sVar = (in.swiggy.android.accounts.servicelines.s) obj;
        this.r3 = sVar;
        y5(sVar);
        this.w2 = System.currentTimeMillis();
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final s z4() {
        int iS = (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp);
        return new s(f4().getString(h.account_controller__e_gift_cards_label), "", f4().getString(h.test_tag_item_im_gift_card), false, iS, Integer.valueOf(in.swiggy.android.composer.c.ic_gift_card), new b(this, 3), false, 640);
    }
}
