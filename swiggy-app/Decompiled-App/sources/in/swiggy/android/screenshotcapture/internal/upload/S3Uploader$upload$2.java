package in.swiggy.android.screenshotcapture.internal.upload;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.File;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.q0;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.S3Uploader$upload$2", f = "S3Uploader.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/screenshotcapture/internal/upload/g;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/screenshotcapture/internal/upload/g;"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class S3Uploader$upload$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super g>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f63221a;
    public final /* synthetic */ File b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f63224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f63225f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S3Uploader$upload$2(File file, String str, String str2, k kVar, Map map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = file;
        this.f63222c = str;
        this.f63223d = str2;
        this.f63224e = kVar;
        this.f63225f = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        S3Uploader$upload$2 s3Uploader$upload$2 = new S3Uploader$upload$2(this.b, this.f63222c, this.f63223d, this.f63224e, this.f63225f, dVar);
        s3Uploader$upload$2.f63221a = obj;
        return s3Uploader$upload$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((S3Uploader$upload$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        d0 d0Var = (d0) this.f63221a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        MultipartBody.Part.Companion companion = MultipartBody.Part.INSTANCE;
        File file = this.b;
        MultipartBody.Part partCreateFormData = companion.createFormData("file", file.getName(), RequestBody.INSTANCE.create(file, MediaType.INSTANCE.parse(this.f63222c)));
        MultipartBody.Builder type = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM);
        for (Map.Entry entry : this.f63225f.entrySet()) {
            type.addFormDataPart((String) entry.getKey(), (String) entry.getValue());
        }
        Request.Builder builderPost = new Request.Builder().url(this.f63223d).post(type.addPart(partCreateFormData).build());
        Request requestBuild = builderPost == null ? builderPost.build() : OkHttp3Instrumentation.build(builderPost);
        OkHttpClient okHttpClient = (OkHttpClient) this.f63224e.f63297a.getF87262a();
        final Call callNewCall = okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild);
        g1 g1Var = (g1) d0Var.getCoroutineContext().get(a0.b);
        q0 q0VarE = g1Var != null ? g1Var.E(new Function1() { // from class: in.swiggy.android.screenshotcapture.internal.upload.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                if (((Throwable) obj2) != null) {
                    callNewCall.cancel();
                }
                return Unit.f87273a;
            }
        }) : null;
        try {
            try {
                kotlin.k kVar = Result.b;
                Response responseExecute = callNewCall.execute();
                try {
                    failure = responseExecute.getIsSuccessful() ? f.f63291a : h.a(new Integer(responseExecute.getCode()), null);
                    responseExecute.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(responseExecute, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                if (q0VarE != null) {
                    q0VarE.dispose();
                }
                throw th3;
            }
        } catch (Throwable th4) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th4);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            if (thA instanceof CancellationException) {
                throw thA;
            }
            failure = h.a(null, thA);
        }
        g gVar = (g) failure;
        if (q0VarE != null) {
            q0VarE.dispose();
        }
        return gVar;
    }
}
