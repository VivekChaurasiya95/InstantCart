package in.swiggy.address.formV2.statemanagers.voiceDirections;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler$special$$inlined$transform$1$1", f = "VoiceDirectionsHandler.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VoiceDirectionsHandler$special$$inlined$transform$1$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f28104a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.bureau.base.extensions.a f28105c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceDirectionsHandler$special$$inlined$transform$1$1$1(com.bureau.base.extensions.a aVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f28105c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f28104a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f28105c.emit(null, this);
    }
}
