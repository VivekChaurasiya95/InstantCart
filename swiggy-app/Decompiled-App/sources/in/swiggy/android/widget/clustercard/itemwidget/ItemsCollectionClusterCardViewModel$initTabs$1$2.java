package in.swiggy.android.widget.clustercard.itemwidget;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ItemsCollectionClusterCardViewModel$initTabs$1$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        z zVar = (z) this.receiver;
        if (zVar.p0 != iIntValue) {
            zVar.p0 = iIntValue;
            for (in.swiggy.android.mvvm.base.a aVar : zVar.P) {
                in.swiggy.android.widget.clustercard.itemwidget.tab.d dVar = aVar instanceof in.swiggy.android.widget.clustercard.itemwidget.tab.d ? (in.swiggy.android.widget.clustercard.itemwidget.tab.d) aVar : null;
                if (dVar != null) {
                    dVar.N(dVar.f69395a == iIntValue);
                }
            }
            zVar.a1();
            zVar.q1();
        }
        return Unit.f87273a;
    }
}
