package in.swiggy.android.mxn.feature.stackedwidget.lazyload;

import in.swiggy.android.mxn.feature.stackedwidget.g;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.stackedwidget.lazyload.StackedContainerOnDemandUseCase", f = "StackedContainerOnDemandUseCase.kt", l = {65, 66}, m = "triggerItemCollection", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class StackedContainerOnDemandUseCase$triggerItemCollection$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f59188a;
    public g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f59189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f59190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59191e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedContainerOnDemandUseCase$triggerItemCollection$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f59190d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f59189c = obj;
        this.f59191e |= Integer.MIN_VALUE;
        return this.f59190d.c(null, null, this);
    }
}
