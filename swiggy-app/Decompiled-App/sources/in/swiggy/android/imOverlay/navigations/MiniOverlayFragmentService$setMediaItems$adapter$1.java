package in.swiggy.android.imOverlay.navigations;

import in.swiggy.dls.im.componentkit.items.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MiniOverlayFragmentService$setMediaItems$adapter$1 extends FunctionReferenceImpl implements Function1<z, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        z zVar = (z) obj;
        ((a) this.receiver).b.A0 = zVar;
        if (zVar != null) {
            zVar.d();
        }
        return Unit.f87273a;
    }
}
