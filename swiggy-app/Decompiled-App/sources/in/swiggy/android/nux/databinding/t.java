package in.swiggy.android.nux.databinding;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60554a;
    public in.swiggy.android.nux.loginsignup.phonenumber.k b;

    public /* synthetic */ t(int i2) {
        this.f60554a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        in.swiggy.android.analytics.gtm.c cVarT;
        switch (this.f60554a) {
            case 0:
                this.b.U3(false);
                return null;
            case 1:
                in.swiggy.android.nux.loginsignup.phonenumber.k kVar = this.b;
                kVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = kVar.A0;
                if (j2 == 0 || jCurrentTimeMillis - j2 > UIConstant.DOUBLE_CLICK_TIME_INTERVAL) {
                    kVar.A0 = jCurrentTimeMillis;
                }
                String str = in.swiggy.android.apputils.x.f30426a;
                ((in.swiggy.android.dependencyconfig.d) kVar.f60788g).f41467a.getClass();
                return null;
            default:
                in.swiggy.android.nux.loginsignup.phonenumber.k kVar2 = this.b;
                boolean z = kVar2.W;
                Lazy lazy = kVar2.B;
                if (z) {
                    io.reactivex.processors.a aVar = kVar2.p;
                    if (aVar == null) {
                        Intrinsics.l("deeplinkProcessor");
                        throw null;
                    }
                    aVar.t(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                }
                JSONObject jSONObjectP = com.appsflyer.internal.k.p("OnboardingFlowType", "ExpressOnboarding");
                boolean z2 = kVar2.O;
                if (!z2) {
                    if (z2) {
                        androidx.work.impl.model.p.j();
                    } else {
                        cVarT = kVar2.S3().t("onboarding-screen", "click-skip", "-", 9999);
                        cVarT.getClass();
                    }
                    return null;
                }
                cVarT = kVar2.S3().f(9999, "login", "click-login", "Skip", JSONObjectInstrumentation.toString(jSONObjectP));
                cVarT.getClass();
                kVar2.S3().d(cVarT);
                if (((in.swiggy.android.commons.utils.contextservice.b) kVar2.R3()).K() && ((in.swiggy.android.commons.utils.contextservice.b) kVar2.R3()).I()) {
                    ((in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) lazy.getF87262a()).b(true);
                } else if (!((in.swiggy.android.commons.utils.contextservice.b) kVar2.R3()).I() || kVar2.O) {
                    kVar2.R.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.nux.onboarding.n(12, false, false)));
                } else {
                    ((in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) lazy.getF87262a()).b(true);
                }
                return null;
        }
    }
}
