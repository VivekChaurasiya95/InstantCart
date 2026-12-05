package com.google.net.cronet.okhttptransport;

import com.google.android.gms.measurement.internal.v;
import java.io.IOException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends UrlRequest.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f23469f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f23471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile UrlRequest f23472i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.util.concurrent.o f23465a = new com.google.common.util.concurrent.o();
    public final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f23466c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayBlockingQueue f23467d = new ArrayBlockingQueue(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.common.util.concurrent.o f23468e = new com.google.common.util.concurrent.o();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f23470g = new ArrayList();

    public h(long j2, v vVar) {
        com.google.android.gms.dynamite.f.K(j2 >= 0);
        if (j2 == 0) {
            this.f23469f = 2147483647L;
        } else {
            this.f23469f = j2;
        }
        this.f23471h = vVar;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        this.f23466c.set(true);
        this.f23467d.add(new f(OkHttpBridgeRequestCallback$CallbackStep.ON_CANCELED, null, null));
        IOException iOException = new IOException("The request was canceled!");
        this.f23468e.s(iOException);
        this.f23465a.s(iOException);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        if (this.f23468e.s(cronetException) && this.f23465a.s(cronetException)) {
            return;
        }
        this.f23467d.add(new f(OkHttpBridgeRequestCallback$CallbackStep.ON_FAILED, null, cronetException));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
        this.f23467d.add(new f(OkHttpBridgeRequestCallback$CallbackStep.ON_READ_COMPLETED, byteBuffer, null));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
        this.f23471h.getClass();
        this.f23470g.add(urlResponseInfo);
        if (urlResponseInfo.getUrlChain().size() <= 16) {
            urlRequest.followRedirect();
            return;
        }
        urlRequest.cancel();
        ProtocolException protocolException = new ProtocolException("Too many follow-up requests: 17");
        this.f23468e.s(protocolException);
        this.f23465a.s(protocolException);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        this.f23472i = urlRequest;
        if (!this.f23468e.r(urlResponseInfo)) {
            kotlinx.io.a.z();
        } else {
            if (this.f23465a.r(new g(this))) {
                return;
            }
            kotlinx.io.a.z();
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        this.f23467d.add(new f(OkHttpBridgeRequestCallback$CallbackStep.ON_SUCCESS, null, null));
    }
}
