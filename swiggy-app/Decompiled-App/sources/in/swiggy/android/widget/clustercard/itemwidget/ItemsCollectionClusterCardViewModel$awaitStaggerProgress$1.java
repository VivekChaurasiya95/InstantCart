package in.swiggy.android.widget.clustercard.itemwidget;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemsCollectionClusterCardViewModel", f = "ItemsCollectionClusterCardViewModel.kt", l = {1165}, m = "awaitStaggerProgress", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ItemsCollectionClusterCardViewModel$awaitStaggerProgress$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f69336a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f69337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f69338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f69339e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemsCollectionClusterCardViewModel$awaitStaggerProgress$1(z zVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f69338d = zVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f69337c = obj;
        this.f69339e |= Integer.MIN_VALUE;
        return z.F0(this.f69338d, 0L, this);
    }
}
