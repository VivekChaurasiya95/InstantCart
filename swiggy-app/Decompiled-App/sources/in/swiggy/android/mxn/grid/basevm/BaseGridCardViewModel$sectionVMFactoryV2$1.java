package in.swiggy.android.mxn.grid.basevm;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BaseGridCardViewModel$sectionVMFactoryV2$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public BaseGridCardViewModel$sectionVMFactoryV2$1(d dVar) {
        super(1, dVar, d.class, "autoScroll", "autoScroll(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d dVar = (d) this.receiver;
        if (zBooleanValue) {
            dVar.T0().invoke();
        } else {
            dVar.K0().invoke();
        }
        return Unit.f87273a;
    }
}
