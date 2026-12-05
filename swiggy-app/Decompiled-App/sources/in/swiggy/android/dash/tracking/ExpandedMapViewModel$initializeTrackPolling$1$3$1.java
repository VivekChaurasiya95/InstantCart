package in.swiggy.android.dash.tracking;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ExpandedMapViewModel$initializeTrackPolling$1$3$1 extends FunctionReferenceImpl implements Function1<io.reactivex.disposables.b, Boolean> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        io.reactivex.disposables.b bVar = (io.reactivex.disposables.b) obj;
        bVar.getClass();
        return Boolean.valueOf(((io.reactivex.disposables.a) this.receiver).b(bVar));
    }
}
