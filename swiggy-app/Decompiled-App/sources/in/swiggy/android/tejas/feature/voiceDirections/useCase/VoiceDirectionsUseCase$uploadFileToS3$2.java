package in.swiggy.android.tejas.feature.voiceDirections.useCase;

import defpackage.e;
import in.swiggy.android.tejas.feature.voiceDirections.repository.b;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.feature.voiceDirections.useCase.VoiceDirectionsUseCase$uploadFileToS3$2", f = "VoiceDirectionsUseCase.kt", l = {58, 57, SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lretrofit2/Response;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class VoiceDirectionsUseCase$uploadFileToS3$2 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ MultipartBody.Part $file;
    final /* synthetic */ in.swiggy.android.tejas.feature.voiceDirections.model.d $s3FileData;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceDirectionsUseCase$uploadFileToS3$2(a aVar, in.swiggy.android.tejas.feature.voiceDirections.model.d dVar, MultipartBody.Part part, d dVar2) {
        super(2, dVar2);
        this.this$0 = aVar;
        this.$s3FileData = dVar;
        this.$file = part;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        VoiceDirectionsUseCase$uploadFileToS3$2 voiceDirectionsUseCase$uploadFileToS3$2 = new VoiceDirectionsUseCase$uploadFileToS3$2(this.this$0, this.$s3FileData, this.$file, dVar);
        voiceDirectionsUseCase$uploadFileToS3$2.L$0 = obj;
        return voiceDirectionsUseCase$uploadFileToS3$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoiceDirectionsUseCase$uploadFileToS3$2) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (r2.emit(r9, r8) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        if (r0.emit(r9, r8) == r1) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        h hVar;
        h hVar2 = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    hVar = (h) this.L$1;
                    l.b(obj);
                } else if (i2 == 2) {
                    l.b(obj);
                } else {
                    if (i2 != 3) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
            l.b(obj);
            in.swiggy.android.tejas.feature.voiceDirections.repository.a aVar = this.this$0.voiceDirectionsRepository;
            in.swiggy.android.tejas.feature.voiceDirections.model.d dVar = this.$s3FileData;
            MultipartBody.Part part = this.$file;
            this.L$0 = hVar2;
            this.L$1 = hVar2;
            this.label = 1;
            obj = ((b) aVar).d(dVar, part, this);
            if (obj != coroutineSingletons) {
                hVar = hVar2;
            }
            return coroutineSingletons;
            this.L$0 = hVar2;
            this.L$1 = null;
            this.label = 2;
        } catch (Exception unused) {
            Response responseError = Response.error(r.ERROR_CODE_UNAUTHENTICATED_INVALID_TOKEN, ResponseBody.Companion.create$default(ResponseBody.INSTANCE, "", (MediaType) null, 1, (Object) null));
            responseError.getClass();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 3;
        }
    }
}
