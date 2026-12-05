package in.swiggy.android.reels.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BytesViewModel$asDataModel$7 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        b bVar = (b) this.receiver;
        in.swiggy.android.tejas.commons.feature.reels.a aVar = (in.swiggy.android.tejas.commons.feature.reels.a) CollectionsKt.W(iIntValue, bVar.f62513i.getData().h());
        bVar.x = aVar;
        if (aVar != null) {
            bVar.w.add(aVar);
        }
        return Unit.f87273a;
    }
}
