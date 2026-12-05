package in.swiggy.android.widget.clustercard;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.ClusterCardContainerViewModel", f = "ClusterCardContainerViewModel.kt", l = {794, 797, 811, 822}, m = "fetchSingleCard", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ClusterCardContainerViewModel$fetchSingleCard$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69252a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f69253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f69254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterCardContainerViewModel$fetchSingleCard$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f69253c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f69254d |= Integer.MIN_VALUE;
        return i.I0(this.f69253c, 0, null, this);
    }
}
