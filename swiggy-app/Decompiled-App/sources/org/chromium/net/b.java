package org.chromium.net;

import defpackage.e;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f90095a;

    public b(ByteBuffer byteBuffer) {
        this.f90095a = byteBuffer;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return this.f90095a.limit();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            e.f("Cronet passed a buffer with no bytes remaining");
            return;
        }
        int iRemaining = byteBuffer.remaining();
        ByteBuffer byteBuffer2 = this.f90095a;
        if (iRemaining >= byteBuffer2.remaining()) {
            byteBuffer.put(byteBuffer2);
        } else {
            int iLimit = byteBuffer2.limit();
            byteBuffer2.limit(byteBuffer.remaining() + byteBuffer2.position());
            byteBuffer.put(byteBuffer2);
            byteBuffer2.limit(iLimit);
        }
        uploadDataSink.onReadSucceeded(false);
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        this.f90095a.position(0);
        uploadDataSink.onRewindSucceeded();
    }
}
