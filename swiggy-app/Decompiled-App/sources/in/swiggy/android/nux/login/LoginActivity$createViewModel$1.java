package in.swiggy.android.nux.login;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LoginActivity$createViewModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public LoginActivity$createViewModel$1(LoginActivity loginActivity) {
        super(0, loginActivity, LoginActivity.class, "launchTamperActivity", "launchTamperActivity()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LoginActivity loginActivity = (LoginActivity) this.receiver;
        int i2 = LoginActivity.I;
        loginActivity.getClass();
        try {
            int i3 = SystemCheckActivity.f66136k;
            loginActivity.startActivity(in.swiggy.android.widget.grid.rxcards.view.di.b.I(loginActivity));
            loginActivity.finishAffinity();
        } catch (Exception e2) {
            w.l("LoginActivity", e2);
        }
        return Unit.f87273a;
    }
}
