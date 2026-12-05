package io.ktor.client.engine.okhttp;

import io.ktor.client.plugins.f0;
import io.ktor.client.plugins.g0;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OkHttpEngine$clientCache$1 extends FunctionReferenceImpl implements Function1<f0, OkHttpClient> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f0 f0Var = (f0) obj;
        b bVar = ((c) this.receiver).f85870e;
        bVar.getClass();
        OkHttpClient.Builder builderNewBuilder = ((OkHttpClient) c.f85869j.getF87262a()).newBuilder();
        builderNewBuilder.dispatcher(new Dispatcher());
        bVar.f85868a.invoke(builderNewBuilder);
        if (f0Var != null) {
            Long l2 = f0Var.b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (l2 != null) {
                long jLongValue = l2.longValue();
                int i2 = g0.f86012a;
                if (jLongValue == Long.MAX_VALUE) {
                    jLongValue = 0;
                }
                builderNewBuilder.connectTimeout(jLongValue, timeUnit);
            }
            Long l3 = f0Var.f86010c;
            if (l3 != null) {
                long jLongValue2 = l3.longValue();
                int i3 = g0.f86012a;
                builderNewBuilder.readTimeout(jLongValue2 == Long.MAX_VALUE ? 0L : jLongValue2, timeUnit);
                builderNewBuilder.writeTimeout(jLongValue2 != Long.MAX_VALUE ? jLongValue2 : 0L, timeUnit);
            }
        }
        return builderNewBuilder.build();
    }
}
