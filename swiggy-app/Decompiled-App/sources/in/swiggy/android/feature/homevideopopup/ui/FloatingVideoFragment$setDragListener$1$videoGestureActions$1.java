package in.swiggy.android.feature.homevideopopup.ui;

import in.swiggy.android.feature.homevideopopup.model.VideoEndReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FloatingVideoFragment$setDragListener$1$videoGestureActions$1 extends FunctionReferenceImpl implements Function2<Boolean, VideoEndReason, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        VideoEndReason videoEndReason = (VideoEndReason) obj2;
        videoEndReason.getClass();
        ((FloatingVideoFragment) this.receiver).z1(zBooleanValue, videoEndReason);
        return Unit.f87273a;
    }
}
