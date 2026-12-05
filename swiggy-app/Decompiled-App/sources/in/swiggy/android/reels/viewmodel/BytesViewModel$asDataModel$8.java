package in.swiggy.android.reels.viewmodel;

import in.swiggy.android.reels.model.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BytesViewModel$asDataModel$8 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        b bVar = (b) this.receiver;
        if (Intrinsics.e(bVar.f59120f, Boolean.TRUE)) {
            bVar.s.R3(new h(iIntValue));
        }
        return Unit.f87273a;
    }
}
