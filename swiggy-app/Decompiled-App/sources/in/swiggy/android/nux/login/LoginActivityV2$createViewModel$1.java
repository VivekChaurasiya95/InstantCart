package in.swiggy.android.nux.login;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LoginActivityV2$createViewModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LoginActivityV2 loginActivityV2 = (LoginActivityV2) this.receiver;
        int i2 = LoginActivityV2.O;
        loginActivityV2.getClass();
        try {
            int i3 = SystemCheckActivity.f66136k;
            loginActivityV2.startActivity(in.swiggy.android.widget.grid.rxcards.view.di.b.I(loginActivityV2));
            loginActivityV2.finishAffinity();
        } catch (Exception e2) {
            w.l("LoginActivityV2", e2);
        }
        return Unit.f87273a;
    }
}
