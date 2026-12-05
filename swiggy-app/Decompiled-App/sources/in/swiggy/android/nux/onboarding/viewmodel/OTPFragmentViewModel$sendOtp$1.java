package in.swiggy.android.nux.onboarding.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OTPFragmentViewModel$sendOtp$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        j jVar = (j) this.receiver;
        if (jVar.h2.b) {
            jVar.e1.postValue(Boolean.FALSE);
            jVar.u4();
        } else {
            jVar.c2.f(true);
            jVar.d2.f(true);
        }
        return Unit.f87273a;
    }
}
