package in.swiggy.android.tejas;

import in.swiggy.android.dagger.j4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.ResponseTransformerManager$buildResponseForInAppUpi$2", f = "ResponseTransformerManager.kt", l = {171, 172}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "M", "Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class ResponseTransformerManager$buildResponseForInAppUpi$2 extends SuspendLambda implements kotlin.jvm.functions.c {
    final /* synthetic */ in.swiggy.android.tejas.coroutineUtils.c $exceptionTransformer;
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseTransformerManager$buildResponseForInAppUpi$2(in.swiggy.android.tejas.coroutineUtils.c cVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.$exceptionTransformer = cVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ResponseTransformerManager$buildResponseForInAppUpi$2 responseTransformerManager$buildResponseForInAppUpi$2 = new ResponseTransformerManager$buildResponseForInAppUpi$2(this.$exceptionTransformer, (kotlin.coroutines.d) obj3);
        responseTransformerManager$buildResponseForInAppUpi$2.L$0 = (kotlinx.coroutines.flow.h) obj;
        responseTransformerManager$buildResponseForInAppUpi$2.L$1 = (Throwable) obj2;
        return responseTransformerManager$buildResponseForInAppUpi$2.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        if (r8.collect(r3, r7) == r2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r0.emit(r8, r7) == r2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        return r2;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.L$0;
        Throwable th = (Throwable) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
            } else if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        } else {
            kotlin.l.b(obj);
            in.swiggy.android.tejas.coroutineUtils.c cVar = this.$exceptionTransformer;
            if (cVar != null) {
                kotlinx.coroutines.flow.g gVarB = cVar.b(th);
                m mVar = new m(hVar);
                this.L$0 = hVar;
                this.L$1 = th;
                this.L$2 = null;
                this.I$0 = 0;
                this.label = 1;
            } else {
                String message = th.getMessage();
                if (message == null) {
                    message = j4.l(e.MESSAGE_HTTP_EXCEPTION, th);
                }
                g gVar = new g(new in.swiggy.android.tejas.commons.error.r(message, th), null, null, 30);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
            }
        }
        return Unit.f87273a;
    }
}
