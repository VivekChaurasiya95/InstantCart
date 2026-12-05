package in.swiggy.android.nux.loginsignup;

import android.content.Intent;
import android.text.TextUtils;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.services.LoginSignupServices;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends in.swiggy.android.tejas.oldapi.network.responses.handlers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f60649a;
    public final /* synthetic */ String b;

    public c0(e0 e0Var, String str) {
        this.f60649a = e0Var;
        this.b = str;
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.c
    public final void b(in.swiggy.android.tejas.commons.api.models.b bVar) {
        bVar.getClass();
        e0 e0Var = this.f60649a;
        if (!TextUtils.isEmpty((CharSequence) e0Var.p0.b)) {
            e0Var.a4().edit().putBoolean("StringConstantssignUpSuccessAndDialogShown", true).apply();
            in.swiggy.android.commons.utils.w.e("e0", "Setting entry for dialog shown on signup true");
        }
        in.swiggy.android.nux.databinding.a0 a0Var = e0Var.L;
        String str = this.b;
        if (str == null) {
            str = "";
        }
        a0Var.T("login_bottom_sheet", !StringsKt.T(str));
        LoginSignupServices loginSignupServices = e0Var.I;
        String str2 = (String) e0Var.Y.b;
        in.swiggy.android.nux.services.d dVar = loginSignupServices.w;
        if (dVar != null) {
            com.bumptech.glide.f.g(dVar);
        } else {
            loginSignupServices.P();
        }
        int i2 = ForgotPasswordOTPActivityV2.D;
        in.swiggy.android.base.services.uicomponent.a aVar = loginSignupServices.f60999l;
        aVar.getClass();
        Intent intent = new Intent(aVar.getActivity(), (Class<?>) ForgotPasswordOTPActivityV2.class);
        intent.putExtra("userPhoneNumber", str2);
        intent.putExtra("comingFrom", "signup");
        aVar.startActivity(intent);
        loginSignupServices.P();
        e0Var.c1.f(false);
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.c
    public final void c(in.swiggy.android.tejas.commons.api.models.b bVar) {
        bVar.getClass();
        e0 e0Var = this.f60649a;
        e0Var.I.S(0, bVar.getStatusMessage());
        e0Var.c1.f(false);
        e0Var.w4(e0.t4(bVar.getStatusCode(), bVar.getStatusMessage()));
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.c
    public final void d(in.swiggy.android.tejas.commons.api.models.b bVar) {
        bVar.getClass();
        e0 e0Var = this.f60649a;
        e0Var.I.S(0, bVar.getStatusMessage());
        e0Var.c1.f(false);
        e0Var.w4(e0.t4(bVar.getStatusCode(), bVar.getStatusMessage()));
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.c
    public final void e(in.swiggy.android.tejas.commons.api.models.b bVar) {
        bVar.getClass();
        e0 e0Var = this.f60649a;
        e0Var.I.S(-1, bVar.getStatusMessage());
        e0Var.c1.f(false);
        e0Var.w4(e0.t4(bVar.getStatusCode(), bVar.getStatusMessage()));
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.c
    public final void f(in.swiggy.android.tejas.commons.api.models.b bVar) {
        bVar.getClass();
        e0 e0Var = this.f60649a;
        e0Var.I.S(0, bVar.getStatusMessage());
        e0Var.c1.f(false);
        e0Var.w4(e0.t4(bVar.getStatusCode(), bVar.getStatusMessage()));
    }
}
