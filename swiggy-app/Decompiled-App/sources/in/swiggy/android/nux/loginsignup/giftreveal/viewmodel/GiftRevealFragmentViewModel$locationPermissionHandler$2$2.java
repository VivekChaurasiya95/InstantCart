package in.swiggy.android.nux.loginsignup.giftreveal.viewmodel;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.nux.onboarding.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GiftRevealFragmentViewModel$locationPermissionHandler$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e eVar = (e) this.receiver;
        eVar.W3().edit().remove("nuxLocationSetupInProgress").apply();
        in.swiggy.android.commons.utils.contextservice.c cVar = eVar.n;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) cVar).K()) {
            eVar.e4();
        } else {
            eVar.K.setValue(new l(p.f60890a));
        }
        return Unit.f87273a;
    }
}
