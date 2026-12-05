package in.swiggy.android.commonsui.rv;

import android.view.ViewGroup;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.rv.ThreadSafeCustomRecyclerViewPool", f = "ThreadSafeCustomRecyclerViewPool.kt", l = {176, 178}, m = "inflateLayoutBatch", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ThreadSafeCustomRecyclerViewPool$inflateLayoutBatch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32324a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commonsui.inflater.c f32328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewGroup f32329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BusinessLine f32330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f32331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f32333k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f32334l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadSafeCustomRecyclerViewPool$inflateLayoutBatch$1(g gVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f32333k = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f32332j = obj;
        this.f32334l |= Integer.MIN_VALUE;
        return g.b(this.f32333k, 0, 0, null, null, null, false, this);
    }
}
