package com.google.android.exoplayer2.text;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e implements g, com.google.android.exoplayer2.decoder.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.decoder.h f19095a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.exoplayer2.decoder.f[] f19099f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.exoplayer2.decoder.e f19102i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SubtitleDecoderException f19103j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19104k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19105l;
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f19096c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f19097d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.exoplayer2.decoder.e[] f19098e = new i[2];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19100g = 2;

    public e() {
        char c2;
        c[] cVarArr = new c[2];
        int i2 = 0;
        while (true) {
            c2 = 1;
            if (i2 >= this.f19100g) {
                break;
            }
            this.f19098e[i2] = new i(1);
            i2++;
        }
        this.f19099f = cVarArr;
        this.f19101h = 2;
        for (int i3 = 0; i3 < this.f19101h; i3++) {
            this.f19099f[i3] = new c(this, c2 == true ? 1 : 0);
        }
        com.google.android.exoplayer2.decoder.h hVar = new com.google.android.exoplayer2.decoder.h(this);
        this.f19095a = hVar;
        hVar.start();
        int i4 = this.f19100g;
        com.google.android.exoplayer2.decoder.e[] eVarArr = this.f19098e;
        com.google.android.exoplayer2.util.c.i(i4 == eVarArr.length);
        for (com.google.android.exoplayer2.decoder.e eVar : eVarArr) {
            eVar.h(1024);
        }
    }

    @Override // com.google.android.exoplayer2.text.g
    public final void a(long j2) {
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final Object b() {
        synchronized (this.b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.f19103j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                if (this.f19097d.isEmpty()) {
                    return null;
                }
                return (com.google.android.exoplayer2.decoder.f) this.f19097d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final Object c() {
        com.google.android.exoplayer2.decoder.e eVar;
        synchronized (this.b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.f19103j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                com.google.android.exoplayer2.util.c.i(this.f19102i == null);
                int i2 = this.f19100g;
                if (i2 == 0) {
                    eVar = null;
                } else {
                    com.google.android.exoplayer2.decoder.e[] eVarArr = this.f19098e;
                    int i3 = i2 - 1;
                    this.f19100g = i3;
                    eVar = eVarArr[i3];
                }
                this.f19102i = eVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final void d(i iVar) {
        synchronized (this.b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.f19103j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                com.google.android.exoplayer2.util.c.e(iVar == this.f19102i);
                this.f19096c.addLast(iVar);
                if (!this.f19096c.isEmpty() && this.f19101h > 0) {
                    this.b.notify();
                }
                this.f19102i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract f e(int i2, boolean z, byte[] bArr);

    public final SubtitleDecoderException f(com.google.android.exoplayer2.decoder.e eVar, com.google.android.exoplayer2.decoder.f fVar, boolean z) {
        i iVar = (i) eVar;
        c cVar = (c) fVar;
        try {
            ByteBuffer byteBuffer = iVar.f17156d;
            byteBuffer.getClass();
            cVar.f(iVar.f17158f, e(byteBuffer.limit(), z, byteBuffer.array()), iVar.f19107i);
            cVar.b &= Integer.MAX_VALUE;
            return null;
        } catch (SubtitleDecoderException e2) {
            return e2;
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final void flush() {
        synchronized (this.b) {
            try {
                this.f19104k = true;
                com.google.android.exoplayer2.decoder.e eVar = this.f19102i;
                if (eVar != null) {
                    eVar.e();
                    com.google.android.exoplayer2.decoder.e[] eVarArr = this.f19098e;
                    int i2 = this.f19100g;
                    this.f19100g = i2 + 1;
                    eVarArr[i2] = eVar;
                    this.f19102i = null;
                }
                while (!this.f19096c.isEmpty()) {
                    com.google.android.exoplayer2.decoder.e eVar2 = (com.google.android.exoplayer2.decoder.e) this.f19096c.removeFirst();
                    eVar2.e();
                    com.google.android.exoplayer2.decoder.e[] eVarArr2 = this.f19098e;
                    int i3 = this.f19100g;
                    this.f19100g = i3 + 1;
                    eVarArr2[i3] = eVar2;
                }
                while (!this.f19097d.isEmpty()) {
                    ((com.google.android.exoplayer2.decoder.f) this.f19097d.removeFirst()).e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        SubtitleDecoderException subtitleDecoderException;
        SubtitleDecoderException subtitleDecoderExceptionF;
        synchronized (this.b) {
            while (!this.f19105l) {
                try {
                    if (!this.f19096c.isEmpty() && this.f19101h > 0) {
                        break;
                    }
                    this.b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f19105l) {
                return false;
            }
            com.google.android.exoplayer2.decoder.e eVar = (com.google.android.exoplayer2.decoder.e) this.f19096c.removeFirst();
            com.google.android.exoplayer2.decoder.f[] fVarArr = this.f19099f;
            int i2 = this.f19101h - 1;
            this.f19101h = i2;
            com.google.android.exoplayer2.decoder.f fVar = fVarArr[i2];
            boolean z = this.f19104k;
            this.f19104k = false;
            if (eVar.c(4)) {
                fVar.a(4);
            } else {
                if (eVar.c(Integer.MIN_VALUE)) {
                    fVar.a(Integer.MIN_VALUE);
                }
                try {
                    subtitleDecoderExceptionF = f(eVar, fVar, z);
                } catch (OutOfMemoryError e2) {
                    subtitleDecoderException = new SubtitleDecoderException("Unexpected decode error", e2);
                    subtitleDecoderExceptionF = subtitleDecoderException;
                } catch (RuntimeException e3) {
                    subtitleDecoderException = new SubtitleDecoderException("Unexpected decode error", e3);
                    subtitleDecoderExceptionF = subtitleDecoderException;
                }
                if (subtitleDecoderExceptionF != null) {
                    synchronized (this.b) {
                        this.f19103j = subtitleDecoderExceptionF;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.f19104k || fVar.c(Integer.MIN_VALUE)) {
                        fVar.e();
                    } else {
                        this.f19097d.addLast(fVar);
                    }
                    eVar.e();
                    com.google.android.exoplayer2.decoder.e[] eVarArr = this.f19098e;
                    int i3 = this.f19100g;
                    this.f19100g = i3 + 1;
                    eVarArr[i3] = eVar;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final void release() {
        synchronized (this.b) {
            this.f19105l = true;
            this.b.notify();
        }
        try {
            this.f19095a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
