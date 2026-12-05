package in.swiggy.android.services.network;

import android.net.Uri;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.titleBar.delegate.f;
import in.swiggy.android.services.network.model.a;
import in.swiggy.android.tejas.network.retrofit.utils.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.services.network.NetworkPreHeatWorker$doWork$2", f = "NetworkPreHeatWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NetworkPreHeatWorker$doWork$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f64399a;
    public final /* synthetic */ NetworkPreHeatWorker b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkPreHeatWorker$doWork$2(a aVar, NetworkPreHeatWorker networkPreHeatWorker, d dVar) {
        super(2, dVar);
        this.f64399a = aVar;
        this.b = networkPreHeatWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new NetworkPreHeatWorker$doWork$2(this.f64399a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NetworkPreHeatWorker$doWork$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        for (String str : this.f64399a.f64401a) {
            in.swiggy.android.services.network.handlers.a aVar = this.b.f64396h;
            aVar.getClass();
            str.getClass();
            try {
                e.INSTANCE.getClass();
                String string = Uri.parse(str).buildUpon().appendQueryParameter("preheat-705bcd6631704180b0fbc46acfe9afe8", "true").build().toString();
                string.getClass();
                Request.Builder builderHead = new Request.Builder().url(string).head();
                Request requestBuild = builderHead == null ? builderHead.build() : OkHttp3Instrumentation.build(builderHead);
                OkHttpClient okHttpClient = aVar.f64400a;
                (okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild)).enqueue(new f(aVar, 18));
            } catch (Exception e2) {
                w.i("NetworkPreHeatWorker", String.valueOf(e2.getMessage()), e2);
            }
        }
        return Unit.f87273a;
    }
}
