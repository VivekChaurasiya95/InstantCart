package in.swiggy.android.widget.dynamic.widget.compose.factory;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel", f = "DynamicWidgetItemViewModel.kt", l = {269}, m = "fetchJSONFromRepository-gIAlu-s", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DynamicWidgetItemViewModel$fetchJSONFromRepository$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f71160a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f71161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f71162d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetItemViewModel$fetchJSONFromRepository$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f71161c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f71162d |= Integer.MIN_VALUE;
        Object objA = this.f71161c.a(null, this);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : new Result(objA);
    }
}
