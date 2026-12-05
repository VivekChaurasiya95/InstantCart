package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.m0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class e extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f17155c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f17156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f17159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17160h;

    static {
        m0.a("goog.exo.decoder");
    }

    public e(int i2) {
        this.f17160h = i2;
    }

    public void e() {
        this.b = 0;
        ByteBuffer byteBuffer = this.f17156d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f17159g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f17157e = false;
    }

    public final ByteBuffer f(int i2) {
        int i3 = this.f17160h;
        if (i3 == 1) {
            return ByteBuffer.allocate(i2);
        }
        if (i3 == 2) {
            return ByteBuffer.allocateDirect(i2);
        }
        ByteBuffer byteBuffer = this.f17156d;
        int iCapacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        StringBuilder sb = new StringBuilder(44);
        sb.append("Buffer too small (");
        sb.append(iCapacity);
        sb.append(" < ");
        sb.append(i2);
        sb.append(")");
        throw new DecoderInputBuffer$InsufficientCapacityException(sb.toString());
    }

    public final void h(int i2) {
        ByteBuffer byteBuffer = this.f17156d;
        if (byteBuffer == null) {
            this.f17156d = f(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.f17156d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferF = f(i3);
        byteBufferF.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferF.put(byteBuffer);
        }
        this.f17156d = byteBufferF;
    }

    public final void i() {
        ByteBuffer byteBuffer = this.f17156d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f17159g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
