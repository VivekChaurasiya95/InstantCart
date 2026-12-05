package in.swiggy.android.nux.login;

import android.content.Context;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LoginActivity$createViewModel$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public LoginActivity$createViewModel$2(LoginActivity loginActivity) {
        super(0, loginActivity, LoginActivity.class, "startTnsWorker", "startTnsWorker()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LoginActivity loginActivity = (LoginActivity) this.receiver;
        in.swiggy.android.commonapp.providers.b bVar = loginActivity.H;
        if (bVar == null) {
            Intrinsics.l("tnsWorkerStart");
            throw null;
        }
        Context applicationContext = loginActivity.getApplicationContext();
        IFeatureFlags iFeatureFlags = loginActivity.G;
        if (iFeatureFlags != null) {
            bVar.a(applicationContext, iFeatureFlags);
            return Unit.f87273a;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }
}
