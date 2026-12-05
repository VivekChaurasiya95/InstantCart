package okio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f88839a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f88840c;

    public i0(n0 n0Var) {
        n0Var.getClass();
        this.f88839a = n0Var;
        this.b = new f();
    }

    @Override // okio.g
    public final g L(String str) {
        str.getClass();
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.l0(str);
        x();
        return this;
    }

    @Override // okio.g
    public final g Q0(long j2) {
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.X(j2);
        x();
        return this;
    }

    @Override // okio.g
    public final long T(p0 p0Var) {
        p0Var.getClass();
        long j2 = 0;
        while (true) {
            long j3 = p0Var.read(this.b, 8192L);
            if (j3 == -1) {
                return j2;
            }
            j2 += j3;
            x();
        }
    }

    @Override // okio.g
    public final g U0(int i2, int i3, String str) {
        str.getClass();
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.k0(i2, i3, str);
        x();
        return this;
    }

    @Override // okio.g
    public final g a0(int i2, byte[] bArr, int i3) {
        bArr.getClass();
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.write(bArr, i2, i3);
        x();
        return this;
    }

    @Override // okio.g
    public final f c() {
        return this.b;
    }

    @Override // okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        n0 n0Var = this.f88839a;
        if (this.f88840c) {
            return;
        }
        f fVar = this.b;
        long j2 = fVar.b;
        if (j2 > 0) {
            n0Var.write(fVar, j2);
        }
        th = null;
        try {
            n0Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f88840c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.g
    public final g e0(long j2) {
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.W(j2);
        x();
        return this;
    }

    @Override // okio.g, okio.n0, java.io.Flushable
    public final void flush() {
        if (this.f88840c) {
            defpackage.e.f("closed");
            return;
        }
        f fVar = this.b;
        long j2 = fVar.b;
        n0 n0Var = this.f88839a;
        if (j2 > 0) {
            n0Var.write(fVar, j2);
        }
        n0Var.flush();
    }

    @Override // okio.g
    public final g h1(ByteString byteString) {
        byteString.getClass();
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.U(byteString);
        x();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f88840c;
    }

    @Override // okio.g
    public final g m(int i2) {
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.o0(i2);
        x();
        return this;
    }

    @Override // okio.g
    public final g n(long j2) {
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.f0(com.facebook.appevents.j.J(j2));
        x();
        return this;
    }

    @Override // okio.n0
    public final s0 timeout() {
        return this.f88839a.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f88839a + ')';
    }

    @Override // okio.g
    public final g w0(int i2) {
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.b0(com.facebook.appevents.j.I(i2));
        x();
        return this;
    }

    @Override // okio.g
    public final g write(byte[] bArr) {
        bArr.getClass();
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.write(bArr, 0, bArr.length);
        x();
        return this;
    }

    @Override // okio.g
    public final g writeByte(int i2) {
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.V(i2);
        x();
        return this;
    }

    @Override // okio.g
    public final g writeInt(int i2) {
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.b0(i2);
        x();
        return this;
    }

    @Override // okio.g
    public final g writeShort(int i2) {
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        this.b.g0(i2);
        x();
        return this;
    }

    @Override // okio.g
    public final g x() {
        if (this.f88840c) {
            defpackage.e.f("closed");
            return null;
        }
        f fVar = this.b;
        long jE = fVar.e();
        if (jE > 0) {
            this.f88839a.write(fVar, jE);
        }
        return this;
    }

    @Override // okio.n0
    public final void write(f fVar, long j2) {
        fVar.getClass();
        if (!this.f88840c) {
            this.b.write(fVar, j2);
            x();
        } else {
            defpackage.e.f("closed");
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.f88840c) {
            int iWrite = this.b.write(byteBuffer);
            x();
            return iWrite;
        }
        defpackage.e.f("closed");
        return 0;
    }
}
