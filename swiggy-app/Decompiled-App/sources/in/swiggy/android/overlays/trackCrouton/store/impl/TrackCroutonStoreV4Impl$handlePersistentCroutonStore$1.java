package in.swiggy.android.overlays.trackCrouton.store.impl;

import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.overlays.trackCrouton.store.impl.TrackCroutonStoreV4Impl", f = "TrackCroutonStoreV4Impl.kt", l = {157}, m = "handlePersistentCroutonStore", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackCroutonStoreV4Impl$handlePersistentCroutonStore$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CroutonSource f61527a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f61528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackCroutonStoreV4Impl$handlePersistentCroutonStore$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61528c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f61529d |= Integer.MIN_VALUE;
        return b.d(this.f61528c, null, this);
    }
}
