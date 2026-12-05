package in.swiggy.android.widget.clustercard;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.ClusterCardContainerViewModel", f = "ClusterCardContainerViewModel.kt", l = {961, 964}, m = "fetchClusterCards", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ClusterCardContainerViewModel$fetchClusterCards$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f69235a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f69236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f69237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f69238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f69239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f69240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f69241h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterCardContainerViewModel$fetchClusterCards$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f69240g = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f69239f = obj;
        this.f69241h |= Integer.MIN_VALUE;
        return this.f69240g.P0(null, this);
    }
}
