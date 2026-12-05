package in.swiggy.android.tejas;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1", f = "ResponseTransformerManager.kt", l = {36}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/flow/h;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
public final class ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {
    final /* synthetic */ kotlinx.coroutines.flow.g $this_transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1(kotlinx.coroutines.flow.g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.$this_transform = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1 responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1 = new ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1(this.$this_transform, dVar);
        responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1.L$0 = obj;
        return responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.L$0;
            kotlinx.coroutines.flow.g gVar = this.$this_transform;
            n nVar = new n(hVar);
            this.L$0 = null;
            this.label = 1;
            if (gVar.collect(nVar, this) == coroutineSingletons) {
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
