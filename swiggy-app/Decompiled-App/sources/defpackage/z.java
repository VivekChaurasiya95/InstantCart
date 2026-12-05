package defpackage;

import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.mvvm.services.f;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.e;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.bureau.devicefingerprint.data.remote.RemoteDataSourceImpl$sendData$2", f = "RemoteDataSourceImpl.kt", l = {}, m = "invokeSuspend")
@Instrumented
public final class z extends SuspendLambda implements Function2<Throwable, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f91180a;
    public final /* synthetic */ f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(f fVar, d dVar) {
        super(2, dVar);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        z zVar = new z(this.b, dVar);
        zVar.f91180a = obj;
        return zVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((z) create((Throwable) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strK;
        long j2;
        String string;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Throwable th = (Throwable) this.f91180a;
        boolean z = th instanceof HttpException;
        f fVar = this.b;
        if (z) {
            strK = w.k("Network Error: ", e.b(th));
            string = String.valueOf(((HttpException) th).code());
        } else {
            if (th instanceof SocketTimeoutException) {
                strK = w.k("Network Error: message: ", e.b(th));
                j2 = -82946259015043L;
            } else if (th instanceof ConnectException) {
                strK = w.k("Network Error: No Connection: ", e.b(th));
                j2 = -82967733851523L;
            } else {
                if (!(th instanceof UnknownHostException)) {
                    if (th instanceof JsonSyntaxException) {
                        strK = w.k("Json Syntax error: message: ", e.b(th));
                        j2 = -83010683524483L;
                    } else {
                        LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-83032158360963L), "Unexpected error during data sending " + th.getMessage());
                        fVar.h(w.k("Network Error: Unexpected Error,: ", e.b(th)), Deobfuscator$devicefingerprint$Release.getString(-83122352674179L), new Exception(th));
                    }
                    return Unit.f87273a;
                }
                strK = w.k("Network Error: Invalid Host: message: ", e.b(th));
                j2 = -82989208688003L;
            }
            string = Deobfuscator$devicefingerprint$Release.getString(j2);
        }
        fVar.h(strK, string, (Exception) th);
        return Unit.f87273a;
    }
}
