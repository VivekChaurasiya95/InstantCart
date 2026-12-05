package in.swiggy.android.widget.list.paging;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.list.paging.WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1", f = "WidgetLazyItems.kt", l = {98, 99, 116, 118, 125}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74621a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f74622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f74623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1(l lVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f74623d = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f74622c = obj;
        this.f74624e |= Integer.MIN_VALUE;
        return this.f74623d.emit(null, this);
    }
}
