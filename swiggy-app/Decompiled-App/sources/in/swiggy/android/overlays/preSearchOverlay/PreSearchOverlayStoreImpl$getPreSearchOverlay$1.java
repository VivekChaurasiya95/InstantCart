package in.swiggy.android.overlays.preSearchOverlay;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlays.preSearchOverlay.PreSearchOverlayStoreImpl", f = "PreSearchOverlayStoreImpl.kt", l = {38}, m = "getPreSearchOverlay", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PreSearchOverlayStoreImpl$getPreSearchOverlay$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61436a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61437c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreSearchOverlayStoreImpl$getPreSearchOverlay$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61436a = obj;
        this.f61437c |= Integer.MIN_VALUE;
        this.b.a(this);
        return null;
    }
}
