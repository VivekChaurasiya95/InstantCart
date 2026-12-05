package in.swiggy.android.feature.header;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.header.HeaderWidgetStateMachine", f = "HeaderWidgetStateMachine.kt", l = {438}, m = "resolveInitialState", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HeaderWidgetStateMachine$resolveInitialState$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.header.model.d f48893a;
    public in.swiggy.android.tejas.feature.header.model.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f48894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f48895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48896e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderWidgetStateMachine$resolveInitialState$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f48895d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48894c = obj;
        this.f48896e |= Integer.MIN_VALUE;
        return this.f48895d.l(null, null, null, false, this);
    }
}
