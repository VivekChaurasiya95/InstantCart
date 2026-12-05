package in.swiggy.android.track.v4.viewmodels.immersiveads;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.immersiveads.TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2", f = "TrackAdPlaceholderWrapperViewModel.kt", l = {217}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67518a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.bureau.base.extensions.a f67519c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3$invokeSuspend$$inlined$filter$1$2$1(com.bureau.base.extensions.a aVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f67519c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f67518a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f67519c.emit(null, this);
    }
}
