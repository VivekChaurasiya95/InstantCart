package in.swiggy.android.tejas;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements kotlinx.coroutines.flow.h {
    final /* synthetic */ kotlinx.coroutines.flow.h $$this$flow;

    public n(kotlinx.coroutines.flow.h hVar) {
        this.$$this$flow = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1 responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1;
        if (dVar instanceof ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1) {
            responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1 = (ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1) dVar;
            int i2 = responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1.label = i2 - Integer.MIN_VALUE;
            } else {
                responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1 = new ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1(this, dVar);
            }
        } else {
            responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1 = new ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1(this, dVar);
        }
        Object obj2 = responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1.label;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            kotlinx.coroutines.flow.h hVar = this.$$this$flow;
            f fVar = (f) obj;
            fVar.getClass();
            responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1.L$0 = null;
            responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1.L$1 = null;
            responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1.L$2 = null;
            responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1.L$3 = null;
            responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1.I$0 = 0;
            responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1.label = 1;
            if (hVar.emit((g) fVar, responseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1$1$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj2);
        }
        return Unit.f87273a;
    }
}
