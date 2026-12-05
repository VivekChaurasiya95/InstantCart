package in.swiggy.android.nux.login;

import android.content.Context;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LoginActivityV2$createViewModel$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LoginActivityV2 loginActivityV2 = (LoginActivityV2) this.receiver;
        in.swiggy.android.commonapp.providers.b bVar = loginActivityV2.M;
        if (bVar == null) {
            Intrinsics.l("tnsWorkerStarter");
            throw null;
        }
        Context applicationContext = loginActivityV2.getApplicationContext();
        IFeatureFlags iFeatureFlags = loginActivityV2.I;
        if (iFeatureFlags != null) {
            bVar.a(applicationContext, iFeatureFlags);
            return Unit.f87273a;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }
}
