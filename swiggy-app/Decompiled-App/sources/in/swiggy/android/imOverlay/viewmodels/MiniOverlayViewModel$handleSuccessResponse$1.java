package in.swiggy.android.imOverlay.viewmodels;

import in.swiggy.android.tejas.feature.listing.l;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.viewmodels.MiniOverlayViewModel", f = "MiniOverlayViewModel.kt", l = {407}, m = "handleSuccessResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MiniOverlayViewModel$handleSuccessResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f52702a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f52703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52704d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniOverlayViewModel$handleSuccessResponse$1(g gVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f52703c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f52704d |= Integer.MIN_VALUE;
        return g.R3(this.f52703c, null, false, false, this);
    }
}
