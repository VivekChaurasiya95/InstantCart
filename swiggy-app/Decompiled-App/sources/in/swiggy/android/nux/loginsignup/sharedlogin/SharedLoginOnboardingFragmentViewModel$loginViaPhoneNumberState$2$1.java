package in.swiggy.android.nux.loginsignup.sharedlogin;

import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.nux.onboarding.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        f fVar = (f) this.receiver;
        fVar.getClass();
        fVar.W3(EventType.CLICK, "click-login", "-");
        fVar.f60819l.setValue(new l(new r()));
        return Unit.f87273a;
    }
}
