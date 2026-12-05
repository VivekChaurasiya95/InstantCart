package in.swiggy.android.compose.search.suggestion;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.suggestion.VoiceSearchQueryClassifier", f = "VoiceSearchQueryClassifier.kt", l = {30}, m = "isAiQuery", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoiceSearchQueryClassifier$isAiQuery$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37547a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37548c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceSearchQueryClassifier$isAiQuery$1(d0 d0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f37547a = obj;
        this.f37548c |= Integer.MIN_VALUE;
        return this.b.a(null, null, null, this);
    }
}
