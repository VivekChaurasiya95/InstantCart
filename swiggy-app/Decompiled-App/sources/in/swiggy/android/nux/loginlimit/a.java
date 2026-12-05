package in.swiggy.android.nux.loginlimit;

import android.content.SharedPreferences;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LoginLimitErrorActivity f60615a;

    public /* synthetic */ a(LoginLimitErrorActivity loginLimitErrorActivity) {
        this.f60615a = loginLimitErrorActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SharedPreferences sharedPreferences;
        Integer num = (Integer) obj;
        int i2 = LoginLimitErrorActivity.J;
        LoginLimitErrorActivity loginLimitErrorActivity = this.f60615a;
        if (num != null && num.intValue() == 1) {
            f fVar = loginLimitErrorActivity.A;
            if (fVar != null) {
                fVar.r4(false);
            }
            loginLimitErrorActivity.setResult(-1);
            loginLimitErrorActivity.finish();
        } else if (num != null && num.intValue() == -1) {
            if (Intrinsics.e(loginLimitErrorActivity.C, "home") && (sharedPreferences = in.swiggy.android.feature.logout.a.f49546d) != null) {
                com.facebook.appevents.internal.e.P(sharedPreferences, "home_screen_force_refresh_flag", Boolean.TRUE);
            }
            f fVar2 = loginLimitErrorActivity.A;
            if (fVar2 != null) {
                fVar2.p4(new LoginLimitErrorActivity$onCreate$1$1(1, loginLimitErrorActivity, LoginLimitErrorActivity.class, "postLogout", "postLogout(Z)V", 0), false, false);
            }
            loginLimitErrorActivity.setResult(0);
            loginLimitErrorActivity.finish();
        }
        return Unit.f87273a;
    }
}
