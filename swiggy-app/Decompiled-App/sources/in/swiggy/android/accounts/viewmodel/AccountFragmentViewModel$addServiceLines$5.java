package in.swiggy.android.accounts.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AccountFragmentViewModel$addServiceLines$5 extends FunctionReferenceImpl implements Function1<in.swiggy.android.accounts.servicelines.s, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.accounts.servicelines.s sVar = (in.swiggy.android.accounts.servicelines.s) obj;
        sVar.getClass();
        ((m) this.receiver).z5(sVar);
        return Unit.f87273a;
    }
}
