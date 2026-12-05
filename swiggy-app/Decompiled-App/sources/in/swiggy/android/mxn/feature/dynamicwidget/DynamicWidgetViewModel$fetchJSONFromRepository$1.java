package in.swiggy.android.mxn.feature.dynamicwidget;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel", f = "DynamicWidgetViewModel.kt", l = {257}, m = "fetchJSONFromRepository-gIAlu-s", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DynamicWidgetViewModel$fetchJSONFromRepository$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f58747a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f58748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58749d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetViewModel$fetchJSONFromRepository$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f58748c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f58749d |= Integer.MIN_VALUE;
        Object objS3 = this.f58748c.S3(null, this);
        return objS3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objS3 : new Result(objS3);
    }
}
