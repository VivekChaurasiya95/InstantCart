package in.swiggy.android.tejas;

import in.swiggy.android.tejas.commons.cache.CacheEvaluateResponseInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.ResponseTransformerManager$buildResponse$$inlined$transform$1", f = "ResponseTransformerManager.kt", l = {36}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/flow/h;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
public final class ResponseTransformerManager$buildResponse$$inlined$transform$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {
    final /* synthetic */ CacheEvaluateResponseInfo $enableResponseInfo$inlined;
    final /* synthetic */ in.swiggy.android.tejas.api.c $errorChecker$inlined;
    final /* synthetic */ in.swiggy.android.tejas.coroutineUtils.b $errorTransformer$inlined;
    final /* synthetic */ boolean $isSwiggyApi$inlined;
    final /* synthetic */ in.swiggy.android.tejas.coroutineUtils.d $modelTransformer$inlined;
    final /* synthetic */ kotlinx.coroutines.flow.g $this_transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseTransformerManager$buildResponse$$inlined$transform$1(kotlinx.coroutines.flow.g gVar, kotlin.coroutines.d dVar, CacheEvaluateResponseInfo cacheEvaluateResponseInfo, boolean z, in.swiggy.android.tejas.coroutineUtils.b bVar, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.tejas.coroutineUtils.d dVar2) {
        super(2, dVar);
        this.$this_transform = gVar;
        this.$enableResponseInfo$inlined = cacheEvaluateResponseInfo;
        this.$isSwiggyApi$inlined = z;
        this.$errorTransformer$inlined = bVar;
        this.$errorChecker$inlined = cVar;
        this.$modelTransformer$inlined = dVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ResponseTransformerManager$buildResponse$$inlined$transform$1 responseTransformerManager$buildResponse$$inlined$transform$1 = new ResponseTransformerManager$buildResponse$$inlined$transform$1(this.$this_transform, dVar, this.$enableResponseInfo$inlined, this.$isSwiggyApi$inlined, this.$errorTransformer$inlined, this.$errorChecker$inlined, this.$modelTransformer$inlined);
        responseTransformerManager$buildResponse$$inlined$transform$1.L$0 = obj;
        return responseTransformerManager$buildResponse$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ResponseTransformerManager$buildResponse$$inlined$transform$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.L$0;
            kotlinx.coroutines.flow.g gVar = this.$this_transform;
            i iVar = new i(hVar, this.$enableResponseInfo$inlined, this.$isSwiggyApi$inlined, this.$errorTransformer$inlined, this.$errorChecker$inlined, this.$modelTransformer$inlined);
            this.L$0 = null;
            this.label = 1;
            if (gVar.collect(iVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
