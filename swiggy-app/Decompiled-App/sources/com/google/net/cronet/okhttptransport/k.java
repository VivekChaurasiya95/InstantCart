package com.google.net.cronet.okhttptransport;

import defpackage.w;
import java.io.IOException;
import java.nio.ByteBuffer;
import okhttp3.RequestBody;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f23475a = false;
    public final okio.f b = new okio.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f23476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RequestBody f23477d;

    public k(long j2, RequestBody requestBody) {
        this.f23476c = j2;
        this.f23477d = requestBody;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return this.f23476c;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        if (!this.f23475a) {
            this.f23477d.writeTo(this.b);
            this.b.getClass();
            this.f23475a = true;
            long j2 = this.f23476c;
            long j3 = this.b.b;
            if (j3 != j2) {
                StringBuilder sbS = w.s(j2, "Expected ", " bytes but got ");
                sbS.append(j3);
                throw new IOException(sbS.toString());
            }
        }
        if (this.b.read(byteBuffer) != -1) {
            uploadDataSink.onReadSucceeded(false);
        } else {
            defpackage.e.f("The source has been exhausted but we expected more!");
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        uploadDataSink.onRewindError(new UnsupportedOperationException());
    }
}
