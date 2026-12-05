package in.swiggy.android.widget.list.paging;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.list.paging.WidgetPager", f = "WidgetPager.kt", l = {302}, m = "handleSuccessResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class WidgetPager$handleSuccessResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f74627a;
    public u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f74628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f74629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74630e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetPager$handleSuccessResponse$1(c0 c0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f74629d = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f74628c = obj;
        this.f74630e |= Integer.MIN_VALUE;
        return this.f74629d.f(null, null, this);
    }
}
