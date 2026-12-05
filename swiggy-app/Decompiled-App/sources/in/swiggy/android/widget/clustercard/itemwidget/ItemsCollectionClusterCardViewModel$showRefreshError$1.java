package in.swiggy.android.widget.clustercard.itemwidget;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ItemsCollectionClusterCardViewModel$showRefreshError$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m314invoke() {
        z zVar = (z) this.receiver;
        if (zVar.n2 != ItemsCollectionClusterCardViewModel$CardRefreshState.ERROR) {
            return;
        }
        zVar.n2 = ItemsCollectionClusterCardViewModel$CardRefreshState.READY;
        zVar.u1();
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m314invoke();
        return Unit.f87273a;
    }
}
