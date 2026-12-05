package in.swiggy.android.overlays.trackCrouton.store.impl;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.overlays.trackCrouton.store.impl.TrackCroutonStoreV4Impl", f = "TrackCroutonStoreV4Impl.kt", l = {143}, m = "initLocalPolling", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackCroutonStoreV4Impl$initLocalPolling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61536a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61537c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackCroutonStoreV4Impl$initLocalPolling$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61536a = obj;
        this.f61537c |= Integer.MIN_VALUE;
        return this.b.i(this);
    }
}
