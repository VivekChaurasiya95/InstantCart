package in.swiggy.android.tejas;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements kotlinx.coroutines.flow.h {
    final /* synthetic */ kotlinx.coroutines.flow.h $$this$flow;
    final /* synthetic */ in.swiggy.android.tejas.api.c $errorChecker$inlined;
    final /* synthetic */ in.swiggy.android.tejas.coroutineUtils.b $errorTransformer$inlined;
    final /* synthetic */ boolean $isSwiggyApi$inlined;
    final /* synthetic */ in.swiggy.android.tejas.coroutineUtils.d $modelTransformer$inlined;

    public l(kotlinx.coroutines.flow.h hVar, boolean z, in.swiggy.android.tejas.coroutineUtils.b bVar, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.tejas.coroutineUtils.d dVar) {
        this.$isSwiggyApi$inlined = z;
        this.$errorTransformer$inlined = bVar;
        this.$errorChecker$inlined = cVar;
        this.$modelTransformer$inlined = dVar;
        this.$$this$flow = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b7, code lost:
    
        if (r12.emit(r10, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0104, code lost:
    
        if (kotlinx.coroutines.flow.i.j(r12, r10, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0126, code lost:
    
        if (kotlinx.coroutines.flow.i.j(r12, r10, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0159, code lost:
    
        if (r12.emit(r10, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x018a, code lost:
    
        if (r12.emit(r10, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01af, code lost:
    
        if (r12.emit(r10, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01d5, code lost:
    
        if (r12.emit(r10, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01d7, code lost:
    
        return r1;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ResponseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1 responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1;
        if (dVar instanceof ResponseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1) {
            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1 = (ResponseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1) dVar;
            int i2 = responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.label = i2 - Integer.MIN_VALUE;
            } else {
                responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1 = new ResponseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1(this, dVar);
            }
        } else {
            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1 = new ResponseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1(this, dVar);
        }
        Object obj2 = responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.label) {
            case 0:
                kotlin.l.b(obj2);
                kotlinx.coroutines.flow.h hVar = this.$$this$flow;
                Response response = (Response) obj;
                Object objBody = response.body();
                int iCode = response.code();
                if (this.$isSwiggyApi$inlined && (response.code() == 408 || response.code() == 422 || response.code() == 429 || response.code() == 502 || response.code() == 504 || response.code() == 503)) {
                    g gVar = new g(new in.swiggy.android.tejas.commons.error.g(3, new Integer(response.code()), null, null), new Integer(response.code()), null, 22);
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$0 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$1 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$2 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$3 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$4 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$5 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$0 = 0;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$1 = iCode;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.label = 1;
                } else if (objBody != null && response.isSuccessful()) {
                    if (this.$errorTransformer$inlined != null) {
                        in.swiggy.android.tejas.api.c cVar = this.$errorChecker$inlined;
                        if (Intrinsics.e(cVar != null ? Boolean.valueOf(cVar.shouldCheckForErrors(objBody)) : null, Boolean.TRUE)) {
                            kotlinx.coroutines.flow.f0 f0Var = new kotlinx.coroutines.flow.f0(new ResponseTransformerManager$buildResponseForInAppUpi$lambda$0$$inlined$transform$1(this.$errorTransformer$inlined.b(objBody), null));
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$0 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$1 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$2 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$3 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$4 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$5 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$0 = 0;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$1 = iCode;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.label = 2;
                        }
                    }
                    in.swiggy.android.tejas.coroutineUtils.d dVar2 = this.$modelTransformer$inlined;
                    if (dVar2 != null) {
                        kotlinx.coroutines.flow.g gVarB = dVar2.b(objBody);
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$0 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$1 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$2 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$3 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$4 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$5 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$0 = 0;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$1 = iCode;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.label = 3;
                    } else if (!(objBody instanceof in.swiggy.android.tejas.commons.api.models.a)) {
                        h hVarB = f.a.b(f.Companion, objBody, new Integer(iCode), 2);
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$0 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$1 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$2 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$3 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$4 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$5 = null;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$0 = 0;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$1 = iCode;
                        responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.label = 6;
                    } else {
                        in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) objBody;
                        if (!bVar.h()) {
                            g gVarA = f.a.a(f.Companion, new in.swiggy.android.tejas.commons.error.r(1, bVar.getStatusMessage(), null), objBody, new Integer(iCode), 18);
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$0 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$1 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$2 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$3 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$4 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$5 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$0 = 0;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$1 = iCode;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.label = 5;
                        } else {
                            h hVarB2 = f.a.b(f.Companion, objBody, new Integer(iCode), 2);
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$0 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$1 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$2 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$3 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$4 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$5 = null;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$0 = 0;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$1 = iCode;
                            responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.label = 4;
                        }
                    }
                } else {
                    g gVarA2 = r.a(r.INSTANCE, response, objBody, response.errorBody(), 8);
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$0 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$1 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$2 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$3 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$4 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.L$5 = null;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$0 = 0;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.I$1 = iCode;
                    responseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1$1$1.label = 7;
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                kotlin.l.b(obj2);
                break;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
        return Unit.f87273a;
    }
}
