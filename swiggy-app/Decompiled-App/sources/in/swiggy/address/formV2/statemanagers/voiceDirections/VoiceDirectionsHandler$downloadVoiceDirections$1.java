package in.swiggy.address.formV2.statemanagers.voiceDirections;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler", f = "VoiceDirectionsHandler.kt", l = {137, 156}, m = "downloadVoiceDirections", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoiceDirectionsHandler$downloadVoiceDirections$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f28088a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28089c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceDirectionsHandler$downloadVoiceDirections$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f28088a = obj;
        this.f28089c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
