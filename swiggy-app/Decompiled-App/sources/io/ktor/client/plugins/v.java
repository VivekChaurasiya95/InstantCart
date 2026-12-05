package io.ktor.client.plugins;

import io.ktor.client.network.sockets.ConnectTimeoutException;
import java.net.SocketTimeoutException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class v implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86040a;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        a0 a0Var = (a0) obj;
        switch (this.f86040a) {
            case 0:
                Throwable th = (Throwable) obj3;
                a0Var.getClass();
                ((io.ktor.client.request.c) obj2).getClass();
                th.getClass();
                io.ktor.util.a aVar = x.f86043a;
                Throwable thE0 = in.swiggy.android.dish.dishviewmodels.s.e0(th);
                return Boolean.valueOf(((thE0 instanceof HttpRequestTimeoutException) || (thE0 instanceof ConnectTimeoutException) || (thE0 instanceof SocketTimeoutException) || (th instanceof CancellationException)) ? false : true);
            default:
                io.ktor.client.call.e eVar = (io.ktor.client.call.e) obj3;
                a0Var.getClass();
                ((io.ktor.client.request.b) obj2).getClass();
                eVar.getClass();
                int i2 = eVar.d().f86229a;
                return Boolean.valueOf(500 <= i2 && i2 < 600);
        }
    }
}
