package androidx.exifinterface.media;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends MediaDataSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10621a;
    public final /* synthetic */ f b;

    public a(f fVar) {
        this.b = fVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j2, byte[] bArr, int i2, int i3) {
        f fVar = this.b;
        DataInputStream dataInputStream = fVar.f10622a;
        if (i3 == 0) {
            return 0;
        }
        if (j2 >= 0) {
            try {
                long j3 = this.f10621a;
                if (j3 != j2) {
                    if (j3 < 0 || j2 < j3 + ((long) dataInputStream.available())) {
                        fVar.seek(j2);
                        this.f10621a = j2;
                    }
                }
                if (i3 > dataInputStream.available()) {
                    i3 = dataInputStream.available();
                }
                int i4 = fVar.read(bArr, i2, i3);
                if (i4 >= 0) {
                    this.f10621a += (long) i4;
                    return i4;
                }
            } catch (IOException unused) {
            }
            this.f10621a = -1L;
            return -1;
        }
        return -1;
    }
}
