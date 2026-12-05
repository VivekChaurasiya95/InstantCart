package in.swiggy.android.mxn.feature.dynamicwidget;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel$fetchJSONWithCacheManager$result$1", f = "DynamicWidgetViewModel.kt", l = {216}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "templateUrl"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DynamicWidgetViewModel$fetchJSONWithCacheManager$result$1 extends SuspendLambda implements Function2<String, kotlin.coroutines.d<? super Result<? extends String>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58759a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f58760c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetViewModel$fetchJSONWithCacheManager$result$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f58760c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DynamicWidgetViewModel$fetchJSONWithCacheManager$result$1 dynamicWidgetViewModel$fetchJSONWithCacheManager$result$1 = new DynamicWidgetViewModel$fetchJSONWithCacheManager$result$1(this.f58760c, dVar);
        dynamicWidgetViewModel$fetchJSONWithCacheManager$result$1.b = obj;
        return dynamicWidgetViewModel$fetchJSONWithCacheManager$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetViewModel$fetchJSONWithCacheManager$result$1) create((String) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objS3;
        String str = (String) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58759a;
        if (i2 == 0) {
            l.b(obj);
            this.b = null;
            this.f58759a = 1;
            objS3 = this.f58760c.S3(str, this);
            if (objS3 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            objS3 = ((Result) obj).f87264a;
        }
        return new Result(objS3);
    }
}
