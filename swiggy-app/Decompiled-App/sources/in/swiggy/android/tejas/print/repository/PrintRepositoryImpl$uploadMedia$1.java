package in.swiggy.android.tejas.print.repository;

import defpackage.e;
import defpackage.w;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.print.api.IS3UploadApi;
import in.swiggy.android.tejas.print.data.a0;
import in.swiggy.android.tejas.print.data.d0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import okhttp3.RequestBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.print.repository.PrintRepositoryImpl$uploadMedia$1", f = "PrintRepositoryImpl.kt", l = {29, 38, 40, 43}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/print/data/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class PrintRepositoryImpl$uploadMedia$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ a0 $uploadMediaRequest;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintRepositoryImpl$uploadMedia$1(b bVar, a0 a0Var, d dVar) {
        super(2, dVar);
        this.this$0 = bVar;
        this.$uploadMediaRequest = a0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        PrintRepositoryImpl$uploadMedia$1 printRepositoryImpl$uploadMedia$1 = new PrintRepositoryImpl$uploadMedia$1(this.this$0, this.$uploadMediaRequest, dVar);
        printRepositoryImpl$uploadMedia$1.L$0 = obj;
        return printRepositoryImpl$uploadMedia$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrintRepositoryImpl$uploadMedia$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e9, code lost:
    
        if (r8.emit(r0, r16) == r9) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objUploadMedia;
        h hVar = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    l.b(obj);
                    objUploadMedia = obj;
                } else if (i2 == 2 || i2 == 3) {
                    l.b(obj);
                } else {
                    if (i2 != 4) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
            l.b(obj);
            IS3UploadApi iS3UploadApi = this.this$0.s3UploadApi;
            String strF = this.$uploadMediaRequest.f();
            RequestBody requestBodyG = this.$uploadMediaRequest.g();
            if (requestBodyG == null) {
                throw new IllegalStateException("RequestBody is required for S3 upload");
            }
            String strB = this.$uploadMediaRequest.b();
            String strH = this.$uploadMediaRequest.h();
            Map mapD = this.$uploadMediaRequest.d();
            if (mapD == null) {
                mapD = p0.c();
            }
            this.L$0 = hVar;
            this.label = 1;
            objUploadMedia = iS3UploadApi.uploadMedia(strF, requestBodyG, strB, strH, mapD, this);
            if (objUploadMedia == coroutineSingletons) {
            }
            return coroutineSingletons;
            Response response = (Response) objUploadMedia;
            if (response.isSuccessful()) {
                in.swiggy.android.tejas.h hVarB = f.a.b(f.Companion, new d0(), null, 6);
                this.L$0 = hVar;
                this.L$1 = null;
                this.label = 2;
                if (hVar.emit(hVarB, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f87273a;
            }
            g gVarA = f.a.a(f.Companion, new r(1, "Upload failed with status code: " + response.code(), null), null, null, 30);
            this.L$0 = hVar;
            this.L$1 = null;
            this.label = 3;
            if (hVar.emit(gVarA, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f87273a;
        } catch (Exception e2) {
            g gVarA2 = f.a.a(f.Companion, new r(1, w.k("Upload failed: ", e2.getMessage()), null), null, null, 30);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 4;
        }
    }
}
