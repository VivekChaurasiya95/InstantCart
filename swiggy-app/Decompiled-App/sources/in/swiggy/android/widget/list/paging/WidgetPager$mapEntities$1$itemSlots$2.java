package in.swiggy.android.widget.list.paging;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class WidgetPager$mapEntities$1$itemSlots$2 extends FunctionReferenceImpl implements Function0<String> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        c0 c0Var = (c0) this.receiver;
        long j2 = c0Var.p;
        c0Var.p = 1 + j2;
        return androidx.camera.camera2.internal.l.k(j2, "host-slot-");
    }
}
