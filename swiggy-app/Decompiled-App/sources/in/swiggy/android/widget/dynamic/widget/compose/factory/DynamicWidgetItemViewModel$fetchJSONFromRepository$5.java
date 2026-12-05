package in.swiggy.android.widget.dynamic.widget.compose.factory;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.k;
import kotlin.l;
import okhttp3.ResponseBody;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$fetchJSONFromRepository$5", f = "DynamicWidgetItemViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\r\u0010\u0002\u001a\t\u0018\u00010\u0003¢\u0006\u0002\b\u0004H\n"}, d2 = {"<anonymous>", "", "responseBody", "Lokhttp3/ResponseBody;", "Lkotlin/jvm/internal/EnhancedNullability;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DynamicWidgetItemViewModel$fetchJSONFromRepository$5 extends SuspendLambda implements Function2<ResponseBody, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f71164a;
    public final /* synthetic */ Ref$ObjectRef b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetItemViewModel$fetchJSONFromRepository$5(Ref$ObjectRef ref$ObjectRef, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DynamicWidgetItemViewModel$fetchJSONFromRepository$5 dynamicWidgetItemViewModel$fetchJSONFromRepository$5 = new DynamicWidgetItemViewModel$fetchJSONFromRepository$5(this.b, dVar);
        dynamicWidgetItemViewModel$fetchJSONFromRepository$5.f71164a = obj;
        return dynamicWidgetItemViewModel$fetchJSONFromRepository$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetItemViewModel$fetchJSONFromRepository$5) create((ResponseBody) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Result result;
        ResponseBody responseBody = (ResponseBody) this.f71164a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        String strString = responseBody != null ? responseBody.string() : null;
        if (strString != null) {
            result = new Result(strString);
        } else {
            k kVar = Result.b;
            result = new Result(new Result.Failure(new IllegalStateException("Empty response body")));
        }
        this.b.f87429a = result;
        return Unit.f87273a;
    }
}
