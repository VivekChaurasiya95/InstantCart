package in.swiggy.android.tejas.dns;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SwiggyBaseDnsParallel$lookupSystemWithTimeout$system$1 extends FunctionReferenceImpl implements Function1<f, Unit> {
    public SwiggyBaseDnsParallel$lookupSystemWithTimeout$system$1(m mVar) {
        super(1, mVar, m.class, "log", "log(Lin/swiggy/android/tejas/dns/ParallelDNSEvents;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        ((m) this.receiver).b(fVar);
        return Unit.f87273a;
    }
}
