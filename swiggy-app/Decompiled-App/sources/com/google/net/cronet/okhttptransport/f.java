package com.google.net.cronet.okhttptransport;

import java.nio.ByteBuffer;
import org.chromium.net.CronetException;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpBridgeRequestCallback$CallbackStep f23461a;
    public final ByteBuffer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CronetException f23462c;

    public f(OkHttpBridgeRequestCallback$CallbackStep okHttpBridgeRequestCallback$CallbackStep, ByteBuffer byteBuffer, CronetException cronetException) {
        this.f23461a = okHttpBridgeRequestCallback$CallbackStep;
        this.b = byteBuffer;
        this.f23462c = cronetException;
    }
}
