package org.chromium.net;

import defpackage.e;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile FileChannel f90096a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f90097c = new Object();

    public d(c cVar) {
        this.b = cVar;
    }

    public final FileChannel a() {
        if (this.f90096a == null) {
            synchronized (this.f90097c) {
                try {
                    if (this.f90096a == null) {
                        this.f90096a = this.b.g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f90096a;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileChannel fileChannel = this.f90096a;
        if (fileChannel != null) {
            fileChannel.close();
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return a().size();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        if (!byteBuffer.hasRemaining()) {
            e.f("Cronet passed a buffer with no bytes remaining");
            return;
        }
        FileChannel fileChannelA = a();
        int i2 = 0;
        while (i2 == 0) {
            int i3 = fileChannelA.read(byteBuffer);
            if (i3 == -1) {
                break;
            } else {
                i2 += i3;
            }
        }
        uploadDataSink.onReadSucceeded(false);
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) throws IOException {
        a().position(0L);
        uploadDataSink.onRewindSucceeded();
    }
}
