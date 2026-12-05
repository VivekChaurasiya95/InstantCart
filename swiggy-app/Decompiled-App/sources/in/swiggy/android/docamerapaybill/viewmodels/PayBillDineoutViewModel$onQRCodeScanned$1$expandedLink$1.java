package in.swiggy.android.docamerapaybill.viewmodels;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.p;
import java.io.IOException;
import java.net.URI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.viewmodels.PayBillDineoutViewModel$onQRCodeScanned$1$expandedLink$1", f = "PayBillDineoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
final class PayBillDineoutViewModel$onQRCodeScanned$1$expandedLink$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f45418a;
    public final /* synthetic */ e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutViewModel$onQRCodeScanned$1$expandedLink$1(e eVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45418a = str;
        this.b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PayBillDineoutViewModel$onQRCodeScanned$1$expandedLink$1(this.b, this.f45418a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PayBillDineoutViewModel$onQRCodeScanned$1$expandedLink$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        dagger.a aVar = this.b.v;
        if (aVar == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        Object obj2 = aVar.get();
        obj2.getClass();
        OkHttpClient okHttpClientBuild = p.e((IFeatureFlags) obj2).followRedirects(false).followSslRedirects(false).build();
        String str = this.f45418a;
        for (int i2 = 0; i2 < 5; i2++) {
            Request.Builder builder = new Request.Builder().url(str).get();
            Request requestBuild = builder == null ? builder.build() : OkHttp3Instrumentation.build(builder);
            Response responseExecute = (okHttpClientBuild == null ? okHttpClientBuild.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClientBuild, requestBuild)).execute();
            String strHeader$default = Response.header$default(responseExecute, "Location", null, 2, null);
            if (strHeader$default != null) {
                if (!x.x(strHeader$default, "http", false)) {
                    strHeader$default = new URI(str).resolve(strHeader$default).toString();
                    strHeader$default.getClass();
                }
                if (StringsKt.K(strHeader$default, "swiggy.onelink.me", true)) {
                    responseExecute.close();
                    return strHeader$default;
                }
                responseExecute.close();
                str = strHeader$default;
            } else {
                responseExecute.close();
            }
        }
        return null;
    }
}
