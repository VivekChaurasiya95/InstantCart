package in.swiggy.android.commonapp.search.compose.result.overlays;

import android.content.Context;
import android.content.Intent;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentActivity;
import com.appsflyer.AdRevenueScheme;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.oldapi.network.responses.t;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements io.reactivex.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31652a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i2) {
        this.f31652a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01c5 A[Catch: JSONException -> 0x01ab, TryCatch #0 {JSONException -> 0x01ab, blocks: (B:50:0x0187, B:52:0x019e, B:54:0x01a8, B:71:0x01e2, B:61:0x01b3, B:62:0x01bf, B:64:0x01c5, B:68:0x01dc, B:70:0x01e0), top: B:92:0x0187 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01e0 A[Catch: JSONException -> 0x01ab, TryCatch #0 {JSONException -> 0x01ab, blocks: (B:50:0x0187, B:52:0x019e, B:54:0x01a8, B:71:0x01e2, B:61:0x01b3, B:62:0x01bf, B:64:0x01c5, B:68:0x01dc, B:70:0x01e0), top: B:92:0x0187 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01db A[SYNTHETIC] */
    @Override // io.reactivex.functions.a
    public final void run() {
        String string;
        Iterator it;
        Object next;
        in.swiggy.android.nux.onboarding.d dVar;
        String str;
        String str2;
        int i2 = this.f31652a;
        String str3 = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((kotlinx.coroutines.channels.m) ((kotlinx.coroutines.channels.n) obj)).k0(null);
                return;
            case 1:
                SwiggyEditTextView.setOnBackKeyListener$lambda$0((Function0) obj);
                return;
            case 2:
                FragmentActivity activity = ((in.swiggy.android.discovery.fragmentcallback.e) obj).f41947a.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
            case 3:
                in.swiggy.android.feature.web.viewmodel.c cVar = ((in.swiggy.android.feature.web.service.e) obj).f50682j.F;
                cVar.getClass();
                ((in.swiggy.android.feature.web.service.e) cVar.D).H("javascript:try{showInfoPopup()}catch(error){Android.onError(error.message);}");
                return;
            case 4:
                ((in.swiggy.android.orderdetails.viewmodel.account.a) obj).invoke();
                return;
            case 5:
                in.swiggy.android.nux.login.f fVar = (in.swiggy.android.nux.login.f) obj;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.o;
                if (cVar2 == null) {
                    Intrinsics.l("mContextService");
                    throw null;
                }
                ObservableField observableField = fVar.g1;
                LoginSignupServices loginSignupServices = fVar.I;
                ObservableField observableField2 = fVar.S;
                if (!((in.swiggy.android.commons.utils.contextservice.b) cVar2).J()) {
                    loginSignupServices.T(fVar.Y3().getString(in.swiggy.android.nux_kit.c.network_not_available_message));
                    return;
                }
                if (!fVar.P.b) {
                    fVar.T.f(fVar.f4().getString(in.swiggy.android.nux_kit.c.invalid_phone_number_error_message));
                    return;
                }
                int i3 = 1;
                fVar.c0 = true;
                fVar.R.remove();
                fVar.Q.f(true);
                if (com.airbnb.lottie.compose.a.C(fVar.H, "login_and_signup_v3_flow", true)) {
                    String str4 = (String) observableField2.b;
                    String str5 = (String) observableField.b;
                    in.swiggy.android.nux.services.d dVar2 = loginSignupServices.w;
                    if (dVar2 != null) {
                        com.bumptech.glide.f.g(dVar2);
                    } else {
                        loginSignupServices.P();
                    }
                    int i4 = ForgotPasswordOTPActivityV2.D;
                    in.swiggy.android.base.services.uicomponent.a aVar = loginSignupServices.f60999l;
                    aVar.getClass();
                    Intent intent = new Intent(aVar.getActivity(), (Class<?>) ForgotPasswordOTPActivityV2.class);
                    intent.putExtra("userPhoneNumber", str4);
                    intent.putExtra("userCountryCode", str5);
                    intent.putExtra("comingFrom", "onlyOTPVerify");
                    aVar.startActivity(intent);
                } else {
                    in.swiggy.android.tejas.apiServices.f fVar2 = fVar.J;
                    String str6 = (String) observableField2.b;
                    in.swiggy.android.tejas.oldapi.c cVar3 = new in.swiggy.android.tejas.oldapi.c(new in.swiggy.android.nux.login.c(fVar, 0), new in.swiggy.android.nux.login.c(fVar, i3));
                    in.swiggy.android.nux.login.c cVar4 = new in.swiggy.android.nux.login.c(fVar, 2);
                    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<t>> dVarF = fVar2.k() ? fVar2.g().f(str6) : null;
                    if (!fVar2.k()) {
                        dVarF = fVar2.g().f(str6).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                    }
                    io.reactivex.d dVarJ = fVar2.j(dVarF);
                    in.swiggy.android.networkutils.e eVarI = fVar2.i(cVar3, cVar4, io.reactivex.internal.functions.c.f86441c);
                    dVarJ.a(eVarI);
                    fVar2.b().b(eVarI);
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("truecaller-autofill-supported", "no");
                    jSONObject.put("login_launch_screen", fVar.Z);
                    String str7 = fVar.A1;
                    if (str7 == null) {
                        it = fVar.x1.values().iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            dVar = (in.swiggy.android.nux.onboarding.d) next;
                            if (dVar != null) {
                                str3 = dVar.b;
                            }
                        } while (!in.swiggy.android.nux.login.f.x4(((in.swiggy.android.nux.onboarding.d) next).f60874a).equals(observableField.b));
                        dVar = (in.swiggy.android.nux.onboarding.d) next;
                        if (dVar != null) {
                            str3 = dVar.b;
                        }
                    } else {
                        in.swiggy.android.nux.onboarding.d dVar3 = (in.swiggy.android.nux.onboarding.d) fVar.x1.get(str7);
                        String str8 = dVar3 != null ? dVar3.b : null;
                        if (str8 == null) {
                            it = fVar.x1.values().iterator();
                            do {
                                if (it.hasNext()) {
                                    next = it.next();
                                } else {
                                    next = null;
                                }
                                dVar = (in.swiggy.android.nux.onboarding.d) next;
                                if (dVar != null) {
                                    str3 = dVar.b;
                                }
                            } while (!in.swiggy.android.nux.login.f.x4(((in.swiggy.android.nux.onboarding.d) next).f60874a).equals(observableField.b));
                            dVar = (in.swiggy.android.nux.onboarding.d) next;
                            if (dVar != null) {
                                str3 = dVar.b;
                            }
                        } else {
                            str3 = str8;
                        }
                    }
                    jSONObject.put(AdRevenueScheme.COUNTRY, str3);
                    jSONObject.put(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, observableField2.b);
                    jSONObject.put("country_code", observableField.b);
                    string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    break;
                } catch (JSONException e2) {
                    w.l("LoginControllerViewModel", e2);
                    string = "-";
                }
                in.swiggy.android.analytics.gtm.c cVarF = fVar.b4().f(9999, "login-half-card", "click-continue", "-", string);
                cVarF.getClass();
                fVar.b4().d(cVarF);
                return;
            default:
                in.swiggy.android.orderdetails.viewmodel.a aVar2 = (in.swiggy.android.orderdetails.viewmodel.a) obj;
                in.swiggy.android.tejas.oldapi.models.help.b bVar = aVar2.v;
                in.swiggy.android.orderdetails.controllerservices.impl.b bVar2 = aVar2.E;
                if (bVar != null && (str2 = bVar.layerConversationId) != null && bVar2 != null) {
                    aVar2.D.getClass();
                    in.swiggy.android.mvvm.services.m mVar = bVar2.f61174a;
                    in.swiggy.android.commoninterfaces.l lVar = bVar2.f61175c;
                    if (lVar == null) {
                        Intrinsics.l("webConstants");
                        throw null;
                    }
                    LynxData lynxData = new LynxData(defpackage.w.m(((in.swiggy.android.feature.web.a) lVar).n, "support/", str2), false, 0, null, null, null, false, null, 254, null);
                    int requestCode = lynxData.getRequestCode();
                    Context context = mVar.getF30397e();
                    context.getClass();
                    Intent intent2 = new Intent(context, (Class<?>) LynxActivity.class);
                    intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                    if (requestCode == -9) {
                        mVar.q0(intent2);
                    } else {
                        mVar.C(intent2, requestCode);
                    }
                }
                if (bVar == null || (str = bVar.layerConversationId) == null) {
                    return;
                }
                String str9 = bVar2 != null ? "order-specific-help" : "";
                int iH4 = aVar2.h4(str);
                if (aVar2.y.b) {
                    aVar2.b4().d(aVar2.b4().f(aVar2.H, str9, "click-open-conversation", bVar.layerConversationId, String.valueOf(iH4)));
                    return;
                } else {
                    aVar2.b4().d(aVar2.b4().f(aVar2.H, str9, "click-closed-conversation", bVar.layerConversationId, String.valueOf(iH4)));
                    return;
                }
        }
    }
}
