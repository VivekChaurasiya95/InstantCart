package in.swiggy.android.overlays.impl;

import in.swiggy.android.overlays.network.k;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.overlays.impl.OverlayAPIStoreImpl", f = "OverlayAPIStoreImpl.kt", l = {177}, m = "updateOverlays", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OverlayAPIStoreImpl$updateOverlays$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f61421a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f61422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61423d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayAPIStoreImpl$updateOverlays$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61422c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f61423d |= Integer.MIN_VALUE;
        return this.f61422c.e(null, this);
    }
}
