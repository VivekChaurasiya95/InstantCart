package in.swiggy.android.nux.loginlimit;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LoginLimitErrorActivity$onActivityResult$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public LoginLimitErrorActivity$onActivityResult$1$1(LoginLimitErrorActivity loginLimitErrorActivity) {
        super(1, loginLimitErrorActivity, LoginLimitErrorActivity.class, "postLogout", "postLogout(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LoginLimitErrorActivity.K0((LoginLimitErrorActivity) this.receiver, ((Boolean) obj).booleanValue());
        return Unit.f87273a;
    }
}
