package in.swiggy.android.widget.list.paging;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.list.paging.WidgetPager", f = "WidgetPager.kt", l = {261, 274}, m = "loadItems", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class WidgetPager$loadItems$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f74633a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f74634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74635d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetPager$loadItems$1(c0 c0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f74634c = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f74635d |= Integer.MIN_VALUE;
        return c0.a(this.f74634c, null, this);
    }
}
