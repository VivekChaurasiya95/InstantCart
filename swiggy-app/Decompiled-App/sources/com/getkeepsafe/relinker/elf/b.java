package com.getkeepsafe.relinker.elf;

import coil.disk.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16470a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f16471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f16474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f16475g;

    public b(boolean z, f fVar, int i2) {
        this.f16474f = i2;
        switch (i2) {
            case 1:
                this.f16470a = z;
                this.f16475g = fVar;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                fVar.e(byteBufferAllocate, 16L);
                fVar.d(byteBufferAllocate, 32L, 8);
                this.b = byteBufferAllocate.getLong();
                fVar.d(byteBufferAllocate, 40L, 8);
                this.f16471c = byteBufferAllocate.getLong();
                this.f16472d = fVar.e(byteBufferAllocate, 54L);
                this.f16473e = fVar.e(byteBufferAllocate, 56L);
                fVar.e(byteBufferAllocate, 58L);
                fVar.e(byteBufferAllocate, 60L);
                fVar.e(byteBufferAllocate, 62L);
                break;
            default:
                this.f16470a = z;
                this.f16475g = fVar;
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                byteBufferAllocate2.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                fVar.e(byteBufferAllocate2, 16L);
                this.b = fVar.k(byteBufferAllocate2, 28L);
                this.f16471c = fVar.k(byteBufferAllocate2, 32L);
                this.f16472d = fVar.e(byteBufferAllocate2, 42L);
                this.f16473e = fVar.e(byteBufferAllocate2, 44L);
                fVar.e(byteBufferAllocate2, 46L);
                fVar.e(byteBufferAllocate2, 48L);
                fVar.e(byteBufferAllocate2, 50L);
                break;
        }
    }

    public final c a(long j2) {
        int i2 = this.f16474f;
        f fVar = this.f16475g;
        switch (i2) {
            case 0:
                c cVar = new c();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                byteBufferAllocate.order(this.f16470a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                long j3 = (j2 * ((long) this.f16472d)) + this.b;
                cVar.f16476a = fVar.k(byteBufferAllocate, j3);
                cVar.b = fVar.k(byteBufferAllocate, 4 + j3);
                cVar.f16477c = fVar.k(byteBufferAllocate, 8 + j3);
                cVar.f16478d = fVar.k(byteBufferAllocate, j3 + 20);
                return cVar;
            default:
                c cVar2 = new c();
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
                byteBufferAllocate2.order(this.f16470a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                long j4 = (j2 * ((long) this.f16472d)) + this.b;
                cVar2.f16476a = fVar.k(byteBufferAllocate2, j4);
                fVar.d(byteBufferAllocate2, 8 + j4, 8);
                cVar2.b = byteBufferAllocate2.getLong();
                fVar.d(byteBufferAllocate2, 16 + j4, 8);
                cVar2.f16477c = byteBufferAllocate2.getLong();
                fVar.d(byteBufferAllocate2, j4 + 40, 8);
                cVar2.f16478d = byteBufferAllocate2.getLong();
                return cVar2;
        }
    }
}
