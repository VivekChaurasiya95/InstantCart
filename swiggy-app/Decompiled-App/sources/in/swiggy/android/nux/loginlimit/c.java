package in.swiggy.android.nux.loginlimit;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import defpackage.w;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.k;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60617a;
    public final /* synthetic */ LoginLimitErrorActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f60618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f60619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f60620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f60621f;

    public /* synthetic */ c(LoginLimitErrorActivity loginLimitErrorActivity, String str, String str2, String str3, String str4, int i2) {
        this.f60617a = i2;
        this.b = loginLimitErrorActivity;
        this.f60618c = str;
        this.f60619d = str2;
        this.f60620e = str3;
        this.f60621f = str4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        final int i2 = 2;
        final int i3 = 1;
        boolean z = false;
        switch (this.f60617a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i4 = LoginLimitErrorActivity.J;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    LoginLimitErrorActivity loginLimitErrorActivity = this.b;
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) loginLimitErrorActivity.q).a(), null, 28), androidx.compose.runtime.internal.g.d(-1972646056, new c(loginLimitErrorActivity, this.f60618c, this.f60619d, this.f60620e, this.f60621f, 1), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i5 = LoginLimitErrorActivity.J;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    final LoginLimitErrorActivity loginLimitErrorActivity2 = this.b;
                    String str = loginLimitErrorActivity2.D;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = str;
                    boolean zI = i0Var2.i(loginLimitErrorActivity2);
                    Object objU = i0Var2.U();
                    w0 w0Var = l.f6605a;
                    Object obj3 = objU;
                    if (zI || objU == w0Var) {
                        Function0 function0 = new Function0() { // from class: in.swiggy.android.nux.loginlimit.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i6 = i3;
                                LoginLimitErrorActivity loginLimitErrorActivity3 = loginLimitErrorActivity2;
                                switch (i6) {
                                    case 0:
                                        LoginLimitErrorActivity loginLimitErrorActivity4 = loginLimitErrorActivity2;
                                        loginLimitErrorActivity4.E.dispose();
                                        io.reactivex.processors.c cVar = loginLimitErrorActivity4.H;
                                        if (cVar == null) {
                                            Intrinsics.l("limitErrorProcessor");
                                            throw null;
                                        }
                                        cVar.t(3);
                                        f fVar = loginLimitErrorActivity4.A;
                                        if (fVar != null) {
                                            fVar.p4(new LoginLimitErrorActivity$onCreate$2$1$1$3$1$1(1, loginLimitErrorActivity4, LoginLimitErrorActivity.class, "postLogout", "postLogout(Z)V", 0), false, true);
                                        }
                                        return Unit.f87273a;
                                    case 1:
                                        f fVar2 = loginLimitErrorActivity3.A;
                                        if (fVar2 != null) {
                                            String string = fVar2.a4().getString("abuse_breach_strings_map", "{  \"title\": \"Uh oh, login limit exceeded!\",\n  \"subtitle\": \"Swiggy One can be used only on <b>%s device</b> at a time. To continue enjoying your benefits, logout from additional devices.\",\n  \"primary_cta_text\": \"Manage devices\",\n  \"secondary_cta_text\": \"Logout from this device\",\n  \"policy_link\": \"https://www.swiggy.com/terms-and-conditions\"\n}");
                                            String strOptString = string != null ? new JSONObject(string).optString("policy_link") : null;
                                            if (strOptString == null || strOptString.length() == 0) {
                                                in.swiggy.android.commoninterfaces.l lVar = fVar2.E;
                                                if (lVar == null) {
                                                    Intrinsics.l("webConstants");
                                                    throw null;
                                                }
                                                androidx.work.impl.model.c cVar2 = ((in.swiggy.android.feature.web.a) lVar).v;
                                                k kVar = in.swiggy.android.feature.web.a.O[1];
                                                cVar2.getClass();
                                                kVar.getClass();
                                                in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) cVar2.b;
                                                String str3 = (String) cVar2.f12620a;
                                                ((in.swiggy.android.differentialapps.c) bVar).getClass();
                                                strOptString = str3.concat("/terms-and-conditions");
                                            }
                                            String str4 = strOptString;
                                            i iVar = fVar2.D;
                                            iVar.getClass();
                                            if (iVar.f60630h == null) {
                                                Intrinsics.l("navigation");
                                                throw null;
                                            }
                                            Activity activity = ((in.swiggy.android.mvvm.services.m) iVar.f12629a).getActivity();
                                            if (activity != null) {
                                                LynxData lynxData = new LynxData(str4, false, 0, null, null, null, false, null, 254, null);
                                                int requestCode = lynxData.getRequestCode();
                                                Intent intent = new Intent(activity, (Class<?>) LynxActivity.class);
                                                intent.putExtras(new n(lynxData, false, null, "", "", "", "TERMS AND CONDITIONS", 6).b());
                                                if (requestCode == -9) {
                                                    activity.startActivity(intent, null);
                                                } else {
                                                    activity.startActivityForResult(intent, requestCode, null);
                                                }
                                            }
                                            fVar2.q4("click-FUP-button-devicelimit", "Fair Usage Policy");
                                        }
                                        return Unit.f87273a;
                                    default:
                                        f fVar3 = loginLimitErrorActivity3.A;
                                        if (fVar3 != null) {
                                            String str5 = loginLimitErrorActivity3.D;
                                            in.swiggy.android.commoninterfaces.l lVar2 = fVar3.E;
                                            if (lVar2 == null) {
                                                Intrinsics.l("webConstants");
                                                throw null;
                                            }
                                            String strM = w.m(((in.swiggy.android.feature.web.a) lVar2).L, "?", w.k("isFlowTypeAbuseManagement=true&abuseDeviceLimit=", str5));
                                            i iVar2 = fVar3.D;
                                            iVar2.getClass();
                                            if (iVar2.f60630h == null) {
                                                Intrinsics.l("navigation");
                                                throw null;
                                            }
                                            in.swiggy.android.mvvm.services.m mVar3 = (in.swiggy.android.mvvm.services.m) iVar2.f12629a;
                                            if (mVar3 != null) {
                                                LynxData lynxData2 = new LynxData(strM, true, 9, null, null, null, false, null, 248, null);
                                                int requestCode2 = lynxData2.getRequestCode();
                                                Context f30397e = mVar3.getF30397e();
                                                f30397e.getClass();
                                                Intent intent2 = new Intent(f30397e, (Class<?>) LynxActivity.class);
                                                intent2.putExtras(new n(lynxData2, false, null, null, null, null, null, 126).b());
                                                if (requestCode2 == -9) {
                                                    mVar3.q0(intent2);
                                                } else {
                                                    mVar3.C(intent2, requestCode2);
                                                }
                                            }
                                            fVar3.q4("click-manage-devices-devicelimit", "Manage devices");
                                        }
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var2.t0(function0);
                        obj3 = function0;
                    }
                    Function0 function1 = (Function0) obj3;
                    boolean zI2 = i0Var2.i(loginLimitErrorActivity2);
                    Object objU2 = i0Var2.U();
                    Object obj4 = objU2;
                    if (zI2 || objU2 == w0Var) {
                        Function0 function2 = new Function0() { // from class: in.swiggy.android.nux.loginlimit.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i6 = i2;
                                LoginLimitErrorActivity loginLimitErrorActivity3 = loginLimitErrorActivity2;
                                switch (i6) {
                                    case 0:
                                        LoginLimitErrorActivity loginLimitErrorActivity4 = loginLimitErrorActivity2;
                                        loginLimitErrorActivity4.E.dispose();
                                        io.reactivex.processors.c cVar = loginLimitErrorActivity4.H;
                                        if (cVar == null) {
                                            Intrinsics.l("limitErrorProcessor");
                                            throw null;
                                        }
                                        cVar.t(3);
                                        f fVar = loginLimitErrorActivity4.A;
                                        if (fVar != null) {
                                            fVar.p4(new LoginLimitErrorActivity$onCreate$2$1$1$3$1$1(1, loginLimitErrorActivity4, LoginLimitErrorActivity.class, "postLogout", "postLogout(Z)V", 0), false, true);
                                        }
                                        return Unit.f87273a;
                                    case 1:
                                        f fVar2 = loginLimitErrorActivity3.A;
                                        if (fVar2 != null) {
                                            String string = fVar2.a4().getString("abuse_breach_strings_map", "{  \"title\": \"Uh oh, login limit exceeded!\",\n  \"subtitle\": \"Swiggy One can be used only on <b>%s device</b> at a time. To continue enjoying your benefits, logout from additional devices.\",\n  \"primary_cta_text\": \"Manage devices\",\n  \"secondary_cta_text\": \"Logout from this device\",\n  \"policy_link\": \"https://www.swiggy.com/terms-and-conditions\"\n}");
                                            String strOptString = string != null ? new JSONObject(string).optString("policy_link") : null;
                                            if (strOptString == null || strOptString.length() == 0) {
                                                in.swiggy.android.commoninterfaces.l lVar = fVar2.E;
                                                if (lVar == null) {
                                                    Intrinsics.l("webConstants");
                                                    throw null;
                                                }
                                                androidx.work.impl.model.c cVar2 = ((in.swiggy.android.feature.web.a) lVar).v;
                                                k kVar = in.swiggy.android.feature.web.a.O[1];
                                                cVar2.getClass();
                                                kVar.getClass();
                                                in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) cVar2.b;
                                                String str3 = (String) cVar2.f12620a;
                                                ((in.swiggy.android.differentialapps.c) bVar).getClass();
                                                strOptString = str3.concat("/terms-and-conditions");
                                            }
                                            String str4 = strOptString;
                                            i iVar = fVar2.D;
                                            iVar.getClass();
                                            if (iVar.f60630h == null) {
                                                Intrinsics.l("navigation");
                                                throw null;
                                            }
                                            Activity activity = ((in.swiggy.android.mvvm.services.m) iVar.f12629a).getActivity();
                                            if (activity != null) {
                                                LynxData lynxData = new LynxData(str4, false, 0, null, null, null, false, null, 254, null);
                                                int requestCode = lynxData.getRequestCode();
                                                Intent intent = new Intent(activity, (Class<?>) LynxActivity.class);
                                                intent.putExtras(new n(lynxData, false, null, "", "", "", "TERMS AND CONDITIONS", 6).b());
                                                if (requestCode == -9) {
                                                    activity.startActivity(intent, null);
                                                } else {
                                                    activity.startActivityForResult(intent, requestCode, null);
                                                }
                                            }
                                            fVar2.q4("click-FUP-button-devicelimit", "Fair Usage Policy");
                                        }
                                        return Unit.f87273a;
                                    default:
                                        f fVar3 = loginLimitErrorActivity3.A;
                                        if (fVar3 != null) {
                                            String str5 = loginLimitErrorActivity3.D;
                                            in.swiggy.android.commoninterfaces.l lVar2 = fVar3.E;
                                            if (lVar2 == null) {
                                                Intrinsics.l("webConstants");
                                                throw null;
                                            }
                                            String strM = w.m(((in.swiggy.android.feature.web.a) lVar2).L, "?", w.k("isFlowTypeAbuseManagement=true&abuseDeviceLimit=", str5));
                                            i iVar2 = fVar3.D;
                                            iVar2.getClass();
                                            if (iVar2.f60630h == null) {
                                                Intrinsics.l("navigation");
                                                throw null;
                                            }
                                            in.swiggy.android.mvvm.services.m mVar3 = (in.swiggy.android.mvvm.services.m) iVar2.f12629a;
                                            if (mVar3 != null) {
                                                LynxData lynxData2 = new LynxData(strM, true, 9, null, null, null, false, null, 248, null);
                                                int requestCode2 = lynxData2.getRequestCode();
                                                Context f30397e = mVar3.getF30397e();
                                                f30397e.getClass();
                                                Intent intent2 = new Intent(f30397e, (Class<?>) LynxActivity.class);
                                                intent2.putExtras(new n(lynxData2, false, null, null, null, null, null, 126).b());
                                                if (requestCode2 == -9) {
                                                    mVar3.q0(intent2);
                                                } else {
                                                    mVar3.C(intent2, requestCode2);
                                                }
                                            }
                                            fVar3.q4("click-manage-devices-devicelimit", "Manage devices");
                                        }
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var2.t0(function2);
                        obj4 = function2;
                    }
                    Function0 function3 = (Function0) obj4;
                    boolean zI3 = i0Var2.i(loginLimitErrorActivity2);
                    Object objU3 = i0Var2.U();
                    Object obj5 = objU3;
                    if (zI3 || objU3 == w0Var) {
                        final boolean z2 = z ? 1 : 0;
                        Function0 function4 = new Function0() { // from class: in.swiggy.android.nux.loginlimit.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i6 = z2;
                                LoginLimitErrorActivity loginLimitErrorActivity3 = loginLimitErrorActivity2;
                                switch (i6) {
                                    case 0:
                                        LoginLimitErrorActivity loginLimitErrorActivity4 = loginLimitErrorActivity2;
                                        loginLimitErrorActivity4.E.dispose();
                                        io.reactivex.processors.c cVar = loginLimitErrorActivity4.H;
                                        if (cVar == null) {
                                            Intrinsics.l("limitErrorProcessor");
                                            throw null;
                                        }
                                        cVar.t(3);
                                        f fVar = loginLimitErrorActivity4.A;
                                        if (fVar != null) {
                                            fVar.p4(new LoginLimitErrorActivity$onCreate$2$1$1$3$1$1(1, loginLimitErrorActivity4, LoginLimitErrorActivity.class, "postLogout", "postLogout(Z)V", 0), false, true);
                                        }
                                        return Unit.f87273a;
                                    case 1:
                                        f fVar2 = loginLimitErrorActivity3.A;
                                        if (fVar2 != null) {
                                            String string = fVar2.a4().getString("abuse_breach_strings_map", "{  \"title\": \"Uh oh, login limit exceeded!\",\n  \"subtitle\": \"Swiggy One can be used only on <b>%s device</b> at a time. To continue enjoying your benefits, logout from additional devices.\",\n  \"primary_cta_text\": \"Manage devices\",\n  \"secondary_cta_text\": \"Logout from this device\",\n  \"policy_link\": \"https://www.swiggy.com/terms-and-conditions\"\n}");
                                            String strOptString = string != null ? new JSONObject(string).optString("policy_link") : null;
                                            if (strOptString == null || strOptString.length() == 0) {
                                                in.swiggy.android.commoninterfaces.l lVar = fVar2.E;
                                                if (lVar == null) {
                                                    Intrinsics.l("webConstants");
                                                    throw null;
                                                }
                                                androidx.work.impl.model.c cVar2 = ((in.swiggy.android.feature.web.a) lVar).v;
                                                k kVar = in.swiggy.android.feature.web.a.O[1];
                                                cVar2.getClass();
                                                kVar.getClass();
                                                in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) cVar2.b;
                                                String str3 = (String) cVar2.f12620a;
                                                ((in.swiggy.android.differentialapps.c) bVar).getClass();
                                                strOptString = str3.concat("/terms-and-conditions");
                                            }
                                            String str4 = strOptString;
                                            i iVar = fVar2.D;
                                            iVar.getClass();
                                            if (iVar.f60630h == null) {
                                                Intrinsics.l("navigation");
                                                throw null;
                                            }
                                            Activity activity = ((in.swiggy.android.mvvm.services.m) iVar.f12629a).getActivity();
                                            if (activity != null) {
                                                LynxData lynxData = new LynxData(str4, false, 0, null, null, null, false, null, 254, null);
                                                int requestCode = lynxData.getRequestCode();
                                                Intent intent = new Intent(activity, (Class<?>) LynxActivity.class);
                                                intent.putExtras(new n(lynxData, false, null, "", "", "", "TERMS AND CONDITIONS", 6).b());
                                                if (requestCode == -9) {
                                                    activity.startActivity(intent, null);
                                                } else {
                                                    activity.startActivityForResult(intent, requestCode, null);
                                                }
                                            }
                                            fVar2.q4("click-FUP-button-devicelimit", "Fair Usage Policy");
                                        }
                                        return Unit.f87273a;
                                    default:
                                        f fVar3 = loginLimitErrorActivity3.A;
                                        if (fVar3 != null) {
                                            String str5 = loginLimitErrorActivity3.D;
                                            in.swiggy.android.commoninterfaces.l lVar2 = fVar3.E;
                                            if (lVar2 == null) {
                                                Intrinsics.l("webConstants");
                                                throw null;
                                            }
                                            String strM = w.m(((in.swiggy.android.feature.web.a) lVar2).L, "?", w.k("isFlowTypeAbuseManagement=true&abuseDeviceLimit=", str5));
                                            i iVar2 = fVar3.D;
                                            iVar2.getClass();
                                            if (iVar2.f60630h == null) {
                                                Intrinsics.l("navigation");
                                                throw null;
                                            }
                                            in.swiggy.android.mvvm.services.m mVar3 = (in.swiggy.android.mvvm.services.m) iVar2.f12629a;
                                            if (mVar3 != null) {
                                                LynxData lynxData2 = new LynxData(strM, true, 9, null, null, null, false, null, 248, null);
                                                int requestCode2 = lynxData2.getRequestCode();
                                                Context f30397e = mVar3.getF30397e();
                                                f30397e.getClass();
                                                Intent intent2 = new Intent(f30397e, (Class<?>) LynxActivity.class);
                                                intent2.putExtras(new n(lynxData2, false, null, null, null, null, null, 126).b());
                                                if (requestCode2 == -9) {
                                                    mVar3.q0(intent2);
                                                } else {
                                                    mVar3.C(intent2, requestCode2);
                                                }
                                            }
                                            fVar3.q4("click-manage-devices-devicelimit", "Manage devices");
                                        }
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var2.t0(function4);
                        obj5 = function4;
                    }
                    in.swiggy.android.feature.home.bookinghud.f.c(new in.swiggy.android.composer.feature.swiggyOneDeviceLimit.state.a(str2, function1, function3, (Function0) obj5, this.f60618c, this.f60619d, this.f60620e, this.f60621f), null, ((in.swiggy.android.dependencyconfig.d) loginLimitErrorActivity2.q).a(), i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
