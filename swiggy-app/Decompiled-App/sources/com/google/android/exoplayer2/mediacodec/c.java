package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.google.android.exoplayer2.util.x;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f17903a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f17904c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17906e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17905d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17907f = 0;

    public c(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2) {
        this.f17903a = mediaCodec;
        this.b = new f(handlerThread);
        this.f17904c = new e(mediaCodec, handlerThread2);
    }

    public static void b(c cVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto) {
        f fVar = cVar.b;
        MediaCodec mediaCodec = cVar.f17903a;
        HandlerThread handlerThread = fVar.b;
        int i2 = 1;
        com.google.android.exoplayer2.util.c.i(fVar.f17920c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(fVar, handler);
        fVar.f17920c = handler;
        com.google.android.exoplayer2.util.c.b("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, 0);
        com.google.android.exoplayer2.util.c.m();
        e eVar = cVar.f17904c;
        HandlerThread handlerThread2 = eVar.b;
        if (!eVar.f17918f) {
            handlerThread2.start();
            eVar.f17915c = new androidx.appcompat.app.f(i2, handlerThread2.getLooper(), eVar);
            eVar.f17918f = true;
        }
        com.google.android.exoplayer2.util.c.b("startCodec");
        mediaCodec.start();
        com.google.android.exoplayer2.util.c.m();
        cVar.f17907f = 1;
    }

    public static String c(int i2, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i2 == 1) {
            sb.append("Audio");
        } else if (i2 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i2);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final ByteBuffer C(int i2) {
        return this.f17903a.getOutputBuffer(i2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final MediaFormat a() {
        MediaFormat mediaFormat;
        f fVar = this.b;
        synchronized (fVar.f17919a) {
            try {
                mediaFormat = fVar.f17925h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final void d(int i2) {
        this.f17903a.setVideoScalingMode(i2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final ByteBuffer f(int i2) {
        return this.f17903a.getInputBuffer(i2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final void flush() {
        this.f17904c.a();
        MediaCodec mediaCodec = this.f17903a;
        mediaCodec.flush();
        boolean z = this.f17905d;
        f fVar = this.b;
        if (!z) {
            fVar.a(mediaCodec);
        } else {
            fVar.a(null);
            mediaCodec.start();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final void j(Surface surface) {
        this.f17903a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final void l(com.google.android.exoplayer2.video.g gVar, Handler handler) {
        this.f17903a.setOnFrameRenderedListener(new a(this, gVar, 0), handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final void n(Bundle bundle) {
        this.f17903a.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final void r(int i2, long j2) {
        this.f17903a.releaseOutputBuffer(i2, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final void release() {
        try {
            if (this.f17907f == 1) {
                e eVar = this.f17904c;
                if (eVar.f17918f) {
                    eVar.a();
                    eVar.b.quit();
                }
                eVar.f17918f = false;
                f fVar = this.b;
                synchronized (fVar.f17919a) {
                    fVar.f17929l = true;
                    fVar.b.quit();
                    fVar.b();
                }
            }
            this.f17907f = 2;
            if (this.f17906e) {
                return;
            }
            this.f17903a.release();
            this.f17906e = true;
        } catch (Throwable th) {
            if (!this.f17906e) {
                this.f17903a.release();
                this.f17906e = true;
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final int s() {
        f fVar = this.b;
        synchronized (fVar.f17919a) {
            try {
                boolean z = true;
                int iB = -1;
                if (fVar.f17928k > 0 || fVar.f17929l) {
                    return -1;
                }
                IllegalStateException illegalStateException = fVar.f17930m;
                if (illegalStateException != null) {
                    fVar.f17930m = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = fVar.f17927j;
                if (codecException != null) {
                    fVar.f17927j = null;
                    throw codecException;
                }
                com.google.android.exoplayer2.audio.b bVar = fVar.f17921d;
                if (bVar.f16938c != 0) {
                    z = false;
                }
                if (!z) {
                    iB = bVar.b();
                }
                return iB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final int t(MediaCodec.BufferInfo bufferInfo) {
        f fVar = this.b;
        synchronized (fVar.f17919a) {
            try {
                boolean z = true;
                if (fVar.f17928k > 0 || fVar.f17929l) {
                    return -1;
                }
                IllegalStateException illegalStateException = fVar.f17930m;
                if (illegalStateException != null) {
                    fVar.f17930m = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = fVar.f17927j;
                if (codecException != null) {
                    fVar.f17927j = null;
                    throw codecException;
                }
                com.google.android.exoplayer2.audio.b bVar = fVar.f17922e;
                if (bVar.f16938c != 0) {
                    z = false;
                }
                if (z) {
                    return -1;
                }
                int iB = bVar.b();
                if (iB >= 0) {
                    com.google.android.exoplayer2.util.c.j(fVar.f17925h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) fVar.f17923f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iB == -2) {
                    fVar.f17925h = (MediaFormat) fVar.f17924g.remove();
                }
                return iB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final void u(int i2, int i3, int i4, long j2) {
        e eVar = this.f17904c;
        RuntimeException runtimeException = (RuntimeException) eVar.f17916d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        d dVarB = e.b();
        dVarB.f17908a = i2;
        dVarB.b = i3;
        dVarB.f17910d = j2;
        dVarB.f17911e = i4;
        androidx.appcompat.app.f fVar = eVar.f17915c;
        int i5 = x.f19759a;
        fVar.obtainMessage(0, dVarB).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final void x(int i2, boolean z) {
        this.f17903a.releaseOutputBuffer(i2, z);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public final void z(int i2, com.google.android.exoplayer2.decoder.b bVar, long j2) {
        e eVar = this.f17904c;
        RuntimeException runtimeException = (RuntimeException) eVar.f17916d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        d dVarB = e.b();
        dVarB.f17908a = i2;
        dVarB.b = 0;
        dVarB.f17910d = j2;
        dVarB.f17911e = 0;
        MediaCodec.CryptoInfo cryptoInfo = dVarB.f17909c;
        cryptoInfo.numSubSamples = bVar.f17139f;
        int[] iArr = bVar.f17137d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = bVar.f17138e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = bVar.b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = bVar.f17135a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = bVar.f17136c;
        if (x.f19759a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(bVar.f17140g, bVar.f17141h));
        }
        eVar.f17915c.obtainMessage(1, dVarB).sendToTarget();
    }
}
