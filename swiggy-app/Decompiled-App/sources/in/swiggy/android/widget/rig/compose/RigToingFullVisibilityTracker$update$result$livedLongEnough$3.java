package in.swiggy.android.widget.rig.compose;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigToingFullVisibilityTracker$update$result$livedLongEnough$3 extends FunctionReferenceImpl implements Function1<j1, Boolean> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        j1 j1Var = (j1) obj;
        j1Var.getClass();
        return Boolean.valueOf(((a1) this.receiver).b.containsKey(j1Var.f77623a));
    }
}
