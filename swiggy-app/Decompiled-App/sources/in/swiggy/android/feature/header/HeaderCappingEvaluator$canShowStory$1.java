package in.swiggy.android.feature.header;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.header.HeaderCappingEvaluator", f = "HeaderCappingEvaluator.kt", l = {61}, m = "canShowStory", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HeaderCappingEvaluator$canShowStory$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48875a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48876c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderCappingEvaluator$canShowStory$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48875a = obj;
        this.f48876c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
