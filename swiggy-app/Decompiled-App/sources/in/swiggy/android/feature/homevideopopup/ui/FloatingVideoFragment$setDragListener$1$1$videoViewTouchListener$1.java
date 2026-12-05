package in.swiggy.android.feature.homevideopopup.ui;

import com.google.android.exoplayer2.e0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FloatingVideoFragment$setDragListener$1$1$videoViewTouchListener$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = !((Boolean) obj).booleanValue();
        e0 e0Var = ((in.swiggy.android.feature.homevideopopup.gesture.a) this.receiver).f49135a.f49131c;
        if (e0Var != null) {
            e0Var.v(z);
            return Unit.f87273a;
        }
        Intrinsics.l("player");
        throw null;
    }
}
