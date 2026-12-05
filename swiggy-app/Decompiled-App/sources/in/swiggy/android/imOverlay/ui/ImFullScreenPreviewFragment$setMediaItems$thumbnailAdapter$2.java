package in.swiggy.android.imOverlay.ui;

import in.swiggy.dls.im.componentkit.items.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ImFullScreenPreviewFragment$setMediaItems$thumbnailAdapter$2 extends FunctionReferenceImpl implements Function1<z, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        z zVar = (z) obj;
        ImFullScreenPreviewFragment imFullScreenPreviewFragment = (ImFullScreenPreviewFragment) this.receiver;
        imFullScreenPreviewFragment.S = zVar;
        if (zVar != null) {
            zVar.d();
        }
        Function2 function2 = imFullScreenPreviewFragment.u1().f54266h;
        if (function2 != null) {
            function2.invoke(zVar, Boolean.TRUE);
        }
        return Unit.f87273a;
    }
}
