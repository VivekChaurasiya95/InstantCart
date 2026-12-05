package in.swiggy.address.formV2.statemanagers.voiceDirections;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler", f = "VoiceDirectionsHandler.kt", l = {546}, m = "uploadVoiceDirection", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoiceDirectionsHandler$uploadVoiceDirection$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.voiceDirections.model.d f28110a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f28111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28112d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceDirectionsHandler$uploadVoiceDirection$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f28111c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f28112d |= Integer.MIN_VALUE;
        return this.f28111c.s(this);
    }
}
