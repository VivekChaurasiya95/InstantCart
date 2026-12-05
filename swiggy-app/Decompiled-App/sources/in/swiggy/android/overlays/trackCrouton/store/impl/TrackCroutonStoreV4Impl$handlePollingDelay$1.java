package in.swiggy.android.overlays.trackCrouton.store.impl;

import in.swiggy.android.overlays.network.h;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.overlays.trackCrouton.store.impl.TrackCroutonStoreV4Impl", f = "TrackCroutonStoreV4Impl.kt", l = {74, 78}, m = "handlePollingDelay", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackCroutonStoreV4Impl$handlePollingDelay$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f61530a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CroutonSource f61531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f61532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f61533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f61534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61535g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackCroutonStoreV4Impl$handlePollingDelay$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61534f = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61533e = obj;
        this.f61535g |= Integer.MIN_VALUE;
        return b.e(this.f61534f, null, this);
    }
}
