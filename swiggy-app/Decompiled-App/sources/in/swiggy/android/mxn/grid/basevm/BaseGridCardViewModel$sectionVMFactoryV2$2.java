package in.swiggy.android.mxn.grid.basevm;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BaseGridCardViewModel$sectionVMFactoryV2$2 extends FunctionReferenceImpl implements Function0<String> {
    public BaseGridCardViewModel$sectionVMFactoryV2$2(d dVar) {
        super(0, dVar, d.class, "getScrollOrigin", "getScrollOrigin()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((d) this.receiver).U0();
    }
}
