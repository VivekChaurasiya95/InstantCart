package in.swiggy.android.tejas;

import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.tejas.commons.cache.CacheEvaluateResponseInfo;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class i implements kotlinx.coroutines.flow.h {
    final /* synthetic */ kotlinx.coroutines.flow.h $$this$flow;
    final /* synthetic */ CacheEvaluateResponseInfo $enableResponseInfo$inlined;
    final /* synthetic */ in.swiggy.android.tejas.api.c $errorChecker$inlined;
    final /* synthetic */ in.swiggy.android.tejas.coroutineUtils.b $errorTransformer$inlined;
    final /* synthetic */ boolean $isSwiggyApi$inlined;
    final /* synthetic */ in.swiggy.android.tejas.coroutineUtils.d $modelTransformer$inlined;

    public i(kotlinx.coroutines.flow.h hVar, CacheEvaluateResponseInfo cacheEvaluateResponseInfo, boolean z, in.swiggy.android.tejas.coroutineUtils.b bVar, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.tejas.coroutineUtils.d dVar) {
        this.$enableResponseInfo$inlined = cacheEvaluateResponseInfo;
        this.$isSwiggyApi$inlined = z;
        this.$errorTransformer$inlined = bVar;
        this.$errorChecker$inlined = cVar;
        this.$modelTransformer$inlined = dVar;
        this.$$this$flow = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bd, code lost:
    
        if (r14.emit(r12, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f7, code lost:
    
        if (r14.emit(r12, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0143, code lost:
    
        if (kotlinx.coroutines.flow.i.j(r14, r12, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0166, code lost:
    
        if (kotlinx.coroutines.flow.i.j(r14, r12, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0199, code lost:
    
        if (r14.emit(r12, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01ca, code lost:
    
        if (r14.emit(r12, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01ef, code lost:
    
        if (r14.emit(r12, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0214, code lost:
    
        if (r14.emit(r12, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0216, code lost:
    
        return r1;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ResponseTransformerManager$buildResponse$$inlined$transform$1$1$1 responseTransformerManager$buildResponse$$inlined$transform$1$1$1;
        if (dVar instanceof ResponseTransformerManager$buildResponse$$inlined$transform$1$1$1) {
            responseTransformerManager$buildResponse$$inlined$transform$1$1$1 = (ResponseTransformerManager$buildResponse$$inlined$transform$1$1$1) dVar;
            int i2 = responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label = i2 - Integer.MIN_VALUE;
            } else {
                responseTransformerManager$buildResponse$$inlined$transform$1$1$1 = new ResponseTransformerManager$buildResponse$$inlined$transform$1$1$1(this, dVar);
            }
        } else {
            responseTransformerManager$buildResponse$$inlined$transform$1$1$1 = new ResponseTransformerManager$buildResponse$$inlined$transform$1$1$1(this, dVar);
        }
        Object obj2 = responseTransformerManager$buildResponse$$inlined$transform$1$1$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label) {
            case 0:
                kotlin.l.b(obj2);
                kotlinx.coroutines.flow.h hVar = this.$$this$flow;
                Response response = (Response) obj;
                Object objBody = response.body();
                int iCode = response.code();
                CacheEvaluateResponseInfo cacheEvaluateResponseInfo = this.$enableResponseInfo$inlined;
                if (cacheEvaluateResponseInfo != null && cacheEvaluateResponseInfo.getEnableCaching() && this.$enableResponseInfo$inlined.getPerformRemoteCaching() && (objBody instanceof EvaluatePageResponse)) {
                    this.$enableResponseInfo$inlined.d(((EvaluatePageResponse) objBody).encodeByteString().t());
                }
                if (this.$isSwiggyApi$inlined && (response.code() == 503 || response.code() == 403)) {
                    g gVar = new g(new in.swiggy.android.tejas.commons.error.g(3, new Integer(response.code()), null, null), new Integer(response.code()), null, 22);
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$0 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$1 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$2 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$3 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$4 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$5 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$0 = 0;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$1 = iCode;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label = 1;
                } else if (this.$isSwiggyApi$inlined && response.code() == 429) {
                    g gVar2 = new g(new in.swiggy.android.tejas.commons.error.o(), new Integer(response.code()), null, 22);
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$0 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$1 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$2 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$3 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$4 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$5 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$0 = 0;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$1 = iCode;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label = 2;
                } else if (objBody != null && response.isSuccessful()) {
                    if (this.$errorTransformer$inlined != null) {
                        in.swiggy.android.tejas.api.c cVar = this.$errorChecker$inlined;
                        if (Intrinsics.e(cVar != null ? Boolean.valueOf(cVar.shouldCheckForErrors(objBody)) : null, Boolean.TRUE)) {
                            kotlinx.coroutines.flow.f0 f0Var = new kotlinx.coroutines.flow.f0(new ResponseTransformerManager$buildResponse$lambda$2$$inlined$transform$1(this.$errorTransformer$inlined.b(objBody), null));
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$0 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$1 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$2 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$3 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$4 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$5 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$0 = 0;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$1 = iCode;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label = 3;
                        }
                    }
                    in.swiggy.android.tejas.coroutineUtils.d dVar2 = this.$modelTransformer$inlined;
                    if (dVar2 != null) {
                        kotlinx.coroutines.flow.g gVarB = dVar2.b(objBody);
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$0 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$1 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$2 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$3 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$4 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$5 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$0 = 0;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$1 = iCode;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label = 4;
                    } else if (!(objBody instanceof in.swiggy.android.tejas.commons.api.models.a)) {
                        h hVarB = f.a.b(f.Companion, objBody, new Integer(iCode), 2);
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$0 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$1 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$2 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$3 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$4 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$5 = null;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$0 = 0;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$1 = iCode;
                        responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label = 7;
                    } else {
                        in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) objBody;
                        if (!bVar.h()) {
                            g gVarA = f.a.a(f.Companion, new in.swiggy.android.tejas.commons.error.r(1, bVar.getStatusMessage(), null), objBody, new Integer(iCode), 18);
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$0 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$1 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$2 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$3 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$4 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$5 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$0 = 0;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$1 = iCode;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label = 6;
                        } else {
                            h hVarB2 = f.a.b(f.Companion, objBody, new Integer(iCode), 2);
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$0 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$1 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$2 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$3 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$4 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$5 = null;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$0 = 0;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$1 = iCode;
                            responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label = 5;
                        }
                    }
                } else {
                    g gVarA2 = r.a(r.INSTANCE, response, objBody, response.errorBody(), 8);
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$0 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$1 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$2 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$3 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$4 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.L$5 = null;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$0 = 0;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.I$1 = iCode;
                    responseTransformerManager$buildResponse$$inlined$transform$1$1$1.label = 8;
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                kotlin.l.b(obj2);
                break;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
        return Unit.f87273a;
    }
}
