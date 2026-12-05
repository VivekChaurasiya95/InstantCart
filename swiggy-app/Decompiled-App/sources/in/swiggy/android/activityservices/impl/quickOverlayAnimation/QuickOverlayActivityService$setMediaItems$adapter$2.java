package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import in.swiggy.dls.im.componentkit.items.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class QuickOverlayActivityService$setMediaItems$adapter$2 extends FunctionReferenceImpl implements Function1<z, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        z zVar = (z) obj;
        ((g) this.receiver).b.a4 = zVar;
        if (zVar != null) {
            zVar.d();
        }
        return Unit.f87273a;
    }
}
